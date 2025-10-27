package com.parse;

import anywheresoftware.b4a.keywords.Common;
import com.parse.ParseObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ParseQuery<T extends ParseObject> {
    private static final String TAG = "com.parse.ParseQuery";
    private CachePolicy cachePolicy;
    private String className;
    private ParseCommand currentCommand;
    private HashMap<String, Object> extraOptions;
    private ArrayList<String> include;
    private boolean isRunning;
    private Object isRunningLock;
    private int limit;
    private long maxCacheAge;
    private long objectsParsed;
    private String order;
    private long queryReceived;
    private long querySent;
    private long queryStart;
    private ArrayList<String> selectedKeys;
    private int skip;
    private boolean trace;
    private QueryConstraints where;

    public enum CachePolicy {
        IGNORE_CACHE,
        CACHE_ONLY,
        NETWORK_ONLY,
        CACHE_ELSE_NETWORK,
        NETWORK_ELSE_CACHE,
        CACHE_THEN_NETWORK
    }

    private interface CallableWithCachePolicy<TResult> {
        TResult call(CachePolicy cachePolicy);
    }

    private interface CommandDelegate<T> {
        Task<T> runFromCacheAsync();

        Task<T> runOnNetworkAsync(boolean z);
    }

    static class QueryConstraints extends HashMap<String, Object> {
        QueryConstraints() {
        }
    }

    static class KeyConstraints extends HashMap<String, Object> {
        KeyConstraints() {
        }
    }

    static class RelationConstraint {
        private String key;
        private ParseObject object;

        public RelationConstraint(String key, ParseObject object) {
            if (key == null || object == null) {
                throw new IllegalArgumentException("Arguments must not be null.");
            }
            this.key = key;
            this.object = object;
        }

        public String getKey() {
            return this.key;
        }

        public ParseObject getObject() {
            return this.object;
        }

        public ParseRelation<ParseObject> getRelation() {
            return this.object.getRelation(this.key);
        }

        public JSONObject encode(ParseObjectEncodingStrategy objectEncoder) {
            JSONObject json = new JSONObject();
            try {
                json.put("key", this.key);
                json.put("object", objectEncoder.encodeRelatedObject(this.object));
                return json;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static <T extends ParseObject> ParseQuery<T> or(List<ParseQuery<T>> queries) {
        List<ParseQuery<? extends T>> arrayList = new ArrayList<>();
        String className = null;
        for (int i = 0; i < queries.size(); i++) {
            if (className != null && !((ParseQuery) queries.get(i)).className.equals(className)) {
                throw new IllegalArgumentException("All of the queries in an or query must be on the same class ");
            }
            className = ((ParseQuery) queries.get(i)).className;
            arrayList.add(queries.get(i));
        }
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Can't take an or of an empty list of queries");
        }
        ParseQuery<T> value = new ParseQuery<>(className);
        return value.whereSatifiesAnyOf(arrayList);
    }

    public ParseQuery(Class<T> subclass) {
        this(ParseObject.getClassName(subclass));
    }

    public ParseQuery(String theClassName) {
        this.isRunningLock = new Object();
        this.currentCommand = null;
        this.isRunning = false;
        this.extraOptions = null;
        this.className = theClassName;
        this.limit = -1;
        this.skip = 0;
        this.where = new QueryConstraints();
        this.include = new ArrayList<>();
        this.cachePolicy = CachePolicy.IGNORE_CACHE;
        this.maxCacheAge = Long.MAX_VALUE;
        this.trace = false;
        this.extraOptions = new HashMap<>();
    }

    public static <T extends ParseObject> ParseQuery<T> getQuery(Class<T> subclass) {
        return new ParseQuery<>(subclass);
    }

    public static <T extends ParseObject> ParseQuery<T> getQuery(String className) {
        return new ParseQuery<>(className);
    }

    @Deprecated
    public static ParseQuery<ParseUser> getUserQuery() {
        return ParseUser.getQuery();
    }

    private void checkIfRunning() {
        checkIfRunning(false);
    }

    private void checkIfRunning(boolean grabLock) {
        synchronized (this.isRunningLock) {
            if (this.isRunning) {
                throw new RuntimeException("This query has an outstanding network connection. You have to wait until it's done.");
            }
            if (grabLock) {
                this.isRunning = true;
            }
        }
    }

    QueryConstraints getConstraints() {
        return this.where;
    }

    JSONObject toREST() {
        JSONObject params = new JSONObject();
        try {
            params.put("className", this.className);
            params.put("where", Parse.encode(this.where, PointerEncodingStrategy.get()));
            if (this.limit >= 0) {
                params.put("limit", this.limit);
            }
            if (this.skip > 0) {
                params.put("skip", this.skip);
            }
            if (this.order != null) {
                params.put("order", this.order);
            }
            if (!this.include.isEmpty()) {
                params.put("include", Parse.join(this.include, ","));
            }
            if (this.selectedKeys != null) {
                params.put("fields", Parse.join(this.selectedKeys, ","));
            }
            if (this.trace) {
                params.put("trace", "1");
            }
            for (String key : this.extraOptions.keySet()) {
                params.put(key, Parse.encode(this.extraOptions.get(key), PointerEncodingStrategy.get()));
            }
            return params;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private JSONObject toJSON() {
        JSONObject json = toREST();
        try {
            if (!json.isNull("where")) {
                json.put("data", json.remove("where"));
            }
            json.put("classname", json.remove("className"));
            return json;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private ParseCommand makeFindCommand(String sessionToken) {
        ParseCommand command = new ParseCommand("find", sessionToken);
        JSONObject params = toJSON();
        Iterator<String> keys = params.keys();
        while (keys.hasNext()) {
            try {
                String key = keys.next();
                command.put(key, params.get(key).toString());
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return command;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<T> convertFindResponse(JSONObject response) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray results = response.getJSONArray("results");
        if (results == null) {
            Parse.logD(TAG, "null results in find response");
        } else {
            String resultClassName = response.optString("className");
            if (resultClassName.equals("")) {
                resultClassName = this.className;
            }
            for (int i = 0; i < results.length(); i++) {
                JSONObject json = results.getJSONObject(i);
                arrayList.add(ParseObject.fromJSON(json, resultClassName, this.selectedKeys == null));
            }
        }
        this.objectsParsed = System.nanoTime();
        if (response.has("trace")) {
            Object serverTrace = response.get("trace");
            String fullTrace = "Query pre-processing took " + (this.querySent - this.queryStart) + " milliseconds\n";
            Parse.logD("ParseQuery", (fullTrace + serverTrace + Common.CRLF) + "Client side parsing took " + (this.objectsParsed - this.queryReceived) + " millisecond\n");
        }
        return arrayList;
    }

    private <TResult> Task<TResult> runCommandWithPolicyAsync(final CommandDelegate<TResult> commandDelegate, CachePolicy cachePolicy) {
        switch (cachePolicy) {
            case IGNORE_CACHE:
            case NETWORK_ONLY:
                return commandDelegate.runOnNetworkAsync(true);
            case CACHE_ONLY:
                return commandDelegate.runFromCacheAsync();
            case CACHE_ELSE_NETWORK:
                return (Task<TResult>) commandDelegate.runFromCacheAsync().continueWithTask(new Continuation<TResult, Task<TResult>>() { // from class: com.parse.ParseQuery.1
                    @Override // com.parse.Continuation
                    public Task<TResult> then(Task<TResult> task) throws Exception {
                        if (task.isFaulted() && (task.getError() instanceof ParseException)) {
                            return commandDelegate.runOnNetworkAsync(true);
                        }
                        return task;
                    }
                });
            case NETWORK_ELSE_CACHE:
                return (Task<TResult>) commandDelegate.runOnNetworkAsync(false).continueWithTask(new Continuation<TResult, Task<TResult>>() { // from class: com.parse.ParseQuery.2
                    @Override // com.parse.Continuation
                    public Task<TResult> then(Task<TResult> task) throws Exception {
                        if (task.isFaulted() && (task.getError() instanceof ParseException) && ((ParseException) task.getError()).getCode() == 100) {
                            return commandDelegate.runFromCacheAsync();
                        }
                        return task;
                    }
                });
            case CACHE_THEN_NETWORK:
                throw new RuntimeException("You cannot use the cache policy CACHE_THEN_NETWORK with find()");
            default:
                throw new RuntimeException("Unknown cache policy: " + this.cachePolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Integer> countWithCachePolicyAsync(CachePolicy policy) {
        return runCommandWithPolicyAsync(new CommandDelegate<Integer>() { // from class: com.parse.ParseQuery.3
            @Override // com.parse.ParseQuery.CommandDelegate
            public Task<Integer> runOnNetworkAsync(boolean retry) {
                return ParseQuery.this.countFromNetworkAsync();
            }

            @Override // com.parse.ParseQuery.CommandDelegate
            public Task<Integer> runFromCacheAsync() {
                return Task.call(new Callable<Integer>() { // from class: com.parse.ParseQuery.3.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public Integer call() throws Exception {
                        return ParseQuery.this.countFromCache();
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
        }, policy);
    }

    Task<List<T>> findWithCachePolicyAsync(CachePolicy cachePolicy) {
        return (Task<List<T>>) runCommandWithPolicyAsync(new CommandDelegate<List<T>>() { // from class: com.parse.ParseQuery.4
            @Override // com.parse.ParseQuery.CommandDelegate
            public Task<List<T>> runOnNetworkAsync(boolean retry) {
                return ParseQuery.this.findFromNetworkAsync(retry);
            }

            @Override // com.parse.ParseQuery.CommandDelegate
            public Task<List<T>> runFromCacheAsync() {
                return Task.call(new Callable<List<T>>() { // from class: com.parse.ParseQuery.4.1
                    @Override // java.util.concurrent.Callable
                    public List<T> call() throws Exception {
                        return ParseQuery.this.findFromCache();
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
        }, cachePolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<T> getFirstWithCachePolicyAsync(CachePolicy cachePolicy) {
        this.limit = -1;
        return (Task<T>) findWithCachePolicyAsync(cachePolicy).continueWith(new Continuation<List<T>, T>() { // from class: com.parse.ParseQuery.5
            @Override // com.parse.Continuation
            public T then(Task<List<T>> task) throws Exception {
                if (task.isFaulted()) {
                    throw task.getError();
                }
                if (task.getResult() != null && task.getResult().size() > 0) {
                    return task.getResult().get(0);
                }
                throw new ParseException(ParseException.OBJECT_NOT_FOUND, "no results found for query");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<T> getWithCachePolicyAsync(String objectId, CachePolicy policy) {
        this.skip = -1;
        this.where = new QueryConstraints();
        this.where.put("objectId", objectId);
        return getFirstWithCachePolicyAsync(policy);
    }

    public void cancel() {
        synchronized (this.isRunningLock) {
            if (this.currentCommand != null) {
                this.currentCommand.cancel();
                this.currentCommand = null;
            }
            this.isRunning = false;
        }
    }

    public List<T> find() throws ParseException {
        return (List) Parse.waitForTask(doWithRunningCheck(new Callable<Task<List<T>>>() { // from class: com.parse.ParseQuery.6
            @Override // java.util.concurrent.Callable
            public Task<List<T>> call() throws Exception {
                return ParseQuery.this.findWithCachePolicyAsync(ParseQuery.this.cachePolicy);
            }
        }));
    }

    public T getFirst() throws ParseException {
        return (T) Parse.waitForTask(doWithRunningCheck(new Callable<Task<T>>() { // from class: com.parse.ParseQuery.7
            @Override // java.util.concurrent.Callable
            public Task<T> call() throws Exception {
                return ParseQuery.this.getFirstWithCachePolicyAsync(ParseQuery.this.cachePolicy);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<List<T>> findFromNetworkAsync(final boolean shouldRetry) {
        this.currentCommand = makeFindCommand(ParseUser.getCurrentSessionToken());
        return Task.call(new Callable<Void>() { // from class: com.parse.ParseQuery.9
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                if (shouldRetry) {
                    ParseQuery.this.currentCommand.enableRetrying();
                    return null;
                }
                return null;
            }
        }).onSuccessTask(new Continuation<Void, Task<List<T>>>() { // from class: com.parse.ParseQuery.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<List<T>> then(Task<Void> task) throws Exception {
                ArrayList arrayList = new ArrayList();
                if (ParseQuery.this.currentCommand == null) {
                    return Task.forResult(arrayList);
                }
                final boolean z = ParseQuery.this.cachePolicy != CachePolicy.IGNORE_CACHE;
                ParseQuery.this.querySent = System.nanoTime();
                return (Task<List<T>>) ParseQuery.this.currentCommand.executeAsync().onSuccess(new Continuation<Object, List<T>>() { // from class: com.parse.ParseQuery.8.1
                    @Override // com.parse.Continuation
                    public List<T> then(Task<Object> task2) throws Exception {
                        if (z) {
                            Object result = task2.getResult();
                            Parse.saveToKeyValueCache(ParseQuery.this.currentCommand.getCacheKey(), result.toString());
                        }
                        ParseQuery.this.queryReceived = System.nanoTime();
                        return ParseQuery.this.convertFindResponse((JSONObject) task2.getResult());
                    }
                });
            }
        });
    }

    public void setCachePolicy(CachePolicy newCachePolicy) {
        checkIfRunning();
        this.cachePolicy = newCachePolicy;
    }

    public CachePolicy getCachePolicy() {
        return this.cachePolicy;
    }

    public void setMaxCacheAge(long maxAgeInMilliseconds) {
        this.maxCacheAge = maxAgeInMilliseconds;
    }

    public long getMaxCacheAge() {
        return this.maxCacheAge;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<T> findFromCache() throws ParseException {
        String cacheKey = makeFindCommand(ParseUser.getCurrentSessionToken()).getCacheKey();
        Object cached = Parse.jsonFromKeyValueCache(cacheKey, this.maxCacheAge);
        if (cached == null) {
            throw new ParseException(ParseException.CACHE_MISS, "results not cached");
        }
        if (!(cached instanceof JSONObject)) {
            throw new ParseException(ParseException.CACHE_MISS, "the cache contains the wrong datatype");
        }
        JSONObject object = (JSONObject) cached;
        try {
            return convertFindResponse(object);
        } catch (JSONException e) {
            throw new ParseException(ParseException.CACHE_MISS, "the cache contains corrupted json");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer countFromCache() throws ParseException {
        String cacheKey = makeCountCommand(ParseUser.getCurrentSessionToken()).getCacheKey();
        Object cached = Parse.jsonFromKeyValueCache(cacheKey, this.maxCacheAge);
        if (cached == null) {
            throw new ParseException(ParseException.CACHE_MISS, "results not cached");
        }
        if (!(cached instanceof JSONObject)) {
            throw new ParseException(ParseException.CACHE_MISS, "the cache contains the wrong datatype");
        }
        JSONObject object = (JSONObject) cached;
        try {
            return Integer.valueOf(object.getInt("count"));
        } catch (JSONException e) {
            throw new ParseException(ParseException.CACHE_MISS, "the cache contains corrupted json");
        }
    }

    private <TResult> Task<TResult> doWithRunningCheck(Callable<Task<TResult>> callable) {
        Task<TResult> taskForError;
        checkIfRunning(true);
        try {
            taskForError = callable.call();
        } catch (Exception e) {
            taskForError = Task.forError(e);
        }
        return (Task<TResult>) taskForError.continueWithTask(new Continuation<TResult, Task<TResult>>() { // from class: com.parse.ParseQuery.10
            @Override // com.parse.Continuation
            public Task<TResult> then(Task<TResult> task) throws Exception {
                synchronized (ParseQuery.this.isRunningLock) {
                    ParseQuery.this.isRunning = false;
                    ParseQuery.this.currentCommand = null;
                }
                return task;
            }
        });
    }

    private <TResult> void doInBackground(final CallableWithCachePolicy<Task<TResult>> callable, final ParseCallback<TResult> callback) {
        Parse.callbackOnMainThreadAsync(doWithRunningCheck(new Callable<Task<TResult>>() { // from class: com.parse.ParseQuery.11
            @Override // java.util.concurrent.Callable
            public Task<TResult> call() throws Exception {
                if (ParseQuery.this.cachePolicy != CachePolicy.CACHE_THEN_NETWORK) {
                    Task<TResult> findTask = (Task) callable.call(ParseQuery.this.cachePolicy);
                    return findTask;
                }
                Task<TResult> findTask2 = (Task) callable.call(CachePolicy.CACHE_ONLY);
                return Parse.callbackOnMainThreadAsync(findTask2, callback).continueWithTask(new Continuation<TResult, Task<TResult>>() { // from class: com.parse.ParseQuery.11.1
                    @Override // com.parse.Continuation
                    public Task<TResult> then(Task<TResult> task) throws Exception {
                        return task.isCancelled() ? task : (Task) callable.call(CachePolicy.NETWORK_ONLY);
                    }
                });
            }
        }), callback);
    }

    public void findInBackground(FindCallback<T> callback) {
        this.queryStart = System.nanoTime();
        doInBackground(new CallableWithCachePolicy<Task<List<T>>>() { // from class: com.parse.ParseQuery.12
            @Override // com.parse.ParseQuery.CallableWithCachePolicy
            public Task<List<T>> call(CachePolicy cachePolicy) {
                return ParseQuery.this.findWithCachePolicyAsync(cachePolicy);
            }
        }, callback);
    }

    public void getFirstInBackground(GetCallback<T> callback) {
        doInBackground(new CallableWithCachePolicy<Task<T>>() { // from class: com.parse.ParseQuery.13
            @Override // com.parse.ParseQuery.CallableWithCachePolicy
            public Task<T> call(CachePolicy cachePolicy) {
                return ParseQuery.this.getFirstWithCachePolicyAsync(cachePolicy);
            }
        }, callback);
    }

    private ParseCommand makeCountCommand(String sessionToken) {
        ParseCommand command = makeFindCommand(sessionToken);
        command.put("limit", 0);
        command.put("count", 1);
        return command;
    }

    public int count() throws ParseException {
        return ((Integer) Parse.waitForTask(doWithRunningCheck(new Callable<Task<Integer>>() { // from class: com.parse.ParseQuery.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Task<Integer> call() throws Exception {
                return ParseQuery.this.countWithCachePolicyAsync(ParseQuery.this.cachePolicy);
            }
        }))).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Integer> countFromNetworkAsync() {
        final boolean caching = this.cachePolicy != CachePolicy.IGNORE_CACHE;
        this.currentCommand = makeCountCommand(ParseUser.getCurrentSessionToken());
        return this.currentCommand.executeAsync().onSuccessTask(new Continuation<Object, Task<Object>>() { // from class: com.parse.ParseQuery.16
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Object> then(Task<Object> task) throws Exception {
                if (caching) {
                    Object result = task.getResult();
                    Parse.saveToKeyValueCache(ParseQuery.this.currentCommand.getCacheKey(), result.toString());
                }
                return task;
            }
        }).continueWith(new Continuation<Object, Integer>() { // from class: com.parse.ParseQuery.15
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Integer then(Task<Object> task) throws Exception {
                return Integer.valueOf(((JSONObject) task.getResult()).optInt("count"));
            }
        });
    }

    public void countInBackground(CountCallback callback) {
        this.queryStart = System.nanoTime();
        doInBackground(new CallableWithCachePolicy<Task<Integer>>() { // from class: com.parse.ParseQuery.17
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.ParseQuery.CallableWithCachePolicy
            public Task<Integer> call(CachePolicy cachePolicy) {
                return ParseQuery.this.countWithCachePolicyAsync(cachePolicy);
            }
        }, callback);
    }

    public T get(final String objectId) throws ParseException {
        return (T) Parse.waitForTask(doWithRunningCheck(new Callable<Task<T>>() { // from class: com.parse.ParseQuery.18
            @Override // java.util.concurrent.Callable
            public Task<T> call() throws Exception {
                return ParseQuery.this.getAsync(objectId);
            }
        }));
    }

    Task<T> getAsync(String objectId) {
        return getWithCachePolicyAsync(objectId, this.cachePolicy);
    }

    public boolean hasCachedResult() {
        String raw = Parse.loadFromKeyValueCache(makeFindCommand(ParseUser.getCurrentSessionToken()).getCacheKey(), this.maxCacheAge);
        return raw != null;
    }

    public void clearCachedResult() {
        Parse.clearFromKeyValueCache(makeFindCommand(ParseUser.getCurrentSessionToken()).getCacheKey());
    }

    public static void clearAllCachedResults() {
        Parse.clearCacheDir();
    }

    public void getInBackground(final String objectId, GetCallback<T> callback) {
        doInBackground(new CallableWithCachePolicy<Task<T>>() { // from class: com.parse.ParseQuery.19
            @Override // com.parse.ParseQuery.CallableWithCachePolicy
            public Task<T> call(CachePolicy cachePolicy) {
                return ParseQuery.this.getWithCachePolicyAsync(objectId, cachePolicy);
            }
        }, callback);
    }

    public ParseQuery<T> whereEqualTo(String key, Object value) {
        checkIfRunning();
        this.where.put(key, value);
        return this;
    }

    private void addCondition(String key, String condition, Object value) {
        checkIfRunning();
        KeyConstraints whereValue = null;
        if (this.where.containsKey(key)) {
            Object existingValue = this.where.get(key);
            if (existingValue instanceof KeyConstraints) {
                whereValue = (KeyConstraints) existingValue;
            }
        }
        if (whereValue == null) {
            whereValue = new KeyConstraints();
        }
        whereValue.put(condition, value);
        this.where.put(key, whereValue);
    }

    public ParseQuery<T> whereLessThan(String key, Object value) {
        addCondition(key, "$lt", value);
        return this;
    }

    public ParseQuery<T> whereNotEqualTo(String key, Object value) {
        addCondition(key, "$ne", value);
        return this;
    }

    public ParseQuery<T> whereGreaterThan(String key, Object value) {
        addCondition(key, "$gt", value);
        return this;
    }

    public ParseQuery<T> whereLessThanOrEqualTo(String key, Object value) {
        addCondition(key, "$lte", value);
        return this;
    }

    public ParseQuery<T> whereGreaterThanOrEqualTo(String key, Object value) {
        addCondition(key, "$gte", value);
        return this;
    }

    public ParseQuery<T> whereContainedIn(String key, Collection<? extends Object> values) {
        addCondition(key, "$in", new ArrayList(values));
        return this;
    }

    public ParseQuery<T> whereContainsAll(String key, Collection<?> values) {
        addCondition(key, "$all", new ArrayList(values));
        return this;
    }

    public ParseQuery<T> whereMatchesQuery(String key, ParseQuery<?> query) {
        addCondition(key, "$inQuery", query);
        return this;
    }

    public ParseQuery<T> whereDoesNotMatchQuery(String key, ParseQuery<?> query) {
        addCondition(key, "$notInQuery", query);
        return this;
    }

    public ParseQuery<T> whereMatchesKeyInQuery(String key, String keyInQuery, ParseQuery<?> query) {
        JSONObject condition = new JSONObject();
        try {
            condition.put("key", keyInQuery);
            condition.put("query", query);
            addCondition(key, "$select", condition);
            return this;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public ParseQuery<T> whereDoesNotMatchKeyInQuery(String key, String keyInQuery, ParseQuery<?> query) {
        JSONObject condition = new JSONObject();
        try {
            condition.put("key", keyInQuery);
            condition.put("query", query);
            addCondition(key, "$dontSelect", condition);
            return this;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private ParseQuery<T> whereSatifiesAnyOf(List<ParseQuery<? extends T>> queries) {
        ArrayList<QueryConstraints> constraints = new ArrayList<>();
        for (ParseQuery<? extends T> query : queries) {
            if (query.limit >= 0) {
                throw new IllegalArgumentException("Cannot have limits in sub queries of an 'OR' query");
            }
            if (query.skip > 0) {
                throw new IllegalArgumentException("Cannot have skips in sub queries of an 'OR' query");
            }
            if (query.order != null) {
                throw new IllegalArgumentException("Cannot have an order in sub queries of an 'OR' query");
            }
            if (!query.include.isEmpty()) {
                throw new IllegalArgumentException("Cannot have an include in sub queries of an 'OR' query");
            }
            if (query.selectedKeys != null) {
                throw new IllegalArgumentException("Cannot have an selectKeys in sub queries of an 'OR' query");
            }
            constraints.add(query.getConstraints());
        }
        this.where.put("$or", constraints);
        return this;
    }

    public ParseQuery<T> whereNotContainedIn(String key, Collection<? extends Object> values) {
        addCondition(key, "$nin", new ArrayList(values));
        return this;
    }

    public ParseQuery<T> whereNear(String key, ParseGeoPoint point) {
        addCondition(key, "$nearSphere", point);
        return this;
    }

    public ParseQuery<T> whereWithinMiles(String key, ParseGeoPoint point, double maxDistance) {
        whereWithinRadians(key, point, maxDistance / ParseGeoPoint.EARTH_MEAN_RADIUS_MILE);
        return this;
    }

    public ParseQuery<T> whereWithinKilometers(String key, ParseGeoPoint point, double maxDistance) {
        whereWithinRadians(key, point, maxDistance / ParseGeoPoint.EARTH_MEAN_RADIUS_KM);
        return this;
    }

    public ParseQuery<T> whereWithinRadians(String key, ParseGeoPoint point, double maxDistance) {
        addCondition(key, "$nearSphere", point);
        addCondition(key, "$maxDistance", Double.valueOf(maxDistance));
        return this;
    }

    public ParseQuery<T> whereWithinGeoBox(String key, ParseGeoPoint southwest, ParseGeoPoint northeast) {
        ArrayList<Object> array = new ArrayList<>();
        array.add(southwest);
        array.add(northeast);
        HashMap<String, ArrayList<Object>> dictionary = new HashMap<>();
        dictionary.put("$box", array);
        addCondition(key, "$within", dictionary);
        return this;
    }

    public ParseQuery<T> whereMatches(String key, String regex) {
        addCondition(key, "$regex", regex);
        return this;
    }

    public ParseQuery<T> whereMatches(String key, String regex, String modifiers) {
        addCondition(key, "$regex", regex);
        if (modifiers.length() != 0) {
            addCondition(key, "$options", modifiers);
        }
        return this;
    }

    public ParseQuery<T> whereContains(String key, String substring) {
        String regex = Pattern.quote(substring);
        whereMatches(key, regex);
        return this;
    }

    public ParseQuery<T> whereStartsWith(String key, String prefix) {
        String regex = "^" + Pattern.quote(prefix);
        whereMatches(key, regex);
        return this;
    }

    public ParseQuery<T> whereEndsWith(String key, String suffix) {
        String regex = Pattern.quote(suffix) + "$";
        whereMatches(key, regex);
        return this;
    }

    public void include(String key) {
        checkIfRunning();
        this.include.add(key);
    }

    List<String> getIncludes() {
        return Collections.unmodifiableList(this.include);
    }

    public void selectKeys(Collection<String> keys) {
        checkIfRunning();
        if (this.selectedKeys == null) {
            this.selectedKeys = new ArrayList<>();
        }
        this.selectedKeys.addAll(keys);
    }

    public ParseQuery<T> whereExists(String key) {
        addCondition(key, "$exists", true);
        return this;
    }

    public ParseQuery<T> whereDoesNotExist(String key) {
        addCondition(key, "$exists", false);
        return this;
    }

    ParseQuery<T> whereRelatedTo(ParseObject parent, String key) {
        this.where.put("$relatedTo", new RelationConstraint(key, parent));
        return this;
    }

    ParseQuery<T> redirectClassNameForKey(String key) {
        this.extraOptions.put("redirectClassNameForKey", key);
        return this;
    }

    public ParseQuery<T> orderByAscending(String key) {
        checkIfRunning();
        this.order = key;
        return this;
    }

    public ParseQuery<T> addAscendingOrder(String key) {
        checkIfRunning();
        if (this.order == null) {
            this.order = key;
        } else {
            this.order += "," + key;
        }
        return this;
    }

    public ParseQuery<T> orderByDescending(String key) {
        checkIfRunning();
        this.order = "-" + key;
        return this;
    }

    public ParseQuery<T> addDescendingOrder(String key) {
        checkIfRunning();
        if (this.order == null) {
            this.order = "-" + key;
        } else {
            this.order += ",-" + key;
        }
        return this;
    }

    String[] sortKeys() {
        return this.order == null ? new String[0] : this.order.split(",");
    }

    public void setLimit(int newLimit) {
        checkIfRunning();
        this.limit = newLimit;
    }

    public void setTrace(boolean shouldTrace) {
        this.trace = shouldTrace;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setSkip(int newSkip) {
        checkIfRunning();
        this.skip = newSkip;
    }

    public int getSkip() {
        return this.skip;
    }

    public String getClassName() {
        return this.className;
    }
}
