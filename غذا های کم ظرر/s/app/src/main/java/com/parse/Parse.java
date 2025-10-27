package com.parse;

import android.content.Context;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.util.Log;
import com.parse.ParseQuery;
import com.parse.Task;
import com.parse.codec.binary.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public class Parse {
    public static final int LOG_LEVEL_DEBUG = 3;
    public static final int LOG_LEVEL_ERROR = 6;
    public static final int LOG_LEVEL_INFO = 4;
    public static final int LOG_LEVEL_NONE = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_VERBOSE = 2;
    public static final int LOG_LEVEL_WARNING = 5;
    private static final Object SCHEDULED_EXECUTOR_LOCK;
    private static final String TAG = "com.parse.Parse";
    static Context applicationContext;
    static String applicationId;
    static String clientKey;
    private static final DateFormat dateFormat;
    private static ScheduledExecutorService scheduledExecutor;
    private static int logLevel = 6;
    static int maxParseFileSize = 10485760;
    static int maxKeyValueCacheBytes = AccessibilityEventCompat.TYPE_TOUCH_INTERACTION_END;
    static int maxKeyValueCacheFiles = 1000;
    static ParseCommandCache commandCache = null;
    static final Object lock = new Object();

    static {
        DateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        format.setTimeZone(new SimpleTimeZone(0, "GMT"));
        dateFormat = format;
        SCHEDULED_EXECUTOR_LOCK = new Object();
    }

    private Parse() {
        throw new AssertionError();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.parse.Parse$1] */
    public static void initialize(Context context, String applicationId2, String clientKey2) {
        ParseRequest.initialize(context);
        ParseObject.registerParseSubclasses();
        applicationId = applicationId2;
        clientKey = clientKey2;
        if (context != null) {
            applicationContext = context.getApplicationContext();
            checkCacheApplicationId();
            new Thread("Parse.initialize Disk Check & Starting Command Cache") { // from class: com.parse.Parse.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Parse.getCommandCache();
                }
            }.start();
        }
        ParseFieldOperations.registerDefaultDecoders();
        GcmRegistrar.updateAsync();
    }

    static Context getApplicationContext() {
        checkContext();
        return applicationContext;
    }

    public static void setLogLevel(int logLevel2) {
        logLevel = logLevel2;
    }

    public static int getLogLevel() {
        return logLevel;
    }

    private static void log(int messageLogLevel, String tag, String message, Throwable tr) {
        if (messageLogLevel >= logLevel) {
            if (tr == null) {
                Log.println(logLevel, tag, message);
            } else {
                Log.println(logLevel, tag, message + '\n' + Log.getStackTraceString(tr));
            }
        }
    }

    static void logV(String tag, String message, Throwable tr) {
        log(2, tag, message, tr);
    }

    static void logV(String tag, String message) {
        logV(tag, message, null);
    }

    static void logD(String tag, String message, Throwable tr) {
        log(3, tag, message, tr);
    }

    static void logD(String tag, String message) {
        logD(tag, message, null);
    }

    static void logI(String tag, String message, Throwable tr) {
        log(4, tag, message, tr);
    }

    static void logI(String tag, String message) {
        logI(tag, message, null);
    }

    static void logW(String tag, String message, Throwable tr) {
        log(5, tag, message, tr);
    }

    static void logW(String tag, String message) {
        logW(tag, message, null);
    }

    static void logE(String tag, String message, Throwable tr) {
        log(6, tag, message, tr);
    }

    static void logE(String tag, String message) {
        logE(tag, message, null);
    }

    static void setContextIfNeeded(Context context) {
        if (applicationContext == null) {
            applicationContext = context;
        }
    }

    static File getParseDir() {
        File dir;
        synchronized (lock) {
            checkContext();
            dir = applicationContext.getDir("Parse", 0);
        }
        return dir;
    }

    static File getParseCacheDir(String subDir) {
        File dir;
        synchronized (lock) {
            checkContext();
            File cacheDir = new File(applicationContext.getCacheDir(), "com.parse");
            dir = new File(cacheDir, subDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
        }
        return dir;
    }

    static File getParseFilesDir(String subDir) {
        File dir;
        synchronized (lock) {
            checkContext();
            File cacheDir = new File(applicationContext.getFilesDir(), "com.parse");
            dir = new File(cacheDir, subDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
        }
        return dir;
    }

    static void recursiveDelete(File file) {
        synchronized (lock) {
            if (file.isDirectory()) {
                File[] arr$ = file.listFiles();
                for (File f : arr$) {
                    recursiveDelete(f);
                }
            }
            file.delete();
        }
    }

    static void checkCacheApplicationId() {
        synchronized (lock) {
            if (applicationId != null) {
                File applicationIdFile = new File(getParseDir(), "applicationId");
                if (applicationIdFile.exists()) {
                    boolean matches = false;
                    try {
                        RandomAccessFile f = new RandomAccessFile(applicationIdFile, "r");
                        byte[] bytes = new byte[(int) f.length()];
                        f.readFully(bytes);
                        f.close();
                        String diskApplicationId = new String(bytes, "UTF-8");
                        matches = diskApplicationId.equals(applicationId);
                    } catch (FileNotFoundException e) {
                    } catch (IOException e2) {
                    }
                    if (!matches) {
                        recursiveDelete(getParseDir());
                    }
                }
                try {
                    FileOutputStream out = new FileOutputStream(new File(getParseDir(), "applicationId"));
                    out.write(applicationId.getBytes("UTF-8"));
                    out.close();
                } catch (FileNotFoundException e3) {
                } catch (UnsupportedEncodingException e4) {
                } catch (IOException e5) {
                }
            }
        }
    }

    static File getKeyValueCacheDir() {
        File parseCacheDir;
        synchronized (lock) {
            checkContext();
            File appCacheDir = applicationContext.getCacheDir();
            parseCacheDir = new File(appCacheDir, "ParseKeyValueCache");
            if (!parseCacheDir.isDirectory() && !parseCacheDir.mkdir()) {
                throw new RuntimeException("could not create Parse cache directory");
            }
        }
        return parseCacheDir;
    }

    static File getKeyValueCacheFile(String key) {
        final String suffix = '.' + key;
        File[] matches = getKeyValueCacheDir().listFiles(new FilenameFilter() { // from class: com.parse.Parse.2
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String filename) {
                return filename.endsWith(suffix);
            }
        });
        if (matches == null || matches.length == 0) {
            return null;
        }
        return matches[0];
    }

    static long getKeyValueCacheAge(File cacheFile) {
        String name = cacheFile.getName();
        try {
            return Long.parseLong(name.substring(0, name.indexOf(46)));
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    static File createKeyValueCacheFile(String key) {
        String filename = String.valueOf(new Date().getTime()) + '.' + key;
        return new File(getKeyValueCacheDir(), filename);
    }

    static void clearCacheDir() {
        File dir = getKeyValueCacheDir();
        File[] entries = dir.listFiles();
        if (entries != null) {
            for (File file : entries) {
                file.delete();
            }
        }
    }

    static void saveToKeyValueCache(String key, String value) {
        File prior = getKeyValueCacheFile(key);
        if (prior != null) {
            prior.delete();
        }
        File f = createKeyValueCacheFile(key);
        try {
            FileOutputStream out = new FileOutputStream(f);
            out.write(value.getBytes("UTF-8"));
            out.close();
        } catch (UnsupportedEncodingException e) {
        } catch (IOException e2) {
        }
        File[] files = getKeyValueCacheDir().listFiles();
        int numFiles = files.length;
        int numBytes = 0;
        for (File file : files) {
            numBytes = (int) (numBytes + file.length());
        }
        if (numFiles > maxKeyValueCacheFiles || numBytes > maxKeyValueCacheBytes) {
            Arrays.sort(files, new Comparator<File>() { // from class: com.parse.Parse.3
                @Override // java.util.Comparator
                public int compare(File f1, File f2) {
                    int dateCompare = Long.valueOf(f1.lastModified()).compareTo(Long.valueOf(f2.lastModified()));
                    return dateCompare != 0 ? dateCompare : f1.getName().compareTo(f2.getName());
                }
            });
            for (File file2 : files) {
                numFiles--;
                numBytes = (int) (numBytes - file2.length());
                file2.delete();
                if (numFiles <= maxKeyValueCacheFiles && numBytes <= maxKeyValueCacheBytes) {
                    return;
                }
            }
        }
    }

    static void clearFromKeyValueCache(String key) {
        File file = getKeyValueCacheFile(key);
        if (file != null) {
            file.delete();
        }
    }

    static String loadFromKeyValueCache(String key, long maxAgeMilliseconds) {
        File file = getKeyValueCacheFile(key);
        if (file == null) {
            return null;
        }
        Date now = new Date();
        long oldestAcceptableAge = Math.max(0L, now.getTime() - maxAgeMilliseconds);
        if (getKeyValueCacheAge(file) < oldestAcceptableAge) {
            return null;
        }
        file.setLastModified(now.getTime());
        try {
            RandomAccessFile f = new RandomAccessFile(file, "r");
            byte[] bytes = new byte[(int) f.length()];
            f.readFully(bytes);
            f.close();
            return new String(bytes, "UTF-8");
        } catch (IOException e) {
            logE(TAG, "error reading from cache", e);
            return null;
        }
    }

    static Object jsonFromKeyValueCache(String key, long maxAgeMilliseconds) {
        String raw = loadFromKeyValueCache(key, maxAgeMilliseconds);
        if (raw == null) {
            return null;
        }
        JSONTokener tokener = new JSONTokener(raw);
        try {
            return tokener.nextValue();
        } catch (JSONException e) {
            logE(TAG, "corrupted cache for " + key, e);
            clearFromKeyValueCache(key);
            return null;
        }
    }

    static ParseCommandCache getCommandCache() {
        ParseCommandCache parseCommandCache;
        synchronized (lock) {
            if (commandCache == null) {
                checkContext();
                commandCache = new ParseCommandCache(applicationContext);
            }
            parseCommandCache = commandCache;
        }
        return parseCommandCache;
    }

    static void checkInit() {
        if (applicationId == null) {
            throw new RuntimeException("applicationId is null. You must call Parse.initialize(context, applicationId, clientKey) before using the Parse library.");
        }
        if (clientKey == null) {
            throw new RuntimeException("clientKey is null. You must call Parse.initialize(context, applicationId, clientKey) before using the Parse library.");
        }
    }

    static void checkContext() {
        if (applicationContext == null) {
            throw new RuntimeException("applicationContext is null. You must call Parse.initialize(context, applicationId, clientKey) before using the Parse library.");
        }
    }

    static boolean hasPermission(String permission) {
        checkContext();
        return applicationContext.checkCallingOrSelfPermission(permission) == 0;
    }

    static void requirePermission(String permission) {
        if (!hasPermission(permission)) {
            throw new IllegalStateException("To use this functionality, add this to your AndroidManifest.xml:\n<uses-permission android:name=\"" + permission + "\" />");
        }
    }

    static boolean isValidType(Object value) {
        return (value instanceof JSONObject) || (value instanceof JSONArray) || (value instanceof String) || (value instanceof Number) || (value instanceof Boolean) || value == JSONObject.NULL || (value instanceof ParseObject) || (value instanceof ParseACL) || (value instanceof ParseFile) || (value instanceof ParseGeoPoint) || (value instanceof Date) || (value instanceof byte[]) || (value instanceof List) || (value instanceof Map) || (value instanceof ParseRelation);
    }

    static Object encode(Object object, ParseObjectEncodingStrategy objectEncoder) {
        try {
            if (object instanceof ParseObject) {
                return objectEncoder.encodeRelatedObject((ParseObject) object);
            }
            if (object instanceof ParseQuery) {
                ParseQuery<?> query = (ParseQuery) object;
                return query.toREST();
            }
            if (object instanceof Date) {
                return encodeDate((Date) object);
            }
            if (object instanceof byte[]) {
                JSONObject json = new JSONObject();
                json.put("__type", "Bytes");
                json.put("base64", Base64.encodeBase64String((byte[]) object));
                return json;
            }
            if (object instanceof ParseFile) {
                ParseFile file = (ParseFile) object;
                JSONObject json2 = new JSONObject();
                json2.put("__type", "File");
                json2.put("url", file.getUrl());
                json2.put("name", file.getName());
                return json2;
            }
            if (object instanceof ParseGeoPoint) {
                ParseGeoPoint point = (ParseGeoPoint) object;
                JSONObject json3 = new JSONObject();
                json3.put("__type", "GeoPoint");
                json3.put("latitude", point.getLatitude());
                json3.put("longitude", point.getLongitude());
                return json3;
            }
            if (object instanceof ParseACL) {
                ParseACL acl = (ParseACL) object;
                return acl.toJSONObject();
            }
            if (object instanceof Map) {
                JSONObject json4 = new JSONObject();
                for (Map.Entry<String, Object> pair : ((Map) object).entrySet()) {
                    json4.put(pair.getKey(), encode(pair.getValue(), objectEncoder));
                }
                return json4;
            }
            if (object instanceof JSONObject) {
                JSONObject map = (JSONObject) object;
                JSONObject json5 = new JSONObject();
                Iterator<String> keys = map.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    json5.put(key, encode(map.opt(key), objectEncoder));
                }
                return json5;
            }
            if (object instanceof List) {
                JSONArray array = new JSONArray();
                for (Object item : (List) object) {
                    array.put(encode(item, objectEncoder));
                }
                return array;
            }
            if (object instanceof JSONArray) {
                JSONArray array2 = (JSONArray) object;
                JSONArray json6 = new JSONArray();
                for (int i = 0; i < array2.length(); i++) {
                    json6.put(encode(array2.opt(i), objectEncoder));
                }
                return json6;
            }
            if (object instanceof ParseRelation) {
                ParseRelation<?> relation = (ParseRelation) object;
                return relation.encodeToJSON(objectEncoder);
            }
            if (object instanceof ParseFieldOperation) {
                return ((ParseFieldOperation) object).encode(objectEncoder);
            }
            if (object instanceof ParseQuery.RelationConstraint) {
                return ((ParseQuery.RelationConstraint) object).encode(objectEncoder);
            }
            if (isValidType(object)) {
                return object;
            }
            throw new IllegalArgumentException("invalid type for ParseObject: " + object.getClass().toString());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    static Date stringToDate(String dateString) {
        Date date;
        synchronized (lock) {
            try {
                date = dateFormat.parse(dateString);
            } catch (java.text.ParseException e) {
                logE(TAG, "could not parse date: " + dateString, e);
                date = null;
            }
        }
        return date;
    }

    static String dateToString(Date date) {
        String str;
        synchronized (lock) {
            str = dateFormat.format(date);
        }
        return str;
    }

    static JSONObject encodeDate(Date date) {
        JSONObject object = new JSONObject();
        String iso = dateToString(date);
        try {
            object.put("__type", "Date");
            object.put("iso", iso);
            return object;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    static Iterable<String> keys(final JSONObject object) {
        return new Iterable<String>() { // from class: com.parse.Parse.4
            @Override // java.lang.Iterable
            public Iterator<String> iterator() {
                Iterator<String> answer = object.keys();
                return answer;
            }
        };
    }

    static boolean isContainerObject(Object object) {
        return (object instanceof JSONObject) || (object instanceof JSONArray) || (object instanceof ParseACL) || (object instanceof ParseGeoPoint) || (object instanceof List) || (object instanceof Map);
    }

    static Number addNumbers(Number first, Number second) {
        if ((first instanceof Double) || (second instanceof Double)) {
            return Double.valueOf(first.doubleValue() + second.doubleValue());
        }
        if ((first instanceof Float) || (second instanceof Float)) {
            return Float.valueOf(first.floatValue() + second.floatValue());
        }
        if ((first instanceof Long) || (second instanceof Long)) {
            return Long.valueOf(first.longValue() + second.longValue());
        }
        if ((first instanceof Integer) || (second instanceof Integer)) {
            return Integer.valueOf(first.intValue() + second.intValue());
        }
        if ((first instanceof Short) || (second instanceof Short)) {
            return Integer.valueOf(first.shortValue() + second.shortValue());
        }
        if ((first instanceof Byte) || (second instanceof Byte)) {
            return Integer.valueOf(first.byteValue() + second.byteValue());
        }
        throw new RuntimeException("Unknown number type.");
    }

    static Number subtractNumbers(Number first, Number second) {
        if ((first instanceof Double) || (second instanceof Double)) {
            return Double.valueOf(first.doubleValue() - second.doubleValue());
        }
        if ((first instanceof Float) || (second instanceof Float)) {
            return Float.valueOf(first.floatValue() - second.floatValue());
        }
        if ((first instanceof Long) || (second instanceof Long)) {
            return Long.valueOf(first.longValue() - second.longValue());
        }
        if ((first instanceof Integer) || (second instanceof Integer)) {
            return Integer.valueOf(first.intValue() - second.intValue());
        }
        if ((first instanceof Short) || (second instanceof Short)) {
            return Integer.valueOf(first.shortValue() - second.shortValue());
        }
        if ((first instanceof Byte) || (second instanceof Byte)) {
            return Integer.valueOf(first.byteValue() - second.byteValue());
        }
        throw new RuntimeException("Unknown number type.");
    }

    static int compareNumbers(Number first, Number second) {
        if ((first instanceof Double) || (second instanceof Double)) {
            return (int) Math.signum(first.doubleValue() - second.doubleValue());
        }
        if ((first instanceof Float) || (second instanceof Float)) {
            return (int) Math.signum(first.floatValue() - second.floatValue());
        }
        if ((first instanceof Long) || (second instanceof Long)) {
            long diff = first.longValue() - second.longValue();
            if (diff < 0) {
                return -1;
            }
            return diff > 0 ? 1 : 0;
        }
        if ((first instanceof Integer) || (second instanceof Integer)) {
            return first.intValue() - second.intValue();
        }
        if ((first instanceof Short) || (second instanceof Short)) {
            return first.shortValue() - second.shortValue();
        }
        if ((first instanceof Byte) || (second instanceof Byte)) {
            return first.byteValue() - second.byteValue();
        }
        throw new RuntimeException("Unknown number type.");
    }

    static String join(Collection<String> items, String delimiter) {
        StringBuffer buffer = new StringBuffer();
        Iterator<String> iter = items.iterator();
        if (iter.hasNext()) {
            buffer.append(iter.next());
            while (iter.hasNext()) {
                buffer.append(delimiter);
                buffer.append(iter.next());
            }
        }
        return buffer.toString();
    }

    static <T> T waitForTask(Task<T> task) throws Exception {
        try {
            task.waitForCompletion();
            if (task.isFaulted()) {
                Exception error = task.getError();
                if (error instanceof ParseException) {
                    throw ((ParseException) error);
                }
                if (error instanceof RuntimeException) {
                    throw ((RuntimeException) error);
                }
                throw new RuntimeException(error);
            }
            if (task.isCancelled()) {
                throw new RuntimeException(new CancellationException());
            }
            return task.getResult();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static ScheduledExecutorService getScheduledExecutor() {
        synchronized (SCHEDULED_EXECUTOR_LOCK) {
            if (scheduledExecutor == null) {
                scheduledExecutor = java.util.concurrent.Executors.newScheduledThreadPool(1);
            }
        }
        return scheduledExecutor;
    }

    static <T> Task<T> callbackOnMainThreadAsync(Task<T> task, ParseCallback<T> callback) {
        return callbackOnMainThreadAsync(task, callback, false);
    }

    static <T> Task<T> callbackOnMainThreadAsync(Task<T> task, final ParseCallback<T> parseCallback, final boolean z) {
        if (parseCallback != null) {
            final Task.TaskCompletionSource taskCompletionSourceCreate = Task.create();
            task.continueWith(new Continuation<T, Void>() { // from class: com.parse.Parse.5
                @Override // com.parse.Continuation
                public Void then(final Task<T> task2) throws Exception {
                    if (task2.isCancelled() && !z) {
                        taskCompletionSourceCreate.setCancelled();
                    } else {
                        Task.UI_THREAD_EXECUTOR.execute(new Runnable() { // from class: com.parse.Parse.5.1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    Exception error = task2.getError();
                                    if (error != null && !(error instanceof ParseException)) {
                                        error = new ParseException(error);
                                    }
                                    parseCallback.internalDone(task2.getResult(), (ParseException) error);
                                    if (task2.isCancelled()) {
                                        taskCompletionSourceCreate.setCancelled();
                                    } else if (task2.isFaulted()) {
                                        taskCompletionSourceCreate.setError(task2.getError());
                                    } else {
                                        taskCompletionSourceCreate.setResult(task2.getResult());
                                    }
                                } catch (Throwable th) {
                                    if (task2.isCancelled()) {
                                        taskCompletionSourceCreate.setCancelled();
                                    } else if (task2.isFaulted()) {
                                        taskCompletionSourceCreate.setError(task2.getError());
                                    } else {
                                        taskCompletionSourceCreate.setResult(task2.getResult());
                                    }
                                    throw th;
                                }
                            }
                        });
                    }
                    return null;
                }
            });
            return taskCompletionSourceCreate.getTask();
        }
        return task;
    }
}
