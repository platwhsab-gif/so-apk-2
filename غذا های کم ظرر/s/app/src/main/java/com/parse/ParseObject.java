package com.parse;

import android.content.Context;
import com.parse.ParseQuery;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SimpleTimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public class ParseObject {
    static final String API_VERSION = "2";
    private static final String AUTO_CLASS_NAME = "_Automatic";
    private static final String TAG = "com.parse.ParseObject";
    static final String VERSION_NAME = "1.4.3";
    private static final DateFormat impreciseDateFormat;
    private static final ThreadLocal<Boolean> isCreatingPointer;
    private String className;
    private Date createdAt;
    private final Map<String, Boolean> dataAvailability;
    boolean dirty;
    private final Map<String, Object> estimatedData;
    boolean hasBeenFetched;
    private final Map<Object, ParseJSONCacheItem> hashedObjects;
    private String localId;
    final Object mutex;
    private String objectId;
    final LinkedList<Map<String, ParseFieldOperation>> operationSetQueue;
    private final ParseMulticastDelegate<ParseObject> saveEvent;
    private final Map<String, Object> serverData;
    final TaskQueue taskQueue;
    private Date updatedAt;
    static String server = "https://api.parse.com";
    private static final Map<Class<? extends ParseObject>, String> classNames = new ConcurrentHashMap();
    private static final Map<String, Class<? extends ParseObject>> objectTypes = new ConcurrentHashMap();

    static {
        DateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        format.setTimeZone(new SimpleTimeZone(0, "GMT"));
        impreciseDateFormat = format;
        isCreatingPointer = new ThreadLocal<Boolean>() { // from class: com.parse.ParseObject.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Boolean initialValue() {
                return false;
            }
        };
    }

    protected ParseObject() {
        this(AUTO_CLASS_NAME);
    }

    public ParseObject(String theClassName) {
        this.saveEvent = new ParseMulticastDelegate<>();
        this.mutex = new Object();
        this.taskQueue = new TaskQueue();
        boolean isPointer = isCreatingPointer.get().booleanValue();
        isCreatingPointer.set(false);
        if (theClassName == null) {
            throw new IllegalArgumentException("You must specify a Parse class name when creating a new ParseObject.");
        }
        theClassName = AUTO_CLASS_NAME.equals(theClassName) ? getClassName(getClass()) : theClassName;
        if (getClass().equals(ParseObject.class) && objectTypes.containsKey(theClassName) && !objectTypes.get(theClassName).isInstance(this)) {
            throw new IllegalArgumentException("You must create this type of ParseObject using ParseObject.create() or the proper subclass.");
        }
        if (!getClass().equals(ParseObject.class) && !getClass().equals(objectTypes.get(theClassName))) {
            throw new IllegalArgumentException("You must register this ParseObject subclass before instantiating it.");
        }
        this.localId = null;
        this.serverData = new HashMap();
        this.operationSetQueue = new LinkedList<>();
        this.operationSetQueue.add(new HashMap());
        this.estimatedData = new HashMap();
        this.hashedObjects = new IdentityHashMap();
        this.dataAvailability = new HashMap();
        this.className = theClassName;
        if (!isPointer) {
            setDefaultValues();
            this.hasBeenFetched = true;
            this.dirty = true;
        } else {
            this.dirty = false;
            this.hasBeenFetched = false;
        }
    }

    public static ParseObject create(String className) throws Exception {
        if (objectTypes.containsKey(className)) {
            try {
                return objectTypes.get(className).newInstance();
            } catch (Exception e) {
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new RuntimeException("Failed to create instance of subclass.", e);
            }
        }
        return new ParseObject(className);
    }

    public static <T extends ParseObject> T create(Class<T> cls) {
        return (T) create(getClassName(cls));
    }

    public static ParseObject createWithoutData(String className, String objectId) {
        try {
            try {
                isCreatingPointer.set(true);
                ParseObject result = create(className);
                result.setObjectId(objectId);
                result.dirty = false;
                if (result.isDirty()) {
                    throw new IllegalStateException("A ParseObject subclass default constructor must not make changes to the object that cause it to be dirty.");
                }
                return result;
            } catch (Exception e) {
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new RuntimeException("Failed to create instance of subclass.", e);
            }
        } finally {
            isCreatingPointer.set(false);
        }
    }

    public static <T extends ParseObject> T createWithoutData(Class<T> cls, String str) {
        return (T) createWithoutData(getClassName(cls), str);
    }

    private static boolean isAccessible(Member m) {
        return Modifier.isPublic(m.getModifiers()) || !(!m.getDeclaringClass().getPackage().getName().equals("com.parse") || Modifier.isPrivate(m.getModifiers()) || Modifier.isProtected(m.getModifiers()));
    }

    public static void registerSubclass(Class<? extends ParseObject> subclass) {
        String className = getClassName(subclass);
        if (className == null) {
            throw new IllegalArgumentException("No ParseClassName annoation provided on " + subclass);
        }
        if (subclass.getDeclaredConstructors().length > 0) {
            try {
                if (!isAccessible(subclass.getDeclaredConstructor(new Class[0]))) {
                    throw new IllegalArgumentException("Default constructor for " + subclass + " is not accessible.");
                }
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("No default constructor provided for " + subclass);
            }
        }
        Class<? extends ParseObject> oldValue = objectTypes.get(className);
        if (oldValue == null || !subclass.isAssignableFrom(oldValue)) {
            objectTypes.put(className, subclass);
            if (oldValue != null && !subclass.equals(oldValue)) {
                if (className.equals(getClassName(ParseUser.class))) {
                    ParseUser.clearCurrentUserFromMemory();
                } else if (className.equals(getClassName(ParseInstallation.class))) {
                    ParseInstallation.clearCurrentInstallationFromMemory();
                }
            }
        }
    }

    static void unregisterSubclass(String className) {
        objectTypes.remove(className);
    }

    static String getApplicationId() {
        Parse.checkInit();
        return Parse.applicationId;
    }

    static <T> Task<T> enqueueForAll(List<? extends ParseObject> objects, Continuation<Void, Task<T>> taskStart) {
        final Task<Void>.TaskCompletionSource readyToStart = Task.create();
        List<Lock> locks = new ArrayList<>(objects.size());
        for (ParseObject obj : objects) {
            locks.add(obj.taskQueue.getLock());
        }
        LockSet lock = new LockSet(locks);
        lock.lock();
        try {
            try {
                final Task<T> fullTask = taskStart.then(readyToStart.getTask());
                final List<Task<Void>> childTasks = new ArrayList<>();
                for (ParseObject obj2 : objects) {
                    obj2.taskQueue.enqueue(new Continuation<Void, Task<T>>() { // from class: com.parse.ParseObject.2
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<T> then(Task<Void> task) throws Exception {
                            childTasks.add(task);
                            return fullTask;
                        }
                    });
                }
                Task.whenAll(childTasks).continueWith(new Continuation<Void, Void>() { // from class: com.parse.ParseObject.3
                    @Override // com.parse.Continuation
                    public Void then(Task<Void> task) throws Exception {
                        readyToStart.setResult(null);
                        return null;
                    }
                });
                return fullTask;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        } finally {
            lock.unlock();
        }
    }

    private static synchronized Date impreciseParseDate(String encoded) {
        Date date;
        try {
            date = impreciseDateFormat.parse(encoded);
        } catch (java.text.ParseException e) {
            Parse.logE(TAG, "could not parse date: " + encoded, e);
            date = null;
        }
        return date;
    }

    static synchronized JSONObject getDiskObject(Context context, String filename) {
        File file;
        Parse.setContextIfNeeded(context);
        file = new File(Parse.getParseDir(), filename);
        return getDiskObject(file);
    }

    static synchronized JSONObject getDiskObject(File file) {
        JSONObject jSONObject = null;
        synchronized (ParseObject.class) {
            if (file.exists()) {
                try {
                    RandomAccessFile f = new RandomAccessFile(file, "r");
                    byte[] bytes = new byte[(int) f.length()];
                    f.readFully(bytes);
                    f.close();
                    String fileContent = new String(bytes, "UTF-8");
                    JSONTokener tokener = new JSONTokener(fileContent);
                    try {
                        jSONObject = new JSONObject(tokener);
                    } catch (JSONException e) {
                    }
                } catch (IOException e2) {
                }
            }
        }
        return jSONObject;
    }

    static synchronized void saveDiskObject(Context context, String filename, JSONObject object) {
        Parse.setContextIfNeeded(context);
        File file = new File(Parse.getParseDir(), filename);
        saveDiskObject(file, object);
    }

    static synchronized void saveDiskObject(File file, JSONObject object) {
        try {
            FileOutputStream out = new FileOutputStream(file);
            out.write(object.toString().getBytes("UTF-8"));
            out.flush();
            out.close();
        } catch (UnsupportedEncodingException e) {
        } catch (IOException e2) {
        }
    }

    static synchronized void deleteDiskObject(Context context, String filename) {
        Parse.setContextIfNeeded(context);
        File file = new File(Parse.getParseDir(), filename);
        if (file != null) {
            file.delete();
        }
    }

    void saveToDisk(Context context, String filename) {
        synchronized (this.mutex) {
            JSONObject object = toJSONObjectForDataFile(false, PointerEncodingStrategy.get());
            saveDiskObject(context, filename, object);
        }
    }

    void addToHashedObjects(Object object) {
        synchronized (this.mutex) {
            try {
                this.hashedObjects.put(object, new ParseJSONCacheItem(object));
            } catch (JSONException e) {
                throw new IllegalArgumentException("Couldn't serialize container value to JSON.");
            }
        }
    }

    static ParseObject getFromDisk(Context context, String filename) {
        JSONObject object = getDiskObject(context, filename);
        if (object == null) {
            return null;
        }
        try {
            ParseObject parseObject = createWithoutData(object.getString("classname"), (String) null);
            ParseDecoder decoder = new ParseDecoder();
            parseObject.mergeFromServer(object, decoder, true);
            return parseObject;
        } catch (JSONException e) {
            return null;
        }
    }

    static ParseObject fromJSONObjectForDataFile(JSONObject json, ParseDecoder decoder, boolean completeData) throws JSONException {
        String className = json.getString("classname");
        ParseObject parseObject = createWithoutData(className, (String) null);
        parseObject.mergeFromServer(json, decoder, completeData);
        return parseObject;
    }

    static <T extends ParseObject> T fromJSON(JSONObject jSONObject, String str, boolean z) {
        return (T) fromJSON(jSONObject, str, z, new ParseDecoder());
    }

    static <T extends ParseObject> T fromJSON(JSONObject jSONObject, String str, boolean z, ParseDecoder parseDecoder) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString = null;
        String strOptString2 = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("objectId", null);
            strOptString2 = jSONObjectOptJSONObject.optString("classname", str);
        }
        T t = (T) createWithoutData(strOptString2, strOptString);
        t.mergeAfterFetch(jSONObject, parseDecoder, z);
        return t;
    }

    public String getClassName() {
        String str;
        synchronized (this.mutex) {
            str = this.className;
        }
        return str;
    }

    public Set<String> keySet() {
        Set<String> setUnmodifiableSet;
        synchronized (this.mutex) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.estimatedData.keySet());
        }
        return setUnmodifiableSet;
    }

    public Date getUpdatedAt() {
        Date date;
        synchronized (this.mutex) {
            date = this.updatedAt;
        }
        return date;
    }

    public Date getCreatedAt() {
        Date date;
        synchronized (this.mutex) {
            date = this.createdAt;
        }
        return date;
    }

    void copyChangesFrom(ParseObject other) {
        synchronized (this.mutex) {
            Map<String, ParseFieldOperation> operations = other.operationSetQueue.getFirst();
            for (String key : operations.keySet()) {
                performOperation(key, operations.get(key));
            }
        }
    }

    void mergeFromObject(ParseObject other) {
        synchronized (this.mutex) {
            this.objectId = other.objectId;
            this.createdAt = other.createdAt;
            this.updatedAt = other.updatedAt;
            this.serverData.clear();
            this.serverData.putAll(other.serverData);
            if (this.operationSetQueue.size() != 1) {
                throw new IllegalStateException("Attempt to mergeFromObject during a save.");
            }
            this.operationSetQueue.clear();
            this.operationSetQueue.add(new HashMap());
            this.dirty = false;
            rebuildEstimatedData();
        }
    }

    void revert() {
        synchronized (this.mutex) {
            currentOperations().clear();
            rebuildEstimatedData();
        }
    }

    void mergeAfterFetch(JSONObject result, ParseDecoder decoder, boolean completeData) {
        synchronized (this.mutex) {
            mergeFromServer(result, decoder, completeData);
            rebuildEstimatedData();
            checkpointAllMutableContainers();
        }
    }

    private void mergeAfterSave(JSONObject result, ParseDecoder decoder, boolean justCreated, Map<String, ParseFieldOperation> operationsBeforeSave) {
        ParseFieldOperation operation2;
        synchronized (this.mutex) {
            ListIterator<Map<String, ParseFieldOperation>> opIterator = this.operationSetQueue.listIterator(this.operationSetQueue.indexOf(operationsBeforeSave));
            opIterator.next();
            opIterator.remove();
            Map<String, ParseFieldOperation> nextOperation = opIterator.next();
            if (result == null) {
                for (String key : operationsBeforeSave.keySet()) {
                    ParseFieldOperation operation1 = operationsBeforeSave.get(key);
                    ParseFieldOperation operation22 = nextOperation.get(key);
                    if (operation22 != null) {
                        operation2 = operation22.mergeWithPrevious(operation1);
                    } else {
                        operation2 = operation1;
                    }
                    this.operationSetQueue.getFirst().put(key, operation2);
                }
            } else {
                applyOperations(operationsBeforeSave, this.serverData);
                mergeFromServer(result, decoder, false);
                rebuildEstimatedData();
                checkpointAllMutableContainers();
            }
        }
    }

    private Map<String, ParseObject> collectFetchedObjects() {
        final Map<String, ParseObject> fetchedObjects = new HashMap<>();
        ParseTraverser traverser = new ParseTraverser() { // from class: com.parse.ParseObject.4
            @Override // com.parse.ParseTraverser
            protected boolean visit(Object object) {
                if (object instanceof ParseObject) {
                    ParseObject parseObj = (ParseObject) object;
                    if (parseObj.objectId != null && parseObj.isDataAvailable()) {
                        fetchedObjects.put(parseObj.objectId, parseObj);
                        return true;
                    }
                    return true;
                }
                return true;
            }
        };
        traverser.traverse(this.estimatedData);
        return fetchedObjects;
    }

    void mergeFromServer(JSONObject object, ParseDecoder decoder, boolean completeData) {
        String updatedAtString;
        String createdAtString;
        synchronized (this.mutex) {
            this.dirty = false;
            this.hasBeenFetched = this.hasBeenFetched || completeData;
            try {
                if (object.has("id") && this.objectId == null) {
                    setObjectIdInternal(object.getString("id"));
                }
                if (object.has("created_at") && (createdAtString = object.getString("created_at")) != null) {
                    this.createdAt = impreciseParseDate(createdAtString);
                }
                if (object.has("updated_at") && (updatedAtString = object.getString("updated_at")) != null) {
                    this.updatedAt = impreciseParseDate(updatedAtString);
                }
                if (object.has("pointers")) {
                    JSONObject newPointers = object.getJSONObject("pointers");
                    Iterator<String> keys = newPointers.keys();
                    while (keys.hasNext()) {
                        String key = keys.next();
                        JSONArray pointerArray = newPointers.getJSONArray(key);
                        this.serverData.put(key, createWithoutData(pointerArray.optString(0), pointerArray.optString(1)));
                    }
                }
                if (object.has("data")) {
                    JSONObject newData = object.getJSONObject("data");
                    Iterator<String> keys2 = newData.keys();
                    while (keys2.hasNext()) {
                        String key2 = keys2.next();
                        this.dataAvailability.put(key2, true);
                        if (key2.equals("objectId")) {
                            setObjectIdInternal(newData.getString(key2));
                        } else if (key2.equals("createdAt")) {
                            this.createdAt = Parse.stringToDate(newData.getString(key2));
                        } else if (key2.equals("updatedAt")) {
                            this.updatedAt = Parse.stringToDate(newData.getString(key2));
                        } else if (key2.equals("ACL")) {
                            ParseACL acl = ParseACL.createACLFromJSONObject(newData.getJSONObject(key2));
                            this.serverData.put("ACL", acl);
                            addToHashedObjects(acl);
                        } else if (!key2.equals("__type") && !key2.equals("className")) {
                            Object value = newData.get(key2);
                            Object decodedObject = decoder.decode(value);
                            if (Parse.isContainerObject(decodedObject)) {
                                addToHashedObjects(decodedObject);
                            }
                            this.serverData.put(key2, decodedObject);
                        }
                    }
                }
                if (this.updatedAt == null && this.createdAt != null) {
                    this.updatedAt = this.createdAt;
                }
                this.dirty = false;
                rebuildEstimatedData();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    JSONObject toRest(ParseObjectEncodingStrategy objectEncoder) {
        JSONObject jSONObject;
        synchronized (this.mutex) {
            checkForChangesToMutableContainers();
            jSONObject = new JSONObject();
            try {
                jSONObject.put("className", this.className);
                for (String key : this.serverData.keySet()) {
                    Object value = this.serverData.get(key);
                    jSONObject.put(key, Parse.encode(value, objectEncoder));
                }
                if (this.createdAt != null) {
                    jSONObject.put("createdAt", Parse.dateToString(this.createdAt));
                }
                if (this.updatedAt != null) {
                    jSONObject.put("updatedAt", Parse.dateToString(this.updatedAt));
                }
                if (this.objectId != null) {
                    jSONObject.put("objectId", this.objectId);
                }
                JSONArray operations = new JSONArray();
                Iterator i$ = this.operationSetQueue.iterator();
                while (i$.hasNext()) {
                    Map<String, ParseFieldOperation> operationSet = i$.next();
                    JSONObject operationSetJSON = new JSONObject();
                    for (String key2 : operationSet.keySet()) {
                        ParseFieldOperation op = operationSet.get(key2);
                        operationSetJSON.put(key2, op.encode(objectEncoder));
                    }
                    operations.put(operationSetJSON);
                }
                jSONObject.put("__operations", operations);
                jSONObject.put("__complete", this.hasBeenFetched);
            } catch (JSONException e) {
                throw new RuntimeException("could not serialize object to JSON");
            }
        }
        return jSONObject;
    }

    static ParseObject fromREST(JSONObject json, ParseDecoder decoder) throws Exception {
        ParseObject parseObject;
        String className = json.getString("className");
        String objectId = json.optString("objectId", null);
        if (objectId == null) {
            parseObject = create(className);
        } else {
            parseObject = createWithoutData(className, objectId);
        }
        parseObject.mergeREST(json, decoder);
        return parseObject;
    }

    void mergeREST(JSONObject object, ParseDecoder decoder) {
        ParseFieldOperation operation2;
        ParseFieldOperation op;
        synchronized (this.mutex) {
            try {
                Iterator<String> keys = object.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    this.dataAvailability.put(key, true);
                    if (!key.equals("__type") && !key.equals("className")) {
                        if (key.equals("objectId")) {
                            setObjectIdInternal(object.getString(key));
                        } else if (key.equals("createdAt")) {
                            this.createdAt = Parse.stringToDate(object.getString(key));
                        } else if (key.equals("updatedAt")) {
                            this.updatedAt = Parse.stringToDate(object.getString(key));
                        } else if (key.equals("ACL")) {
                            ParseACL acl = ParseACL.createACLFromJSONObject(object.getJSONObject(key));
                            this.serverData.put("ACL", acl);
                            addToHashedObjects(acl);
                        } else if (key.equals("__complete")) {
                            this.hasBeenFetched = this.hasBeenFetched || object.getBoolean(key);
                        } else if (key.equals("__operations")) {
                            Map<String, ParseFieldOperation> newerOperations = currentOperations();
                            JSONArray operations = object.getJSONArray("__operations");
                            if (operations != null) {
                                this.operationSetQueue.clear();
                                for (int i = 0; i < operations.length(); i++) {
                                    JSONObject operationSetJSON = operations.getJSONObject(i);
                                    HashMap<String, ParseFieldOperation> operationSet = new HashMap<>();
                                    Iterator<String> opKeys = operationSetJSON.keys();
                                    while (opKeys.hasNext()) {
                                        String opKey = opKeys.next();
                                        Object value = decoder.decode(operationSetJSON.get(opKey));
                                        if (value instanceof ParseFieldOperation) {
                                            op = (ParseFieldOperation) value;
                                        } else {
                                            op = new ParseSetOperation(value);
                                        }
                                        operationSet.put(opKey, op);
                                    }
                                    this.operationSetQueue.add(operationSet);
                                }
                            }
                            Map<String, ParseFieldOperation> olderOperations = currentOperations();
                            for (String opKey2 : newerOperations.keySet()) {
                                ParseFieldOperation operation1 = olderOperations.get(opKey2);
                                ParseFieldOperation operation22 = newerOperations.get(opKey2);
                                if (operation22 != null) {
                                    operation2 = operation22.mergeWithPrevious(operation1);
                                } else {
                                    operation2 = operation1;
                                }
                                olderOperations.put(opKey2, operation2);
                            }
                        } else {
                            Object decodedObject = decoder.decode(object.get(key));
                            if (Parse.isContainerObject(decodedObject)) {
                                addToHashedObjects(decodedObject);
                            }
                            this.serverData.put(key, decodedObject);
                        }
                    }
                }
                if (this.updatedAt == null && this.createdAt != null) {
                    this.updatedAt = this.createdAt;
                }
                rebuildEstimatedData();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private boolean hasDirtyChildren() {
        boolean z;
        synchronized (this.mutex) {
            List<ParseObject> unsavedChildren = new ArrayList<>();
            findUnsavedChildren(this.estimatedData, unsavedChildren);
            z = unsavedChildren.size() > 0;
        }
        return z;
    }

    public boolean isDirty() {
        return isDirty(true);
    }

    private boolean isDirty(boolean considerChildren) {
        boolean z;
        synchronized (this.mutex) {
            checkForChangesToMutableContainers();
            z = this.dirty || currentOperations().size() > 0 || (considerChildren && hasDirtyChildren());
        }
        return z;
    }

    public boolean isDirty(String key) {
        boolean zContainsKey;
        synchronized (this.mutex) {
            zContainsKey = currentOperations().containsKey(key);
        }
        return zContainsKey;
    }

    private void checkpointAllMutableContainers() {
        synchronized (this.mutex) {
            for (Object o : this.estimatedData.values()) {
                checkpointMutableContainer(o);
            }
        }
    }

    private void checkpointMutableContainer(Object object) {
        synchronized (this.mutex) {
            if (Parse.isContainerObject(object)) {
                try {
                    ParseJSONCacheItem newCacheItem = new ParseJSONCacheItem(object);
                    this.hashedObjects.put(object, newCacheItem);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private void checkForChangesToMutableContainer(String key, Object object) {
        synchronized (this.mutex) {
            if (Parse.isContainerObject(object)) {
                ParseJSONCacheItem oldCacheItem = this.hashedObjects.get(object);
                if (oldCacheItem == null) {
                    throw new IllegalArgumentException("ParseObject contains container item that isn't cached.");
                }
                try {
                    ParseJSONCacheItem newCacheItem = new ParseJSONCacheItem(object);
                    if (!oldCacheItem.equals(newCacheItem)) {
                        performOperation(key, new ParseSetOperation(object));
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            } else {
                this.hashedObjects.remove(object);
            }
        }
    }

    void checkForChangesToMutableContainers() {
        synchronized (this.mutex) {
            for (String key : this.estimatedData.keySet()) {
                checkForChangesToMutableContainer(key, this.estimatedData.get(key));
            }
            this.hashedObjects.keySet().retainAll(this.estimatedData.values());
        }
    }

    public String getObjectId() {
        String str;
        synchronized (this.mutex) {
            str = this.objectId;
        }
        return str;
    }

    synchronized String getOrCreateLocalId() {
        String str;
        synchronized (this.mutex) {
            if (this.localId == null) {
                if (this.objectId != null) {
                    throw new IllegalStateException("Attempted to get a localId for an object with an objectId.");
                }
                this.localId = LocalIdManager.getDefaultInstance().createLocalId();
            }
            str = this.localId;
        }
        return str;
    }

    public void setObjectId(String newObjectId) {
        synchronized (this.mutex) {
            this.dirty = true;
            setObjectIdInternal(newObjectId);
        }
    }

    private void setObjectIdInternal(String newObjectId) {
        synchronized (this.mutex) {
            this.objectId = newObjectId;
            if (this.localId != null) {
                LocalIdManager.getDefaultInstance().setObjectId(this.localId, this.objectId);
                this.localId = null;
            }
        }
    }

    private static void findUnsavedChildren(Object data, List<ParseObject> unsaved) {
        if (data instanceof List) {
            List<Object> list = (List) data;
            for (Object elem : list) {
                findUnsavedChildren(elem, unsaved);
            }
            return;
        }
        if (data instanceof Map) {
            Map<String, Object> map = (Map) data;
            for (Object elem2 : map.values()) {
                findUnsavedChildren(elem2, unsaved);
            }
            return;
        }
        if (data instanceof ParseObject) {
            ParseObject object = (ParseObject) data;
            if (object.isDirty()) {
                unsaved.add(object);
            }
        }
    }

    ParseCommand constructSaveCommand(Map<String, ParseFieldOperation> operations, ParseObjectEncodingStrategy objectEncoder, String sessionToken) throws ParseException {
        ParseCommand command;
        synchronized (this.mutex) {
            JSONObject objectJSON = toJSONObjectForSaving(operations, objectEncoder);
            String op = this.objectId == null ? "create" : "update";
            command = new ParseCommand(op, sessionToken);
            command.enableRetrying();
            command.put("classname", this.className);
            try {
                command.put("data", objectJSON.getJSONObject("data"));
            } catch (JSONException e) {
                throw new RuntimeException("could not decode data");
            }
        }
        return command;
    }

    JSONObject toJSONObjectForDataFile(boolean includeOperations, ParseObjectEncodingStrategy objectEncoder) {
        JSONObject jSONObject;
        synchronized (this.mutex) {
            checkForChangesToMutableContainers();
            jSONObject = new JSONObject();
            JSONObject dataJSON = new JSONObject();
            try {
                for (String key : this.serverData.keySet()) {
                    Object object = this.serverData.get(key);
                    if (Parse.isContainerObject(object) && this.hashedObjects.containsKey(object)) {
                        dataJSON.put(key, this.hashedObjects.get(object).getJSONObject());
                    } else {
                        dataJSON.put(key, Parse.encode(object, objectEncoder));
                    }
                }
                if (this.createdAt != null) {
                    dataJSON.put("createdAt", Parse.dateToString(this.createdAt));
                }
                if (this.updatedAt != null) {
                    dataJSON.put("updatedAt", Parse.dateToString(this.updatedAt));
                }
                if (this.objectId != null) {
                    dataJSON.put("objectId", this.objectId);
                }
                jSONObject.put("data", dataJSON);
                jSONObject.put("classname", this.className);
                if (includeOperations) {
                    JSONArray operations = new JSONArray();
                    Iterator i$ = this.operationSetQueue.iterator();
                    while (i$.hasNext()) {
                        Map<String, ParseFieldOperation> operationSet = i$.next();
                        JSONObject operationSetJSON = new JSONObject();
                        for (String key2 : operationSet.keySet()) {
                            ParseFieldOperation op = operationSet.get(key2);
                            operationSetJSON.put(key2, op.encode(objectEncoder));
                        }
                        operations.put(operationSetJSON);
                    }
                    jSONObject.put("operations", operations);
                }
            } catch (JSONException e) {
                throw new RuntimeException("could not serialize object to JSON");
            }
        }
        return jSONObject;
    }

    JSONObject toJSONObjectForSaving(Map<String, ParseFieldOperation> operations, ParseObjectEncodingStrategy objectEncoder) {
        JSONObject objectJSON;
        synchronized (this.mutex) {
            objectJSON = new JSONObject();
            JSONObject dataJSON = new JSONObject();
            try {
                for (String key : operations.keySet()) {
                    ParseFieldOperation operation = operations.get(key);
                    Object encoded = Parse.encode(operation, objectEncoder);
                    dataJSON.put(key, encoded);
                    if (operation instanceof ParseSetOperation) {
                        Object object = ((ParseSetOperation) operation).getValue();
                        if (Parse.isContainerObject(object) && this.hashedObjects.containsKey(object)) {
                            this.hashedObjects.put(object, new ParseJSONCacheItem(object));
                        }
                    }
                }
                if (this.objectId != null) {
                    dataJSON.put("objectId", this.objectId);
                }
                objectJSON.put("data", dataJSON);
                objectJSON.put("classname", this.className);
            } catch (JSONException e) {
                throw new RuntimeException("could not serialize object to JSON");
            }
        }
        return objectJSON;
    }

    void handleSaveResult(String op, JSONObject result, Map<String, ParseFieldOperation> operationsBeforeSave) {
        synchronized (this.mutex) {
            ParseDecoder decoder = new KnownParseObjectDecoder(collectFetchedObjects());
            boolean justCreated = op.equals("create") || op.equals("user_signup");
            mergeAfterSave(result, decoder, justCreated, operationsBeforeSave);
            this.saveEvent.invoke(this, null);
        }
    }

    Map<String, ParseFieldOperation> startSave() {
        Map<String, ParseFieldOperation> currentOperations;
        synchronized (this.mutex) {
            currentOperations = currentOperations();
            this.operationSetQueue.addLast(new HashMap());
        }
        return currentOperations;
    }

    void validateSave() {
    }

    public final void save() throws Exception {
        Parse.waitForTask(saveAsync());
    }

    Task<Void> saveAsync(Task<Void> toAwait) {
        final Capture<Map<String, ParseFieldOperation>> operations = new Capture<>();
        if (!isDirty()) {
            return Task.forResult(null);
        }
        final String sessionToken = ParseUser.getCurrentSessionToken();
        return Task.forResult(null).onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                synchronized (ParseObject.this.mutex) {
                    ParseObject.this.validateSave();
                    operations.set(ParseObject.this.startSave());
                    if (ParseObject.this.isDataAvailable("ACL") && ParseObject.this.getACL(false) != null && ParseObject.this.getACL(false).hasUnresolvedUser()) {
                        task = ParseUser.getCurrentUser().saveAsync().onSuccess(new Continuation<Void, Void>() { // from class: com.parse.ParseObject.7.1
                            @Override // com.parse.Continuation
                            public Void then(Task<Void> task2) throws Exception {
                                if (ParseObject.this.getACL(false).hasUnresolvedUser()) {
                                    throw new IllegalStateException("ACL has an unresolved ParseUser. Save or sign up before attempting to serialize the ACL.");
                                }
                                return null;
                            }
                        });
                    }
                }
                return task;
            }
        }).onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                Task<Void> taskDeepSaveAsync;
                synchronized (ParseObject.this.mutex) {
                    taskDeepSaveAsync = ParseObject.deepSaveAsync(ParseObject.this.estimatedData, sessionToken);
                }
                return taskDeepSaveAsync;
            }
        }).onSuccessTask(TaskQueue.waitFor(toAwait)).onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                final ParseCommand command = ParseObject.this.constructSaveCommand((Map) operations.get(), PointerEncodingStrategy.get(), sessionToken);
                return command.executeAsync().continueWithTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseObject.5.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Void> then(Task<Object> task2) throws Exception {
                        ParseObject.this.handleSaveResult(command.getOp(), (JSONObject) task2.getResult(), (Map) operations.get());
                        return task2.makeVoid();
                    }
                });
            }
        });
    }

    final Task<Void> saveAsync() {
        return this.taskQueue.enqueue(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return ParseObject.this.saveAsync(task);
            }
        });
    }

    public final void saveInBackground(SaveCallback callback) {
        Parse.callbackOnMainThreadAsync(saveAsync(), callback);
    }

    public final void saveInBackground() {
        saveInBackground(null);
    }

    public final void saveEventually() {
        saveEventually(null);
    }

    public void saveEventually(SaveCallback callback) {
        if (!isDirty()) {
            Parse.getCommandCache().fakeObjectUpdate();
            Parse.callbackOnMainThreadAsync(Task.forResult(null).makeVoid(), callback);
            return;
        }
        synchronized (this.mutex) {
            List<ParseObject> unsavedChildren = new ArrayList<>();
            findUnsavedChildren(this.estimatedData, unsavedChildren);
            String localId = null;
            if (getObjectId() == null) {
                localId = getOrCreateLocalId();
            }
            final Map<String, ParseFieldOperation> operations = startSave();
            final ParseCommandCache cache = Parse.getCommandCache();
            String sessionToken = ParseUser.getCurrentSessionToken();
            try {
                final ParseCommand command = constructSaveCommand(operations, PointerOrLocalIdEncodingStrategy.get(), sessionToken);
                command.setLocalId(localId);
                command.retainLocalIds();
                for (ParseObject object : unsavedChildren) {
                    object.saveEventually();
                }
                final Capture<Boolean> succeeded = new Capture<>(false);
                Parse.callbackOnMainThreadAsync(cache.runEventuallyAsync(command, this).continueWith(new Continuation<Object, Void>() { // from class: com.parse.ParseObject.10
                    @Override // com.parse.Continuation
                    public Void then(Task<Object> task) throws Exception {
                        if (task.getResult() != null) {
                            ParseObject.this.handleSaveResult(command.getOp(), (JSONObject) task.getResult(), operations);
                            succeeded.set(true);
                            return null;
                        }
                        return null;
                    }
                }), callback).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.9
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Void> then(Task<Void> task) throws Exception {
                        if (((Boolean) succeeded.get()).booleanValue()) {
                            cache.getTestHelper().notify(5);
                        }
                        return task;
                    }
                });
                command.releaseLocalIds();
            } catch (ParseException exception) {
                throw new IllegalStateException("Unable to saveEventually.", exception);
            }
        }
    }

    public final void deleteEventually() {
        deleteEventually(null);
    }

    public final void deleteEventually(DeleteCallback callback) {
        synchronized (this.mutex) {
            final ParseCommandCache cache = Parse.getCommandCache();
            try {
                Parse.callbackOnMainThreadAsync(cache.runEventuallyAsync(constructDeleteCommand(false, ParseUser.getCurrentSessionToken()), this).makeVoid(), callback).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.11
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Void> then(Task<Void> task) throws Exception {
                        cache.getTestHelper().notify(6);
                        return task;
                    }
                });
                this.dirty = true;
            } catch (ParseException e) {
                throw new IllegalStateException("Cannot deleteEventually this object.", e);
            }
        }
    }

    void handleFetchResult(JSONObject result) {
        synchronized (this.mutex) {
            this.serverData.clear();
            this.dataAvailability.clear();
            ParseDecoder decoder = new KnownParseObjectDecoder(collectFetchedObjects());
            mergeAfterFetch(result, decoder, true);
        }
    }

    public final void refresh() throws ParseException {
        fetch();
    }

    public final void refreshInBackground(RefreshCallback callback) {
        Parse.callbackOnMainThreadAsync(fetchAsync(), callback);
    }

    public <T extends ParseObject> T fetch() throws ParseException {
        return (T) Parse.waitForTask(fetchAsync());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T extends ParseObject> Task<T> fetchAsync(Task<Void> toAwait) {
        final String sessionToken = ParseUser.getCurrentSessionToken();
        return Task.call(new Callable<ParseCommand>() { // from class: com.parse.ParseObject.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ParseCommand call() throws Exception {
                ParseCommand command;
                synchronized (ParseObject.this.mutex) {
                    command = new ParseCommand("get", sessionToken);
                    command.enableRetrying();
                    command.put("classname", ParseObject.this.className);
                    JSONObject data = new JSONObject();
                    try {
                        data.put("objectId", ParseObject.this.objectId);
                        command.put("data", data);
                    } catch (JSONException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                }
                return command;
            }
        }).onSuccessTask(TaskQueue.waitFor(toAwait)).onSuccessTask(new Continuation<ParseCommand, Task<JSONObject>>() { // from class: com.parse.ParseObject.13
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<JSONObject> then(Task<ParseCommand> task) throws Exception {
                return task.getResult().executeAsync().cast();
            }
        }).onSuccess(new Continuation<JSONObject, T>() { // from class: com.parse.ParseObject.12
            /* JADX WARN: Incorrect return type in method signature: (Lcom/parse/Task<Lorg/json/JSONObject;>;)TT; */
            @Override // com.parse.Continuation
            public ParseObject then(Task<JSONObject> task) throws Exception {
                ParseObject.this.handleFetchResult(task.getResult());
                return ParseObject.this;
            }
        });
    }

    final <T extends ParseObject> Task<T> fetchAsync() {
        return this.taskQueue.enqueue(new Continuation<Void, Task<T>>() { // from class: com.parse.ParseObject.15
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<T> then(Task<Void> task) throws Exception {
                return ParseObject.this.fetchAsync(task);
            }
        });
    }

    public final <T extends ParseObject> void fetchInBackground(GetCallback<T> callback) {
        Parse.callbackOnMainThreadAsync(fetchAsync(), callback);
    }

    final <T extends ParseObject> Task<T> fetchIfNeededAsync() {
        Task<T> taskForResult;
        synchronized (this.mutex) {
            taskForResult = isDataAvailable() ? Task.forResult(this) : fetchAsync();
        }
        return taskForResult;
    }

    public <T extends ParseObject> T fetchIfNeeded() throws ParseException {
        return (T) Parse.waitForTask(fetchIfNeededAsync());
    }

    public final <T extends ParseObject> void fetchIfNeededInBackground(GetCallback<T> callback) {
        Parse.callbackOnMainThreadAsync(fetchIfNeededAsync(), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ParseCommand constructDeleteCommand(boolean requireObjectId, String sessionToken) throws ParseException {
        ParseCommand command;
        synchronized (this.mutex) {
            command = new ParseCommand("delete", sessionToken);
            command.enableRetrying();
            command.put("classname", this.className);
            JSONObject data = new JSONObject();
            try {
                data.put("objectId", this.objectId);
                command.put("data", data);
            } catch (JSONException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
        return command;
    }

    void validateDelete() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> deleteAsync(Task<Void> toAwait) {
        final String sessionToken = ParseUser.getCurrentSessionToken();
        return Task.call(new Callable<ParseCommand>() { // from class: com.parse.ParseObject.18
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ParseCommand call() throws Exception {
                ParseCommand parseCommandConstructDeleteCommand;
                synchronized (ParseObject.this.mutex) {
                    ParseObject.this.validateDelete();
                    if (ParseObject.this.objectId != null) {
                        parseCommandConstructDeleteCommand = ParseObject.this.constructDeleteCommand(true, sessionToken);
                    } else {
                        parseCommandConstructDeleteCommand = null;
                    }
                }
                return parseCommandConstructDeleteCommand;
            }
        }).onSuccessTask(TaskQueue.waitFor(toAwait)).onSuccessTask(new Continuation<ParseCommand, Task<Object>>() { // from class: com.parse.ParseObject.17
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Object> then(Task<ParseCommand> task) throws Exception {
                return task.getResult().executeAsync();
            }
        }).onSuccess(new Continuation<Object, Void>() { // from class: com.parse.ParseObject.16
            @Override // com.parse.Continuation
            public Void then(Task<Object> task) throws Exception {
                synchronized (ParseObject.this.mutex) {
                    ParseObject.this.dirty = true;
                }
                return null;
            }
        });
    }

    private Task<Void> deleteAsync() {
        return this.taskQueue.enqueue(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.19
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return ParseObject.this.deleteAsync(task);
            }
        });
    }

    public final void delete() throws Exception {
        Parse.waitForTask(deleteAsync());
    }

    public final void deleteInBackground(DeleteCallback callback) {
        Parse.callbackOnMainThreadAsync(deleteAsync(), callback);
    }

    public final void deleteInBackground() {
        deleteInBackground(null);
    }

    private static Task<Void> deleteAllAsync(List<ParseObject> objects, String sessionToken) {
        List<ParseObject> uniqueObjects = new ArrayList<>();
        HashSet<String> idSet = new HashSet<>();
        for (ParseObject obj : objects) {
            if (!idSet.contains(obj.getObjectId())) {
                idSet.add(obj.getObjectId());
                uniqueObjects.add(obj);
            }
        }
        Task<Void> result = Task.forResult(null);
        return result.continueWithTask(new AnonymousClass20(uniqueObjects, sessionToken));
    }

    /* renamed from: com.parse.ParseObject$20, reason: invalid class name */
    static class AnonymousClass20 implements Continuation<Void, Task<Void>> {
        final /* synthetic */ String val$sessionToken;
        final /* synthetic */ List val$uniqueObjects;

        AnonymousClass20(List list, String str) {
            this.val$uniqueObjects = list;
            this.val$sessionToken = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.parse.Continuation
        public Task<Void> then(Task<Void> task) throws Exception {
            return this.val$uniqueObjects.size() == 0 ? Task.forResult(null) : ParseObject.enqueueForAll(this.val$uniqueObjects, new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.20.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.parse.Continuation
                public Task<Void> then(Task<Void> toAwait) throws Exception {
                    return toAwait.continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.20.1.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Void> task2) throws Exception {
                            JSONArray commands = new JSONArray();
                            for (int i = 0; i < AnonymousClass20.this.val$uniqueObjects.size(); i++) {
                                ParseCommand command = ((ParseObject) AnonymousClass20.this.val$uniqueObjects.get(i)).constructDeleteCommand(true, AnonymousClass20.this.val$sessionToken);
                                JSONObject jsonCommand = command.toJSONObject();
                                commands.put(jsonCommand);
                            }
                            ParseCommand multiCommand = new ParseCommand("multi", AnonymousClass20.this.val$sessionToken);
                            multiCommand.put("commands", commands);
                            return multiCommand.executeAsync().makeVoid();
                        }
                    });
                }
            });
        }
    }

    public static void deleteAll(List<ParseObject> objects) throws Exception {
        Parse.waitForTask(deleteAllAsync(objects, ParseUser.getCurrentSessionToken()));
    }

    public static void deleteAllInBackground(List<ParseObject> objects, DeleteCallback callback) {
        Parse.callbackOnMainThreadAsync(deleteAllAsync(objects, ParseUser.getCurrentSessionToken()), callback);
    }

    private static void collectDirtyChildren(Object node, List<ParseObject> dirtyChildren, List<ParseFile> dirtyFiles, IdentityHashMap<ParseObject, ParseObject> seen, IdentityHashMap<ParseObject, ParseObject> seenNew) {
        IdentityHashMap<ParseObject, ParseObject> seenNew2;
        if (node instanceof List) {
            List<?> list = (List) node;
            for (Object item : list) {
                collectDirtyChildren(item, dirtyChildren, dirtyFiles, seen, seenNew);
            }
            return;
        }
        if (node instanceof Map) {
            Map<?, ?> map = (Map) node;
            for (Object value : map.values()) {
                collectDirtyChildren(value, dirtyChildren, dirtyFiles, seen, seenNew);
            }
            return;
        }
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                try {
                    collectDirtyChildren(array.get(i), dirtyChildren, dirtyFiles, seen, seenNew);
                } catch (JSONException e) {
                    throw new RuntimeException("Invalid JSONArray on object.", e);
                }
            }
            return;
        }
        if (node instanceof JSONObject) {
            JSONObject dictionary = (JSONObject) node;
            Iterator<String> keys = dictionary.keys();
            while (keys.hasNext()) {
                try {
                    Object value2 = dictionary.get(keys.next());
                    collectDirtyChildren(value2, dirtyChildren, dirtyFiles, seen, seenNew);
                } catch (JSONException e2) {
                    throw new RuntimeException("Invalid JSONDictionary on object.", e2);
                }
            }
            return;
        }
        if (node instanceof ParseACL) {
            ParseACL acl = (ParseACL) node;
            if (acl.hasUnresolvedUser()) {
                collectDirtyChildren(ParseUser.getCurrentUser(), dirtyChildren, dirtyFiles, seen, seenNew);
                return;
            }
            return;
        }
        if (node instanceof ParseObject) {
            ParseObject object = (ParseObject) node;
            if (object.getObjectId() != null) {
                seenNew2 = new IdentityHashMap<>();
            } else {
                if (seenNew.containsKey(object)) {
                    throw new RuntimeException("Found a circular dependency while saving.");
                }
                IdentityHashMap<ParseObject, ParseObject> seenNew3 = new IdentityHashMap<>(seenNew);
                seenNew3.put(object, object);
                seenNew2 = seenNew3;
            }
            if (!seen.containsKey(object)) {
                IdentityHashMap<ParseObject, ParseObject> seen2 = new IdentityHashMap<>(seen);
                seen2.put(object, object);
                collectDirtyChildren(object.estimatedData, dirtyChildren, dirtyFiles, seen2, seenNew2);
                if (object.isDirty(false)) {
                    dirtyChildren.add(object);
                }
                return;
            }
            return;
        }
        if (node instanceof ParseFile) {
            ParseFile file = (ParseFile) node;
            if (file.getUrl() == null) {
                dirtyFiles.add(file);
            }
        }
    }

    private static void collectDirtyChildren(Object node, List<ParseObject> dirtyChildren, List<ParseFile> dirtyFiles) {
        collectDirtyChildren(node, dirtyChildren, dirtyFiles, new IdentityHashMap(), new IdentityHashMap());
    }

    private static boolean canBeSerializedAsValue(Object value) {
        if (value instanceof ParseObject) {
            ParseObject object = (ParseObject) value;
            return object.getObjectId() != null;
        }
        if (value instanceof Map) {
            Map<String, Object> map = (Map) value;
            for (Object item : map.values()) {
                if (!canBeSerializedAsValue(item)) {
                    return false;
                }
            }
        } else if (value instanceof JSONArray) {
            JSONArray array = (JSONArray) value;
            for (int i = 0; i < array.length(); i++) {
                try {
                    if (!canBeSerializedAsValue(array.get(i))) {
                        return false;
                    }
                } catch (JSONException e) {
                    throw new RuntimeException("Unable to find related objects for saving.", e);
                }
            }
        } else if (value instanceof JSONObject) {
            JSONObject dictionary = (JSONObject) value;
            Iterator<String> keys = dictionary.keys();
            while (keys.hasNext()) {
                try {
                    Object v = dictionary.get(keys.next());
                    if (!canBeSerializedAsValue(v)) {
                        return false;
                    }
                } catch (JSONException e2) {
                    throw new RuntimeException("Unable to find related objects for saving.", e2);
                }
            }
        } else if (value instanceof ParseACL) {
            ParseACL acl = (ParseACL) value;
            if (acl.hasUnresolvedUser() && !canBeSerializedAsValue(ParseUser.getCurrentUser())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canBeSerialized() {
        boolean z = false;
        synchronized (this.mutex) {
            if (canBeSerializedAsValue(this.estimatedData)) {
                if (!isDataAvailable("ACL") || getACL(false) == null || !getACL(false).hasUnresolvedUser()) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task<Void> deepSaveAsync(Object object, String sessionToken) {
        List<ParseObject> objects = new ArrayList<>();
        List<ParseFile> files = new ArrayList<>();
        collectDirtyChildren(object, objects, files);
        List<Task<Void>> fileSaveTasks = new ArrayList<>();
        for (ParseFile file : files) {
            fileSaveTasks.add(file.saveAsync(null));
        }
        return Task.whenAll(fileSaveTasks).onSuccessTask(new AnonymousClass21(objects, sessionToken));
    }

    /* renamed from: com.parse.ParseObject$21, reason: invalid class name */
    static class AnonymousClass21 implements Continuation<Void, Task<Void>> {
        final /* synthetic */ List val$objects;
        final /* synthetic */ String val$sessionToken;

        AnonymousClass21(List list, String str) {
            this.val$objects = list;
            this.val$sessionToken = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.parse.Continuation
        public Task<Void> then(Task<Void> task) throws Exception {
            IdentityHashMap<ParseObject, Boolean> uniqueObjects = new IdentityHashMap<>();
            for (ParseObject obj : this.val$objects) {
                uniqueObjects.put(obj, true);
            }
            final Capture<List<ParseObject>> remaining = new Capture<>(new ArrayList(uniqueObjects.keySet()));
            return Task.forResult(null).continueWhile(new Callable<Boolean>() { // from class: com.parse.ParseObject.21.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() throws Exception {
                    return Boolean.valueOf(((List) remaining.get()).size() > 0);
                }
            }, new AnonymousClass2(remaining));
        }

        /* renamed from: com.parse.ParseObject$21$2, reason: invalid class name */
        class AnonymousClass2 implements Continuation<Void, Task<Void>> {
            final /* synthetic */ Capture val$remaining;

            AnonymousClass2(Capture capture) {
                this.val$remaining = capture;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                final List<ParseObject> current = new ArrayList<>();
                ArrayList arrayList = new ArrayList();
                for (ParseObject obj : (List) this.val$remaining.get()) {
                    if (obj.canBeSerialized()) {
                        current.add(obj);
                    } else {
                        arrayList.add(obj);
                    }
                }
                this.val$remaining.set(arrayList);
                if (current.size() == 0) {
                    throw new RuntimeException("Unable to save a PFObject with a relation to a cycle.");
                }
                Task<Void> result = Task.forResult(null);
                if (ParseUser.getCurrentUser() != null && ParseUser.getCurrentUser().isLazy() && current.contains(ParseUser.getCurrentUser())) {
                    result = result.onSuccessTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.21.2.2
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Void> task2) throws Exception {
                            return ParseUser.getCurrentUser().saveAsync();
                        }
                    }).onSuccess(new Continuation<Void, Void>() { // from class: com.parse.ParseObject.21.2.1
                        @Override // com.parse.Continuation
                        public Void then(Task<Void> task2) throws Exception {
                            current.remove(ParseUser.getCurrentUser());
                            return null;
                        }
                    });
                }
                List<String> ops = new ArrayList<>();
                List<Map<String, ParseFieldOperation>> operations = new ArrayList<>();
                return result.onSuccessTask(new AnonymousClass3(current, operations, ops));
            }

            /* renamed from: com.parse.ParseObject$21$2$3, reason: invalid class name */
            class AnonymousClass3 implements Continuation<Void, Task<Void>> {
                final /* synthetic */ List val$current;
                final /* synthetic */ List val$operations;
                final /* synthetic */ List val$ops;

                AnonymousClass3(List list, List list2, List list3) {
                    this.val$current = list;
                    this.val$operations = list2;
                    this.val$ops = list3;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.parse.Continuation
                public Task<Void> then(Task<Void> task) throws Exception {
                    return this.val$current.size() == 0 ? Task.forResult(null) : ParseObject.enqueueForAll(this.val$current, new AnonymousClass1());
                }

                /* renamed from: com.parse.ParseObject$21$2$3$1, reason: invalid class name */
                class AnonymousClass1 implements Continuation<Void, Task<Void>> {
                    AnonymousClass1() {
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.parse.Continuation
                    public Task<Void> then(Task<Void> toAwait) throws Exception {
                        for (ParseObject obj : AnonymousClass3.this.val$current) {
                            synchronized (obj.mutex) {
                                obj.validateSave();
                                AnonymousClass3.this.val$operations.add(obj.startSave());
                            }
                        }
                        return toAwait.continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseObject.21.2.3.1.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.parse.Continuation
                            public Task<Void> then(Task<Void> task) throws Exception {
                                JSONArray commands = new JSONArray();
                                for (int i = 0; i < AnonymousClass3.this.val$current.size(); i++) {
                                    ParseCommand command = ((ParseObject) AnonymousClass3.this.val$current.get(i)).constructSaveCommand((Map) AnonymousClass3.this.val$operations.get(i), PointerEncodingStrategy.get(), AnonymousClass21.this.val$sessionToken);
                                    JSONObject jsonCommand = command.toJSONObject();
                                    commands.put(jsonCommand);
                                    AnonymousClass3.this.val$ops.add(command.getOp());
                                }
                                ParseCommand multiCommand = new ParseCommand("multi", AnonymousClass21.this.val$sessionToken);
                                multiCommand.put("commands", commands);
                                return multiCommand.executeAsync().cast().onSuccess(new Continuation<JSONArray, Void>() { // from class: com.parse.ParseObject.21.2.3.1.1.1
                                    @Override // com.parse.Continuation
                                    public Void then(Task<JSONArray> task2) throws Exception {
                                        for (int i2 = 0; i2 < AnonymousClass3.this.val$current.size(); i2++) {
                                            String op = (String) AnonymousClass3.this.val$ops.get(i2);
                                            JSONObject result = task2.getResult().getJSONObject(i2);
                                            ((ParseObject) AnonymousClass3.this.val$current.get(i2)).handleSaveResult(op, result, (Map) AnonymousClass3.this.val$operations.get(i2));
                                        }
                                        return null;
                                    }
                                });
                            }
                        });
                    }
                }
            }
        }
    }

    private static Task<Void> saveAllAsync(List<ParseObject> objects) {
        return deepSaveAsync(objects, ParseUser.getCurrentSessionToken());
    }

    public static void saveAll(List<ParseObject> objects) throws Exception {
        Parse.waitForTask(saveAllAsync(objects));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends ParseObject> Task<List<T>> fetchAllIfNeededAsync(final List<T> objects, Task<Void> toAwait) {
        List<String> ids = new ArrayList<>();
        String className = null;
        for (T object : objects) {
            if (!object.isDataAvailable()) {
                if (className != null && !className.equals(object.getClassName())) {
                    throw new IllegalArgumentException("All objects should have the same class");
                }
                className = object.getClassName();
                String id = object.getObjectId();
                if (id != null) {
                    ids.add(id);
                }
            }
        }
        if (ids.size() == 0) {
            return Task.forResult(objects);
        }
        final ParseQuery<T> query = ParseQuery.getQuery(className);
        query.whereContainedIn("objectId", ids);
        return toAwait.continueWithTask(new Continuation<Void, Task<List<T>>>() { // from class: com.parse.ParseObject.23
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<List<T>> then(Task<Void> task) throws Exception {
                return query.findWithCachePolicyAsync(ParseQuery.CachePolicy.IGNORE_CACHE);
            }
        }).onSuccess(new Continuation<List<T>, List<T>>() { // from class: com.parse.ParseObject.22
            @Override // com.parse.Continuation
            public List<T> then(Task<List<T>> task) throws Exception {
                Map<String, T> resultMap = new HashMap<>();
                for (T t : task.getResult()) {
                    resultMap.put(t.getObjectId(), t);
                }
                for (int i = 0; i < objects.size(); i++) {
                    if (!((ParseObject) objects.get(i)).isDataAvailable()) {
                        ParseObject parseObject = (ParseObject) resultMap.get(((ParseObject) objects.get(i)).getObjectId());
                        if (parseObject == null) {
                            throw new RuntimeException("Object id " + ((ParseObject) objects.get(i)).getObjectId() + " does not exist");
                        }
                        ((ParseObject) objects.get(i)).mergeFromObject(parseObject);
                        ((ParseObject) objects.get(i)).hasBeenFetched = true;
                    }
                }
                return objects;
            }
        });
    }

    private static <T extends ParseObject> Task<List<T>> fetchAllIfNeededAsync(final List<T> objects) {
        return enqueueForAll(objects, new Continuation<Void, Task<List<T>>>() { // from class: com.parse.ParseObject.24
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<List<T>> then(Task<Void> task) throws Exception {
                return ParseObject.fetchAllIfNeededAsync(objects, task);
            }
        });
    }

    public static <T extends ParseObject> List<T> fetchAllIfNeeded(List<T> objects) throws ParseException {
        return (List) Parse.waitForTask(fetchAllIfNeededAsync(objects));
    }

    public static <T extends ParseObject> void fetchAllIfNeededInBackground(List<T> objects, FindCallback<T> callback) {
        Parse.callbackOnMainThreadAsync(fetchAllIfNeededAsync(objects), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends ParseObject> Task<List<T>> fetchAllAsync(final List<T> objects, Task<Void> toAwait) {
        if (objects.size() == 0) {
            return Task.forResult(objects);
        }
        List<String> ids = new ArrayList<>();
        String className = objects.get(0).getClassName();
        for (int i = 0; i < objects.size(); i++) {
            if (!objects.get(i).getClassName().equals(className)) {
                throw new IllegalArgumentException("All objects should have the same class");
            }
            String id = objects.get(i).getObjectId();
            if (id == null) {
                throw new IllegalArgumentException("All objects must exist on the server");
            }
            ids.add(objects.get(i).getObjectId());
        }
        final ParseQuery<T> query = ParseQuery.getQuery(className);
        query.whereContainedIn("objectId", ids);
        return toAwait.continueWithTask(new Continuation<Void, Task<List<T>>>() { // from class: com.parse.ParseObject.26
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<List<T>> then(Task<Void> task) throws Exception {
                return query.findWithCachePolicyAsync(ParseQuery.CachePolicy.IGNORE_CACHE);
            }
        }).onSuccess(new Continuation<List<T>, List<T>>() { // from class: com.parse.ParseObject.25
            @Override // com.parse.Continuation
            public List<T> then(Task<List<T>> task) throws Exception {
                Map<String, T> resultMap = new HashMap<>();
                for (T t : task.getResult()) {
                    resultMap.put(t.getObjectId(), t);
                }
                for (int i2 = 0; i2 < objects.size(); i2++) {
                    ParseObject newObject = (ParseObject) resultMap.get(((ParseObject) objects.get(i2)).getObjectId());
                    if (newObject == null) {
                        throw new RuntimeException("Object id " + ((ParseObject) objects.get(i2)).getObjectId() + " does not exist");
                    }
                    ((ParseObject) objects.get(i2)).mergeFromObject(newObject);
                    ((ParseObject) objects.get(i2)).hasBeenFetched = true;
                }
                return objects;
            }
        });
    }

    private static <T extends ParseObject> Task<List<T>> fetchAllAsync(final List<T> objects) {
        return enqueueForAll(objects, new Continuation<Void, Task<List<T>>>() { // from class: com.parse.ParseObject.27
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<List<T>> then(Task<Void> task) throws Exception {
                return ParseObject.fetchAllAsync(objects, task);
            }
        });
    }

    public static List<ParseObject> fetchAll(List<ParseObject> objects) throws ParseException {
        return (List) Parse.waitForTask(fetchAllAsync(objects));
    }

    public static <T extends ParseObject> void fetchAllInBackground(List<T> objects, FindCallback<T> callback) {
        Parse.callbackOnMainThreadAsync(fetchAllAsync(objects), callback);
    }

    public static void saveAllInBackground(List<ParseObject> objects, SaveCallback callback) {
        Parse.callbackOnMainThreadAsync(saveAllAsync(objects), callback);
    }

    public static void saveAllInBackground(List<ParseObject> objects) {
        saveAllInBackground(objects, null);
    }

    public void remove(String key) {
        synchronized (this.mutex) {
            Object object = get(key);
            if (object != null) {
                performOperation(key, ParseDeleteOperation.getInstance());
            }
        }
    }

    public boolean has(String key) {
        return containsKey(key);
    }

    private Map<String, ParseFieldOperation> currentOperations() {
        Map<String, ParseFieldOperation> last;
        synchronized (this.mutex) {
            last = this.operationSetQueue.getLast();
        }
        return last;
    }

    private void applyOperations(Map<String, ParseFieldOperation> operations, Map<String, Object> map) {
        synchronized (this.mutex) {
            for (String key : operations.keySet()) {
                ParseFieldOperation operation = operations.get(key);
                Object oldValue = map.get(key);
                Object newValue = operation.apply(oldValue, this, key);
                if (newValue != null) {
                    map.put(key, newValue);
                } else {
                    map.remove(key);
                }
            }
        }
    }

    private void rebuildEstimatedData() {
        synchronized (this.mutex) {
            this.estimatedData.clear();
            this.estimatedData.putAll(this.serverData);
            Iterator i$ = this.operationSetQueue.iterator();
            while (i$.hasNext()) {
                Map<String, ParseFieldOperation> operations = i$.next();
                applyOperations(operations, this.estimatedData);
            }
        }
    }

    void performOperation(String key, ParseFieldOperation operation) {
        synchronized (this.mutex) {
            Object oldValue = this.estimatedData.get(key);
            Object newValue = operation.apply(oldValue, this, key);
            if (newValue != null) {
                this.estimatedData.put(key, newValue);
            } else {
                this.estimatedData.remove(key);
            }
            ParseFieldOperation oldOperation = currentOperations().get(key);
            ParseFieldOperation newOperation = operation.mergeWithPrevious(oldOperation);
            currentOperations().put(key, newOperation);
            checkpointMutableContainer(newValue);
            this.dataAvailability.put(key, Boolean.TRUE);
        }
    }

    public void put(String key, Object value) {
        if (key == null) {
            throw new IllegalArgumentException("key may not be null.");
        }
        if (value == null) {
            throw new IllegalArgumentException("value may not be null.");
        }
        if (!Parse.isValidType(value)) {
            throw new IllegalArgumentException("invalid type for value: " + value.getClass().toString());
        }
        performOperation(key, new ParseSetOperation(value));
    }

    public void increment(String key) {
        increment(key, 1);
    }

    public void increment(String key, Number amount) {
        ParseIncrementOperation operation = new ParseIncrementOperation(amount);
        performOperation(key, operation);
    }

    public void add(String key, Object value) {
        addAll(key, Arrays.asList(value));
    }

    public void addAll(String key, Collection<?> values) {
        ParseAddOperation operation = new ParseAddOperation(values);
        performOperation(key, operation);
    }

    public void addUnique(String key, Object value) {
        addAllUnique(key, Arrays.asList(value));
    }

    public void addAllUnique(String key, Collection<?> values) {
        ParseAddUniqueOperation operation = new ParseAddUniqueOperation(values);
        performOperation(key, operation);
    }

    public void removeAll(String key, Collection<?> values) {
        ParseRemoveOperation operation = new ParseRemoveOperation(values);
        performOperation(key, operation);
    }

    public boolean containsKey(String key) {
        boolean zContainsKey;
        synchronized (this.mutex) {
            zContainsKey = this.estimatedData.containsKey(key);
        }
        return zContainsKey;
    }

    public String getString(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (!(value instanceof String)) {
                return null;
            }
            return (String) value;
        }
    }

    public byte[] getBytes(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (!(value instanceof byte[])) {
                return null;
            }
            return (byte[]) value;
        }
    }

    public Number getNumber(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (!(value instanceof Number)) {
                return null;
            }
            return (Number) value;
        }
    }

    public JSONArray getJSONArray(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (value instanceof List) {
                value = Parse.encode(value, PointerOrLocalIdEncodingStrategy.get());
                put(key, value);
            }
            if (!(value instanceof JSONArray)) {
                return null;
            }
            return (JSONArray) value;
        }
    }

    public <T> List<T> getList(String key) {
        List<T> list = null;
        synchronized (this.mutex) {
            if (this.estimatedData.containsKey(key)) {
                Object value = this.estimatedData.get(key);
                if (value instanceof JSONArray) {
                    ParseDecoder decoder = new ParseDecoder();
                    value = decoder.convertJSONArrayToList((JSONArray) value);
                    put(key, value);
                }
                if (value instanceof List) {
                    list = (List) value;
                }
            }
        }
        return list;
    }

    public <V> Map<String, V> getMap(String key) {
        Map<String, V> map = null;
        synchronized (this.mutex) {
            if (this.estimatedData.containsKey(key)) {
                Object value = this.estimatedData.get(key);
                if (value instanceof JSONObject) {
                    ParseDecoder decoder = new ParseDecoder();
                    value = decoder.convertJSONObjectToMap((JSONObject) value);
                    put(key, value);
                }
                if (value instanceof Map) {
                    map = (Map) value;
                }
            }
        }
        return map;
    }

    public JSONObject getJSONObject(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (value instanceof Map) {
                value = Parse.encode(value, PointerOrLocalIdEncodingStrategy.get());
                put(key, value);
            }
            if (!(value instanceof JSONObject)) {
                return null;
            }
            return (JSONObject) value;
        }
    }

    public int getInt(String key) {
        Number number = getNumber(key);
        if (number == null) {
            return 0;
        }
        return number.intValue();
    }

    public double getDouble(String key) {
        Number number = getNumber(key);
        if (number == null) {
            return 0.0d;
        }
        return number.doubleValue();
    }

    public long getLong(String key) {
        Number number = getNumber(key);
        if (number == null) {
            return 0L;
        }
        return number.longValue();
    }

    public boolean getBoolean(String key) {
        boolean zBooleanValue = false;
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (this.estimatedData.containsKey(key)) {
                Object value = this.estimatedData.get(key);
                if (value instanceof Boolean) {
                    zBooleanValue = ((Boolean) value).booleanValue();
                }
            }
        }
        return zBooleanValue;
    }

    public Date getDate(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (!(value instanceof Date)) {
                return null;
            }
            return (Date) value;
        }
    }

    public ParseObject getParseObject(String key) {
        Object value = get(key);
        if (value instanceof ParseObject) {
            return (ParseObject) value;
        }
        return null;
    }

    public ParseUser getParseUser(String key) {
        Object value = get(key);
        if (value instanceof ParseUser) {
            return (ParseUser) value;
        }
        return null;
    }

    public ParseFile getParseFile(String key) {
        Object value = get(key);
        if (value instanceof ParseFile) {
            return (ParseFile) value;
        }
        return null;
    }

    public ParseGeoPoint getParseGeoPoint(String key) {
        synchronized (this.mutex) {
            checkGetAccess(key);
            if (!this.estimatedData.containsKey(key)) {
                return null;
            }
            Object value = this.estimatedData.get(key);
            if (!(value instanceof ParseGeoPoint)) {
                return null;
            }
            return (ParseGeoPoint) value;
        }
    }

    public ParseACL getACL() {
        return getACL(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ParseACL getACL(boolean mayCopy) {
        synchronized (this.mutex) {
            checkGetAccess("ACL");
            Object acl = this.estimatedData.get("ACL");
            if (acl == null) {
                return null;
            }
            if (!(acl instanceof ParseACL)) {
                throw new RuntimeException("only ACLs can be stored in the ACL key");
            }
            if (mayCopy && ((ParseACL) acl).isShared()) {
                ParseACL copy = ((ParseACL) acl).copy();
                this.estimatedData.put("ACL", copy);
                addToHashedObjects(copy);
                return copy;
            }
            return (ParseACL) acl;
        }
    }

    public void setACL(ParseACL acl) {
        put("ACL", acl);
    }

    public boolean isDataAvailable() {
        boolean z;
        synchronized (this.mutex) {
            z = this.hasBeenFetched;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDataAvailable(String key) {
        boolean z;
        synchronized (this.mutex) {
            z = isDataAvailable() || (this.dataAvailability.containsKey(key) && this.dataAvailability.get(key).booleanValue());
        }
        return z;
    }

    public <T extends ParseObject> ParseRelation<T> getRelation(String key) {
        ParseRelation<T> relation;
        synchronized (this.mutex) {
            relation = new ParseRelation<>(this, key);
            Object value = this.estimatedData.get(key);
            if (value instanceof ParseRelation) {
                relation.setTargetClass(((ParseRelation) value).getTargetClass());
            }
        }
        return relation;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x000f, B:9:0x0011, B:11:0x001b, B:13:0x0023, B:15:0x002d, B:16:0x003f, B:21:0x0044, B:23:0x0048, B:24:0x004f), top: B:26:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object get(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.Object r5 = r7.mutex
            monitor-enter(r5)
            r7.checkGetAccess(r8)     // Catch: java.lang.Throwable -> L41
            java.util.Map<java.lang.String, java.lang.Object> r4 = r7.estimatedData     // Catch: java.lang.Throwable -> L41
            boolean r4 = r4.containsKey(r8)     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L11
            r3 = 0
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L41
        L10:
            return r3
        L11:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r7.estimatedData     // Catch: java.lang.Throwable -> L41
            java.lang.Object r3 = r4.get(r8)     // Catch: java.lang.Throwable -> L41
            boolean r4 = r3 instanceof com.parse.ParseACL     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L44
            java.lang.String r4 = "ACL"
            boolean r4 = r8.equals(r4)     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L44
            r0 = r3
            com.parse.ParseACL r0 = (com.parse.ParseACL) r0     // Catch: java.lang.Throwable -> L41
            r1 = r0
            boolean r4 = r1.isShared()     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L44
            com.parse.ParseACL r2 = r1.copy()     // Catch: java.lang.Throwable -> L41
            java.util.Map<java.lang.String, java.lang.Object> r4 = r7.estimatedData     // Catch: java.lang.Throwable -> L41
            java.lang.String r6 = "ACL"
            r4.put(r6, r2)     // Catch: java.lang.Throwable -> L41
            r7.addToHashedObjects(r2)     // Catch: java.lang.Throwable -> L41
            com.parse.ParseACL r3 = r7.getACL()     // Catch: java.lang.Throwable -> L41
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L41
            goto L10
        L41:
            r4 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L41
            throw r4
        L44:
            boolean r4 = r3 instanceof com.parse.ParseRelation     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L4f
            r0 = r3
            com.parse.ParseRelation r0 = (com.parse.ParseRelation) r0     // Catch: java.lang.Throwable -> L41
            r4 = r0
            r4.ensureParentAndKey(r7, r8)     // Catch: java.lang.Throwable -> L41
        L4f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L41
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.parse.ParseObject.get(java.lang.String):java.lang.Object");
    }

    private void checkGetAccess(String key) {
        if (!isDataAvailable(key)) {
            throw new IllegalStateException("ParseObject has no data for this key.  Call fetchIfNeeded() to get the data.");
        }
    }

    public boolean hasSameId(ParseObject other) {
        boolean z;
        synchronized (this.mutex) {
            z = getClassName() != null && getObjectId() != null && getClassName().equals(other.getClassName()) && getObjectId().equals(other.getObjectId());
        }
        return z;
    }

    void registerSaveListener(GetCallback<ParseObject> callback) {
        synchronized (this.mutex) {
            this.saveEvent.subscribe(callback);
        }
    }

    void unregisterSaveListener(GetCallback<ParseObject> callback) {
        synchronized (this.mutex) {
            this.saveEvent.unsubscribe(callback);
        }
    }

    static String getClassName(Class<? extends ParseObject> clazz) {
        String name = classNames.get(clazz);
        if (name == null) {
            ParseClassName info = (ParseClassName) clazz.getAnnotation(ParseClassName.class);
            if (info == null) {
                return null;
            }
            name = info.value();
            classNames.put(clazz, name);
        }
        return name;
    }

    void setDefaultValues() {
        if (needsDefaultACL() && ParseACL.getDefaultACL() != null) {
            setACL(ParseACL.getDefaultACL());
        }
    }

    boolean needsDefaultACL() {
        return true;
    }

    static void registerParseSubclasses() {
        registerSubclass(ParseUser.class);
        registerSubclass(ParseRole.class);
        registerSubclass(ParseInstallation.class);
    }
}
