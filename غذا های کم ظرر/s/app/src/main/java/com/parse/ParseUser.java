package com.parse;

import com.parse.ParseAuthenticationProvider;
import com.parse.ParseFacebookUtils;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@ParseClassName("_User")
/* loaded from: classes.dex */
public class ParseUser extends ParseObject {
    private static final String CURRENT_USER_FILENAME = "currentUser";
    private static boolean autoUserEnabled;
    private static ParseUser currentUser;
    private boolean isNew;
    private String password;
    private String sessionToken;
    private static Map<String, ParseAuthenticationProvider> authenticationProviders = new HashMap();
    private static final Object currentUserMutex = new Object();
    private static boolean currentUserMatchesDisk = false;
    private boolean isLazy = false;
    private boolean isCurrentUser = false;
    private final JSONObject authData = new JSONObject();
    private final Set<String> linkedServiceNames = new HashSet();
    private final Set<String> readOnlyLinkedServiceNames = Collections.unmodifiableSet(this.linkedServiceNames);

    static ParseUser logInLazyUser(String authType, JSONObject authData) {
        ParseUser user;
        synchronized (currentUserMutex) {
            user = (ParseUser) ParseObject.create(ParseUser.class);
            user.isCurrentUser = true;
            user.isLazy = true;
            try {
                user.authData.put(authType, authData);
                user.linkedServiceNames.add(authType);
                currentUser = user;
                currentUserMatchesDisk = false;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return user;
    }

    boolean isLazy() {
        boolean z;
        synchronized (this.mutex) {
            z = this.isLazy;
        }
        return z;
    }

    public boolean isAuthenticated() {
        boolean z;
        synchronized (this.mutex) {
            z = isLazy() || !(this.sessionToken == null || getCurrentUser() == null || !getObjectId().equals(getCurrentUser().getObjectId()));
        }
        return z;
    }

    @Override // com.parse.ParseObject
    public void remove(String key) {
        if ("username".equals(key)) {
            throw new IllegalArgumentException("Can't remove the username key.");
        }
        super.remove(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.parse.ParseObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    org.json.JSONObject toJSONObjectForSaving(java.util.Map<java.lang.String, com.parse.ParseFieldOperation> r6, com.parse.ParseObjectEncodingStrategy r7) {
        /*
            r5 = this;
            java.lang.Object r3 = r5.mutex
            monitor-enter(r3)
            org.json.JSONObject r1 = super.toJSONObjectForSaving(r6, r7)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = r5.sessionToken     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L12
            java.lang.String r2 = "session_token"
            java.lang.String r4 = r5.sessionToken     // Catch: org.json.JSONException -> L23 java.lang.Throwable -> L2c
            r1.put(r2, r4)     // Catch: org.json.JSONException -> L23 java.lang.Throwable -> L2c
        L12:
            org.json.JSONObject r2 = r5.authData     // Catch: java.lang.Throwable -> L2c
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L2c
            if (r2 <= 0) goto L21
            java.lang.String r2 = "auth_data"
            org.json.JSONObject r4 = r5.authData     // Catch: java.lang.Throwable -> L2c org.json.JSONException -> L2f
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L2c org.json.JSONException -> L2f
        L21:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return r1
        L23:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = "could not encode value for key: sessionToken"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L2c
        L2c:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r2
        L2f:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = "could not attach key: auth_data"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.parse.ParseUser.toJSONObjectForSaving(java.util.Map, com.parse.ParseObjectEncodingStrategy):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.parse.ParseObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    org.json.JSONObject toJSONObjectForDataFile(boolean r6, com.parse.ParseObjectEncodingStrategy r7) {
        /*
            r5 = this;
            java.lang.Object r3 = r5.mutex
            monitor-enter(r3)
            org.json.JSONObject r1 = super.toJSONObjectForDataFile(r6, r7)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = r5.sessionToken     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L12
            java.lang.String r2 = "session_token"
            java.lang.String r4 = r5.sessionToken     // Catch: org.json.JSONException -> L23 java.lang.Throwable -> L2c
            r1.put(r2, r4)     // Catch: org.json.JSONException -> L23 java.lang.Throwable -> L2c
        L12:
            org.json.JSONObject r2 = r5.authData     // Catch: java.lang.Throwable -> L2c
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L2c
            if (r2 <= 0) goto L21
            java.lang.String r2 = "auth_data"
            org.json.JSONObject r4 = r5.authData     // Catch: java.lang.Throwable -> L2c org.json.JSONException -> L2f
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L2c org.json.JSONException -> L2f
        L21:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return r1
        L23:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = "could not encode value for key: sessionToken"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L2c
        L2c:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r2
        L2f:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = "could not attach key: auth_data"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.parse.ParseUser.toJSONObjectForDataFile(boolean, com.parse.ParseObjectEncodingStrategy):org.json.JSONObject");
    }

    @Override // com.parse.ParseObject
    void mergeFromObject(ParseObject other) {
        synchronized (this.mutex) {
            super.mergeFromObject(other);
            if (other instanceof ParseUser) {
                this.sessionToken = ((ParseUser) other).sessionToken;
                this.isNew = ((ParseUser) other).isNew();
                Iterator<String> key = this.authData.keys();
                while (key.hasNext()) {
                    key.next();
                    key.remove();
                }
                Iterator<String> key2 = ((ParseUser) other).authData.keys();
                while (key2.hasNext()) {
                    String k = key2.next();
                    try {
                        Object v = ((ParseUser) other).authData.get(k);
                        this.authData.put(k, v);
                    } catch (JSONException e) {
                        throw new RuntimeException("A JSONException occurred where one was not possible.");
                    }
                }
                this.linkedServiceNames.clear();
                this.linkedServiceNames.addAll(((ParseUser) other).linkedServiceNames);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000e, B:7:0x0016, B:9:0x001e, B:10:0x0028, B:12:0x002e, B:14:0x0043, B:15:0x0048, B:26:0x0061, B:28:0x0069, B:29:0x0071, B:32:0x0074, B:33:0x0079, B:18:0x004d, B:19:0x0052, B:24:0x0057, B:25:0x0060), top: B:36:0x0003, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x001e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.parse.ParseObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mergeFromServer(org.json.JSONObject r8, com.parse.ParseDecoder r9, boolean r10) {
        /*
            r7 = this;
            java.lang.Object r5 = r7.mutex
            monitor-enter(r5)
            super.mergeFromServer(r8, r9, r10)     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = "session_token"
            boolean r4 = r8.has(r4)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L16
            java.lang.String r4 = "session_token"
            java.lang.String r4 = r8.getString(r4)     // Catch: java.lang.Throwable -> L53 org.json.JSONException -> L56
            r7.sessionToken = r4     // Catch: java.lang.Throwable -> L53 org.json.JSONException -> L56
        L16:
            java.lang.String r4 = "auth_data"
            boolean r4 = r8.has(r4)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L61
            java.lang.String r4 = "auth_data"
            org.json.JSONObject r3 = r8.getJSONObject(r4)     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            java.util.Iterator r1 = r3.keys()     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
        L28:
            boolean r4 = r1.hasNext()     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            if (r4 == 0) goto L61
            java.lang.Object r2 = r1.next()     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            java.lang.String r2 = (java.lang.String) r2     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            org.json.JSONObject r4 = r7.authData     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            java.lang.Object r6 = r3.get(r2)     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            r4.put(r2, r6)     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            boolean r4 = r3.isNull(r2)     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            if (r4 != 0) goto L48
            java.util.Set<java.lang.String> r4 = r7.linkedServiceNames     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            r4.add(r2)     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
        L48:
            r7.synchronizeAuthData(r2)     // Catch: org.json.JSONException -> L4c java.lang.Throwable -> L53
            goto L28
        L4c:
            r0 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L53
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L53
            throw r4     // Catch: java.lang.Throwable -> L53
        L53:
            r4 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            throw r4
        L56:
            r0 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = r0.getMessage()     // Catch: java.lang.Throwable -> L53
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L53
            throw r4     // Catch: java.lang.Throwable -> L53
        L61:
            java.lang.String r4 = "is_new"
            boolean r4 = r8.has(r4)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L71
            java.lang.String r4 = "is_new"
            boolean r4 = r8.getBoolean(r4)     // Catch: java.lang.Throwable -> L53 org.json.JSONException -> L73
            r7.isNew = r4     // Catch: java.lang.Throwable -> L53 org.json.JSONException -> L73
        L71:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            return
        L73:
            r0 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L53
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L53
            throw r4     // Catch: java.lang.Throwable -> L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.parse.ParseUser.mergeFromServer(org.json.JSONObject, com.parse.ParseDecoder, boolean):void");
    }

    boolean isCurrentUser() {
        boolean z;
        synchronized (this.mutex) {
            z = this.isCurrentUser;
        }
        return z;
    }

    void cleanUpAuthData() {
        synchronized (this.mutex) {
            if (isCurrentUser()) {
                Iterator<String> i = this.authData.keys();
                while (i.hasNext()) {
                    String key = i.next();
                    if (this.authData.isNull(key)) {
                        i.remove();
                        this.linkedServiceNames.remove(key);
                        if (authenticationProviders.containsKey(key)) {
                            authenticationProviders.get(key).restoreAuthentication(null);
                        }
                    }
                }
            }
        }
    }

    public void setUsername(String username) {
        put("username", username);
    }

    public String getUsername() {
        return getString("username");
    }

    public void setPassword(String password) {
        synchronized (this.mutex) {
            this.password = password;
            this.dirty = true;
        }
    }

    public void setEmail(String email) {
        put(ParseFacebookUtils.Permissions.User.EMAIL, email);
    }

    public String getEmail() {
        return getString(ParseFacebookUtils.Permissions.User.EMAIL);
    }

    @Override // com.parse.ParseObject
    public void put(String key, Object value) {
        synchronized (this.mutex) {
            if ("username".equals(key)) {
                stripAnonymity();
            }
            super.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stripAnonymity() {
        synchronized (this.mutex) {
            if (ParseAnonymousUtils.isLinked(this)) {
                this.linkedServiceNames.remove("anonymous");
                try {
                    this.authData.put("anonymous", JSONObject.NULL);
                    this.dirty = true;
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreAnonymity(JSONObject anonymousData) {
        synchronized (this.mutex) {
            if (anonymousData != null) {
                this.linkedServiceNames.add("anonymous");
                try {
                    this.authData.put("anonymous", anonymousData);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public String getSessionToken() {
        String str;
        synchronized (this.mutex) {
            str = this.sessionToken;
        }
        return str;
    }

    @Override // com.parse.ParseObject
    void validateSave() {
        synchronized (this.mutex) {
            if (getObjectId() == null) {
                throw new IllegalArgumentException("Cannot save a ParseUser until it has been signed up. Call signUp first.");
            }
            if (!isAuthenticated() && isDirty() && !getObjectId().equals(getCurrentUser().getObjectId())) {
                throw new IllegalArgumentException("Cannot save a ParseUser that is not authenticated.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.parse.ParseObject
    Task<Void> saveAsync(Task<Void> task) {
        Task taskOnSuccessTask;
        synchronized (this.mutex) {
            if (isLazy()) {
                taskOnSuccessTask = resolveLazinessAsync(task);
            } else {
                taskOnSuccessTask = super.saveAsync(task).onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Void> then(Task<Void> task2) throws Exception {
                        Task<Void> taskSaveCurrentUserAsync;
                        synchronized (ParseUser.this.mutex) {
                            ParseUser.this.cleanUpAuthData();
                            taskSaveCurrentUserAsync = ParseUser.this.isCurrentUser() ? ParseUser.saveCurrentUserAsync(ParseUser.this) : Task.forResult(null);
                        }
                        return taskSaveCurrentUserAsync;
                    }
                });
            }
        }
        return taskOnSuccessTask;
    }

    @Override // com.parse.ParseObject
    void validateDelete() {
        synchronized (this.mutex) {
            super.validateDelete();
            if (!isAuthenticated() && isDirty()) {
                throw new IllegalArgumentException("Cannot delete a ParseUser that is not authenticated.");
            }
        }
    }

    @Override // com.parse.ParseObject
    public ParseUser fetch() throws ParseException {
        return (ParseUser) super.fetch();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.parse.ParseObject
    public <T extends ParseObject> Task<T> fetchAsync(Task<Void> task) {
        Task<T> taskForResult;
        synchronized (this.mutex) {
            taskForResult = isLazy() ? Task.forResult(this) : (Task<T>) super.fetchAsync(task).onSuccessTask(new Continuation<T, Task<T>>() { // from class: com.parse.ParseUser.2
                @Override // com.parse.Continuation
                public Task<T> then(final Task<T> fetchAsyncTask) throws Exception {
                    synchronized (ParseUser.this.mutex) {
                        ParseUser.this.cleanUpAuthData();
                        if (ParseUser.this.isCurrentUser()) {
                            fetchAsyncTask = ParseUser.saveCurrentUserAsync(ParseUser.this).continueWithTask(new Continuation<Void, Task<T>>() { // from class: com.parse.ParseUser.2.1
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // com.parse.Continuation
                                public Task<T> then(Task<Void> task2) throws Exception {
                                    return fetchAsyncTask;
                                }
                            });
                        }
                    }
                    return fetchAsyncTask;
                }
            });
        }
        return taskForResult;
    }

    @Override // com.parse.ParseObject
    ParseCommand constructSaveCommand(Map<String, ParseFieldOperation> operations, ParseObjectEncodingStrategy objectEncoder, String sessionToken) throws ParseException {
        ParseCommand command;
        synchronized (this.mutex) {
            command = super.constructSaveCommand(operations, objectEncoder, sessionToken);
            if (command == null) {
                command = null;
            } else {
                if (this.password != null) {
                    command.put("user_password", this.password);
                }
                if (this.authData.length() > 0) {
                    command.put("auth_data", this.authData);
                }
            }
        }
        return command;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ParseCommand constructSignUpCommand(Map<String, ParseFieldOperation> operations, String sessionToken) throws ParseException {
        ParseCommand command = constructSaveCommand(operations, PointerEncodingStrategy.get(), sessionToken);
        command.setOp("user_signup");
        return command;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ParseCommand constructSignUpOrLoginCommand(Map<String, ParseFieldOperation> operations) throws ParseException {
        ParseCommand command;
        synchronized (this.mutex) {
            command = new ParseCommand("user_signup_or_login", null);
            JSONObject params = toJSONObjectForSaving(operations, PointerEncodingStrategy.get());
            Iterator keys = params.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                try {
                    Object value = params.get(key);
                    if (value instanceof JSONObject) {
                        command.put(key, (JSONObject) value);
                    } else if (value instanceof JSONArray) {
                        command.put(key, (JSONArray) value);
                    } else if (value instanceof String) {
                        command.put(key, (String) value);
                    } else {
                        command.put(key, params.getInt(key));
                    }
                } catch (JSONException e) {
                }
            }
            if (this.password != null) {
                command.put("user_password", this.password);
            }
        }
        return command;
    }

    private static ParseCommand constructPasswordResetCommand(String email, String sessionToken) {
        ParseCommand command = new ParseCommand("user_request_password_reset", sessionToken);
        command.put(ParseFacebookUtils.Permissions.User.EMAIL, email);
        return command;
    }

    private Task<Void> signUpAsync() {
        return this.taskQueue.enqueue(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return ParseUser.this.signUpAsync(task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> signUpAsync(Task<Void> toAwait) {
        Task<Void> taskSaveAsync;
        synchronized (this.mutex) {
            final String sessionToken = getCurrentSessionToken();
            if (getUsername() == null || getUsername().length() == 0) {
                throw new IllegalArgumentException("Username cannot be missing or blank");
            }
            if (this.password == null) {
                throw new IllegalArgumentException("Password cannot be missing or blank");
            }
            if (getObjectId() != null) {
                try {
                    if (this.authData.has("anonymous") && this.authData.get("anonymous") == JSONObject.NULL) {
                        taskSaveAsync = saveAsync(toAwait);
                    } else {
                        throw new IllegalArgumentException("Cannot sign up a user that has already signed up.");
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            } else {
                if (this.operationSetQueue.size() > 1) {
                    throw new IllegalArgumentException("Cannot sign up a user that is already signing up.");
                }
                if (getCurrentUser() != null && ParseAnonymousUtils.isLinked(getCurrentUser())) {
                    if (isCurrentUser()) {
                        throw new IllegalArgumentException("Attempt to merge currentUser with itself.");
                    }
                    checkForChangesToMutableContainers();
                    getCurrentUser().checkForChangesToMutableContainers();
                    getCurrentUser().copyChangesFrom(this);
                    getCurrentUser().dirty = true;
                    getCurrentUser().setPassword(this.password);
                    getCurrentUser().setUsername(getUsername());
                    revert();
                    taskSaveAsync = getCurrentUser().saveAsync(toAwait).onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.4
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Void> task) throws Exception {
                            Task<Void> taskSaveCurrentUserAsync;
                            synchronized (ParseUser.this.mutex) {
                                ParseUser.this.mergeFromObject(ParseUser.getCurrentUser());
                                taskSaveCurrentUserAsync = ParseUser.saveCurrentUserAsync(ParseUser.this);
                            }
                            return taskSaveCurrentUserAsync;
                        }
                    });
                } else {
                    taskSaveAsync = Task.call(new Callable<Map<String, ParseFieldOperation>>() { // from class: com.parse.ParseUser.6
                        @Override // java.util.concurrent.Callable
                        public Map<String, ParseFieldOperation> call() throws Exception {
                            Map<String, ParseFieldOperation> mapStartSave;
                            synchronized (ParseUser.this.mutex) {
                                mapStartSave = ParseUser.this.startSave();
                            }
                            return mapStartSave;
                        }
                    }).continueWithTask(TaskQueue.waitFor(toAwait)).onSuccessTask(new Continuation<Map<String, ParseFieldOperation>, Task<Void>>() { // from class: com.parse.ParseUser.5
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Map<String, ParseFieldOperation>> task) throws Exception {
                            final Map<String, ParseFieldOperation> operations = task.getResult();
                            final ParseCommand command = ParseUser.this.constructSignUpCommand(operations, sessionToken);
                            return command == null ? Task.forResult(null) : command.executeAsync().continueWithTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseUser.5.1
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // com.parse.Continuation
                                public Task<Void> then(Task<Object> task2) throws Exception {
                                    Task<Void> taskMakeVoid;
                                    synchronized (ParseUser.this.mutex) {
                                        ParseUser.this.handleSaveResult(command.getOp(), (JSONObject) task2.getResult(), operations);
                                        if (task2.isCancelled() || task2.isFaulted()) {
                                            taskMakeVoid = task2.makeVoid();
                                        } else {
                                            ParseUser.this.isNew = true;
                                            taskMakeVoid = ParseUser.saveCurrentUserAsync(ParseUser.this);
                                        }
                                    }
                                    return taskMakeVoid;
                                }
                            });
                        }
                    });
                }
            }
            return taskSaveAsync;
        }
    }

    public void signUp() throws Exception {
        Parse.waitForTask(signUpAsync());
    }

    public void signUpInBackground(SignUpCallback callback) {
        Parse.callbackOnMainThreadAsync(signUpAsync(), callback);
    }

    private static ParseCommand constructLogInCommand(String username, String password) {
        ParseCommand command = new ParseCommand("user_login", null);
        command.put("username", username);
        command.put("user_password", password);
        return command;
    }

    private static Task<ParseUser> logInAsync(String username, String password) {
        if (username == null) {
            throw new IllegalArgumentException("Must specify a username for the user to log in with");
        }
        if (password == null) {
            throw new IllegalArgumentException("Must specify a password for the user to log in with");
        }
        final Capture<ParseUser> userResult = new Capture<>();
        ParseCommand command = constructLogInCommand(username, password);
        return command.executeAsync().onSuccessTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseUser.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Object> task) throws Exception {
                if (task.getResult() == JSONObject.NULL) {
                    throw new ParseException(ParseException.OBJECT_NOT_FOUND, "invalid login credentials");
                }
                ParseUser user = (ParseUser) ParseObject.create(ParseUser.class);
                user.handleFetchResult((JSONObject) task.getResult());
                userResult.set(user);
                return ParseUser.saveCurrentUserAsync(user);
            }
        }).onSuccess(new Continuation<Void, ParseUser>() { // from class: com.parse.ParseUser.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public ParseUser then(Task<Void> task) throws Exception {
                return (ParseUser) userResult.get();
            }
        });
    }

    private static ParseCommand constructBecomeCommand(String sessionToken) {
        ParseCommand command = new ParseCommand("client_me", sessionToken);
        return command;
    }

    private static Task<ParseUser> becomeAsync(String sessionToken) {
        if (sessionToken == null) {
            throw new IllegalArgumentException("Must specify a sessionToken for the user to log in with");
        }
        final Capture<ParseUser> userResult = new Capture<>();
        ParseCommand command = constructBecomeCommand(sessionToken);
        return command.executeAsync().onSuccessTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseUser.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Object> task) throws Exception {
                if (task.getResult() == JSONObject.NULL) {
                    throw new ParseException(ParseException.OBJECT_NOT_FOUND, "invalid login credentials");
                }
                ParseUser user = (ParseUser) ParseObject.create(ParseUser.class);
                user.handleFetchResult((JSONObject) task.getResult());
                userResult.set(user);
                return ParseUser.saveCurrentUserAsync(user);
            }
        }).onSuccess(new Continuation<Void, ParseUser>() { // from class: com.parse.ParseUser.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public ParseUser then(Task<Void> task) throws Exception {
                return (ParseUser) userResult.get();
            }
        });
    }

    public static ParseUser logIn(String username, String password) throws ParseException {
        return (ParseUser) Parse.waitForTask(logInAsync(username, password));
    }

    public static void logInInBackground(String username, String password, LogInCallback callback) {
        Parse.callbackOnMainThreadAsync(logInAsync(username, password), callback);
    }

    public static ParseUser become(String sessionToken) throws ParseException {
        return (ParseUser) Parse.waitForTask(becomeAsync(sessionToken));
    }

    public static void becomeInBackground(String sessionToken, LogInCallback callback) {
        Parse.callbackOnMainThreadAsync(becomeAsync(sessionToken), callback);
    }

    public static ParseUser getCurrentUser() {
        ParseUser parseUser;
        synchronized (currentUserMutex) {
            checkApplicationContext();
            if (currentUser != null) {
                parseUser = currentUser;
            } else if (currentUserMatchesDisk) {
                if (isAutomaticUserEnabled()) {
                    ParseAnonymousUtils.lazyLogIn();
                }
                parseUser = currentUser;
            } else {
                currentUserMatchesDisk = true;
                ParseObject user = getFromDisk(Parse.applicationContext, CURRENT_USER_FILENAME);
                if (user == null) {
                    if (isAutomaticUserEnabled()) {
                        ParseAnonymousUtils.lazyLogIn();
                    }
                    parseUser = currentUser;
                } else {
                    currentUser = (ParseUser) user;
                    currentUser.isCurrentUser = true;
                    parseUser = currentUser;
                }
            }
        }
        return parseUser;
    }

    static String getCurrentSessionToken() {
        String sessionToken;
        synchronized (currentUserMutex) {
            sessionToken = getCurrentUser() != null ? getCurrentUser().getSessionToken() : null;
        }
        return sessionToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task<Void> saveCurrentUserAsync(ParseUser user) {
        Task<Void> taskForResult;
        synchronized (currentUserMutex) {
            checkApplicationContext();
            if (currentUser != user) {
                logOut();
            }
            synchronized (user.mutex) {
                user.isCurrentUser = true;
                user.synchronizeAllAuthData();
                user.saveToDisk(Parse.applicationContext, CURRENT_USER_FILENAME);
            }
            currentUserMatchesDisk = true;
            currentUser = user;
            taskForResult = Task.forResult(null);
        }
        return taskForResult;
    }

    public static void logOut() {
        synchronized (currentUserMutex) {
            checkApplicationContext();
            if (currentUser != null) {
                synchronized (currentUser.mutex) {
                    for (String authType : currentUser.getLinkedServiceNames()) {
                        currentUser.logOutWith(authType);
                    }
                    currentUser.isCurrentUser = false;
                    currentUser.sessionToken = null;
                }
            }
            currentUserMatchesDisk = true;
            currentUser = null;
            File file = new File(Parse.getParseDir(), CURRENT_USER_FILENAME);
            file.delete();
        }
    }

    private static Task<Void> requestPasswordResetAsync(String email) {
        return constructPasswordResetCommand(email, getCurrentSessionToken()).executeAsync().makeVoid();
    }

    public static void requestPasswordReset(String email) throws Exception {
        Parse.waitForTask(requestPasswordResetAsync(email));
    }

    public static void requestPasswordResetInBackground(String email, RequestPasswordResetCallback callback) {
        Parse.callbackOnMainThreadAsync(requestPasswordResetAsync(email), callback);
    }

    private static void checkApplicationContext() {
        if (Parse.applicationContext == null) {
            throw new RuntimeException("You must call Parse.initialize(context, oauthKey, oauthSecret) before using the Parse library.");
        }
    }

    @Override // com.parse.ParseObject
    public ParseUser fetchIfNeeded() throws ParseException {
        return (ParseUser) super.fetchIfNeeded();
    }

    Set<String> getLinkedServiceNames() {
        Set<String> set;
        synchronized (this.mutex) {
            set = this.readOnlyLinkedServiceNames;
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void synchronizeAuthData(String authType) {
        synchronized (this.mutex) {
            if (isCurrentUser()) {
                if (authenticationProviders.containsKey(authType)) {
                    ParseAuthenticationProvider provider = authenticationProviders.get(authType);
                    boolean success = provider.restoreAuthentication(this.authData.optJSONObject(provider.getAuthType()));
                    if (!success) {
                        unlinkFromAsync(authType);
                    }
                }
            }
        }
    }

    private void synchronizeAllAuthData() {
        synchronized (this.mutex) {
            if (this.authData != null) {
                Iterator<String> authTypes = this.authData.keys();
                while (authTypes.hasNext()) {
                    synchronizeAuthData(authTypes.next());
                }
            }
        }
    }

    Task<Void> unlinkFromAsync(final String authType) {
        Task<Void> taskForResult;
        synchronized (this.mutex) {
            taskForResult = authType == null ? Task.forResult(null) : Task.forResult(null).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.11
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.parse.Continuation
                public Task<Void> then(Task<Void> task) throws Exception {
                    Task<Void> taskForResult2;
                    synchronized (ParseUser.this.mutex) {
                        if (ParseUser.this.authData.has(authType)) {
                            ParseUser.this.authData.put(authType, JSONObject.NULL);
                            ParseUser.this.dirty = true;
                            taskForResult2 = ParseUser.this.saveAsync();
                        } else {
                            taskForResult2 = Task.forResult(null);
                        }
                    }
                    return taskForResult2;
                }
            });
        }
        return taskForResult;
    }

    static void registerAuthenticationProvider(ParseAuthenticationProvider provider) {
        authenticationProviders.put(provider.getAuthType(), provider);
        if (getCurrentUser() != null) {
            getCurrentUser().synchronizeAuthData(provider.getAuthType());
        }
    }

    static Task<ParseUser> logInWithAsync(String authType) {
        if (!authenticationProviders.containsKey(authType)) {
            throw new IllegalArgumentException("No authentication provider could be found for the provided authType");
        }
        return logInWithAsync(authenticationProviders.get(authType));
    }

    static Task<ParseUser> logInWithAsync(final String authType, final JSONObject authData) {
        final Continuation<Void, Task<ParseUser>> logInWithTask = new Continuation<Void, Task<ParseUser>>() { // from class: com.parse.ParseUser.12
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<ParseUser> then(Task<Void> task) throws Exception {
                final ParseUser user = (ParseUser) ParseObject.create(ParseUser.class);
                try {
                    user.authData.put(authType, authData);
                    user.linkedServiceNames.add(authType);
                    final Map<String, ParseFieldOperation> operations = user.startSave();
                    final ParseCommand command = user.constructSignUpOrLoginCommand(operations);
                    return command.executeAsync().continueWithTask(new Continuation<Object, Task<Object>>() { // from class: com.parse.ParseUser.12.3
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Object> then(Task<Object> task2) throws Exception {
                            user.handleSaveResult(command.getOp(), (JSONObject) task2.getResult(), operations);
                            return null;
                        }
                    }).onSuccessTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseUser.12.2
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Object> task2) throws Exception {
                            Task<Void> taskSaveCurrentUserAsync;
                            synchronized (user.mutex) {
                                user.synchronizeAuthData(authType);
                                taskSaveCurrentUserAsync = ParseUser.saveCurrentUserAsync(user);
                            }
                            return taskSaveCurrentUserAsync;
                        }
                    }).continueWith(new Continuation<Void, ParseUser>() { // from class: com.parse.ParseUser.12.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public ParseUser then(Task<Void> task2) throws Exception {
                            return user;
                        }
                    });
                } catch (JSONException e) {
                    throw new ParseException(e);
                }
            }
        };
        final ParseUser user = getCurrentUser();
        if (user != null) {
            synchronized (user.mutex) {
                if (ParseAnonymousUtils.isLinked(user)) {
                    if (user.isLazy()) {
                        final JSONObject oldAnonymousData = user.authData.optJSONObject("anonymous");
                        return user.taskQueue.enqueue(new Continuation<Void, Task<ParseUser>>() { // from class: com.parse.ParseUser.13
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.parse.Continuation
                            public Task<ParseUser> then(Task<Void> task) throws Exception {
                                return Task.forResult(null).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.13.2
                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // com.parse.Continuation
                                    public Task<Void> then(Task<Void> task2) throws Exception {
                                        Task<Void> taskResolveLazinessAsync;
                                        synchronized (ParseUser.this.mutex) {
                                            ParseUser.this.stripAnonymity();
                                            ParseUser.this.authData.put(authType, authData);
                                            ParseUser.this.linkedServiceNames.add(authType);
                                            taskResolveLazinessAsync = ParseUser.this.resolveLazinessAsync(task2);
                                        }
                                        return taskResolveLazinessAsync;
                                    }
                                }).continueWithTask(new Continuation<Void, Task<ParseUser>>() { // from class: com.parse.ParseUser.13.1
                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // com.parse.Continuation
                                    public Task<ParseUser> then(Task<Void> task2) throws Exception {
                                        Task<ParseUser> taskForResult;
                                        synchronized (ParseUser.this.mutex) {
                                            if (task2.isFaulted()) {
                                                ParseUser.this.authData.remove(authType);
                                                ParseUser.this.linkedServiceNames.remove(authType);
                                                ParseUser.this.restoreAnonymity(oldAnonymousData);
                                                taskForResult = Task.forError(task2.getError());
                                            } else if (task2.isCancelled()) {
                                                taskForResult = Task.cancelled();
                                            } else {
                                                taskForResult = Task.forResult(ParseUser.this);
                                            }
                                        }
                                        return taskForResult;
                                    }
                                });
                            }
                        });
                    }
                    return user.linkWithAsync(authType, authData).continueWithTask(new Continuation<Void, Task<ParseUser>>() { // from class: com.parse.ParseUser.14
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<ParseUser> then(Task<Void> task) throws Exception {
                            if (task.isFaulted() && (task.getError() instanceof ParseException) && ((ParseException) task.getError()).getCode() == 208) {
                                return Task.forResult(null).continueWithTask(logInWithTask);
                            }
                            if (task.isCancelled()) {
                                return Task.cancelled();
                            }
                            return Task.forResult(user);
                        }
                    });
                }
            }
        }
        return Task.forResult(null).continueWithTask(logInWithTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> resolveLazinessAsync(Task<Void> task) {
        Task taskOnSuccessTask;
        synchronized (this.mutex) {
            if (!isLazy()) {
                taskOnSuccessTask = Task.forResult(null);
            } else if (this.linkedServiceNames.size() == 0) {
                taskOnSuccessTask = signUpAsync(task).onSuccess(new Continuation<Void, Void>() { // from class: com.parse.ParseUser.15
                    @Override // com.parse.Continuation
                    public Void then(Task<Void> task2) throws Exception {
                        synchronized (ParseUser.this.mutex) {
                            ParseUser.this.isLazy = false;
                        }
                        return null;
                    }
                });
            } else {
                final Capture capture = new Capture();
                taskOnSuccessTask = Task.call(new Callable<Map<String, ParseFieldOperation>>() { // from class: com.parse.ParseUser.18
                    @Override // java.util.concurrent.Callable
                    public Map<String, ParseFieldOperation> call() throws Exception {
                        return ParseUser.this.startSave();
                    }
                }).onSuccessTask(TaskQueue.waitFor(task)).onSuccessTask(new Continuation<Map<String, ParseFieldOperation>, Task<Object>>() { // from class: com.parse.ParseUser.17
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Object> then(Task<Map<String, ParseFieldOperation>> task2) throws Exception {
                        capture.set(task2.getResult());
                        ParseCommand command = ParseUser.this.constructSignUpOrLoginCommand((Map) capture.get());
                        return command.executeAsync();
                    }
                }).onSuccessTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseUser.16
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Void> then(Task<Object> task2) throws Exception {
                        Task<Void> taskSaveCurrentUserAsync;
                        synchronized (ParseUser.this.mutex) {
                            JSONObject commandResult = (JSONObject) task2.getResult();
                            ParseUser.this.handleSaveResult("create", commandResult, (Map) capture.get());
                            if (commandResult.optBoolean("is_new")) {
                                ParseUser.this.isLazy = false;
                                taskSaveCurrentUserAsync = Task.forResult(null);
                            } else {
                                ParseUser newUser = (ParseUser) ParseObject.create(ParseUser.class);
                                newUser.handleFetchResult(commandResult);
                                taskSaveCurrentUserAsync = ParseUser.saveCurrentUserAsync(newUser);
                            }
                        }
                        return taskSaveCurrentUserAsync;
                    }
                });
            }
        }
        return taskOnSuccessTask;
    }

    private static Task<JSONObject> authenticateAsync(ParseAuthenticationProvider authenticator) {
        final Task<JSONObject>.TaskCompletionSource tcs = Task.create();
        authenticator.authenticate(new ParseAuthenticationProvider.ParseAuthenticationCallback() { // from class: com.parse.ParseUser.19
            @Override // com.parse.ParseAuthenticationProvider.ParseAuthenticationCallback
            public void onSuccess(JSONObject authData) {
                tcs.setResult(authData);
            }

            @Override // com.parse.ParseAuthenticationProvider.ParseAuthenticationCallback
            public void onCancel() {
                tcs.setCancelled();
            }

            @Override // com.parse.ParseAuthenticationProvider.ParseAuthenticationCallback
            public void onError(Throwable error) {
                tcs.setError(new ParseException(error));
            }
        });
        return tcs.getTask();
    }

    private static Task<ParseUser> logInWithAsync(final ParseAuthenticationProvider authenticator) {
        return authenticateAsync(authenticator).onSuccessTask(new Continuation<JSONObject, Task<ParseUser>>() { // from class: com.parse.ParseUser.20
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<ParseUser> then(Task<JSONObject> task) throws Exception {
                return ParseUser.logInWithAsync(authenticator.getAuthType(), task.getResult());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> linkWithAsync(final String authType, final JSONObject authData, final Task<Void> toAwait) {
        Task<Void> taskContinueWithTask;
        final JSONObject oldAnonymousData = authData.optJSONObject("anonymous");
        synchronized (this.mutex) {
            taskContinueWithTask = Task.call(new Callable<Void>() { // from class: com.parse.ParseUser.23
                @Override // java.util.concurrent.Callable
                public Void call() throws Exception {
                    synchronized (ParseUser.this.mutex) {
                        ParseUser.this.authData.put(authType, authData);
                        ParseUser.this.linkedServiceNames.add(authType);
                        ParseUser.this.stripAnonymity();
                        ParseUser.this.dirty = true;
                    }
                    return null;
                }
            }).onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.22
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.parse.Continuation
                public Task<Void> then(Task<Void> task) throws Exception {
                    return ParseUser.this.saveAsync(toAwait);
                }
            }).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.21
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.parse.Continuation
                public Task<Void> then(Task<Void> task) throws Exception {
                    synchronized (ParseUser.this.mutex) {
                        if (task.isFaulted() || task.isCancelled()) {
                            ParseUser.this.restoreAnonymity(oldAnonymousData);
                        } else {
                            ParseUser.this.synchronizeAuthData(authType);
                        }
                    }
                    return task;
                }
            });
        }
        return taskContinueWithTask;
    }

    Task<Void> linkWithAsync(final String authType, final JSONObject authData) {
        return this.taskQueue.enqueue(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseUser.24
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return ParseUser.this.linkWithAsync(authType, authData, task);
            }
        });
    }

    Task<Void> linkWithAsync(String authType) {
        if (!authenticationProviders.containsKey(authType)) {
            throw new IllegalArgumentException("No authentication provider could be found for the provided authType");
        }
        return linkWithAsync(authenticationProviders.get(authType));
    }

    private Task<Void> linkWithAsync(final ParseAuthenticationProvider authenticator) {
        return authenticateAsync(authenticator).onSuccessTask(new Continuation<JSONObject, Task<Void>>() { // from class: com.parse.ParseUser.25
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<JSONObject> task) throws Exception {
                return ParseUser.this.linkWithAsync(authenticator.getAuthType(), task.getResult());
            }
        });
    }

    void logOutWith(String authType) {
        synchronized (this.mutex) {
            if (authenticationProviders.containsKey(authType) && this.linkedServiceNames.contains(authType)) {
                logOutWith(authenticationProviders.get(authType));
            }
        }
    }

    private void logOutWith(ParseAuthenticationProvider provider) {
        provider.deauthenticate();
    }

    public boolean isNew() {
        boolean z;
        synchronized (this.mutex) {
            z = this.isNew;
        }
        return z;
    }

    static void disableAutomaticUser() {
        autoUserEnabled = false;
    }

    public static void enableAutomaticUser() {
        autoUserEnabled = true;
    }

    static boolean isAutomaticUserEnabled() {
        return autoUserEnabled;
    }

    public static ParseQuery<ParseUser> getQuery() {
        return ParseQuery.getQuery(ParseUser.class);
    }

    static void clearCurrentUserFromMemory() {
        synchronized (currentUserMutex) {
            currentUser = null;
            currentUserMatchesDisk = false;
        }
    }

    @Override // com.parse.ParseObject
    boolean needsDefaultACL() {
        return false;
    }
}
