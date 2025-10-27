package com.parse;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

@ParseClassName("_Installation")
/* loaded from: classes.dex */
public class ParseInstallation extends ParseObject {
    private static final String STORAGE_LOCATION = "currentInstallation";
    private static final String TAG = "com.parse.ParseInstallation";
    private static final Object installationLock = new Object();
    static ParseInstallation currentInstallation = null;
    static String installationId = null;
    static final String INSTALLATION_ID_LOCATION = "installationId";
    private static final List<String> readonlyFields = Arrays.asList("deviceType", INSTALLATION_ID_LOCATION, "deviceToken", "pushType", "timeZone", "appVersion", "appName", "parseVersion", "deviceTokenLastModified", "appIdentifier");

    @Override // com.parse.ParseObject
    void setDefaultValues() {
        super.setDefaultValues();
        super.put("deviceType", "android");
        super.put(INSTALLATION_ID_LOCATION, getOrCreateCurrentInstallationId());
    }

    static boolean hasCurrentInstallation() {
        boolean hasCurrentInstallation;
        synchronized (installationLock) {
            hasCurrentInstallation = currentInstallation != null || new File(Parse.getParseDir(), STORAGE_LOCATION).exists();
        }
        return hasCurrentInstallation;
    }

    public static ParseInstallation getCurrentInstallation() {
        boolean deserializedInstallationFromDisk = false;
        synchronized (installationLock) {
            if (currentInstallation == null) {
                ParseObject installation = getFromDisk(Parse.applicationContext, STORAGE_LOCATION);
                if (installation == null) {
                    currentInstallation = (ParseInstallation) ParseObject.create(ParseInstallation.class);
                } else {
                    deserializedInstallationFromDisk = true;
                    currentInstallation = (ParseInstallation) installation;
                    Parse.logV(TAG, "Successfully deserialized Installation object");
                }
            }
        }
        if (deserializedInstallationFromDisk) {
            currentInstallation.maybeUpdateInstallationIdOnDisk();
        }
        return currentInstallation;
    }

    public static ParseQuery<ParseInstallation> getQuery() {
        return ParseQuery.getQuery(ParseInstallation.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: all -> 0x0057, TryCatch #4 {, blocks: (B:4:0x0003, B:6:0x0007, B:11:0x002d, B:29:0x005c, B:23:0x004f, B:20:0x004a, B:21:0x004d, B:12:0x0030, B:14:0x0034, B:15:0x0043), top: B:39:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String getOrCreateCurrentInstallationId() {
        /*
            java.lang.Object r6 = com.parse.ParseInstallation.installationLock
            monitor-enter(r6)
            java.lang.String r5 = com.parse.ParseInstallation.installationId     // Catch: java.lang.Throwable -> L57
            if (r5 != 0) goto L30
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L57
            java.io.File r5 = com.parse.Parse.getParseDir()     // Catch: java.lang.Throwable -> L57
            java.lang.String r7 = "installationId"
            r4.<init>(r5, r7)     // Catch: java.lang.Throwable -> L57
            r2 = 0
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = "r"
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L47
            long r7 = r3.length()     // Catch: java.lang.Throwable -> L69
            int r5 = (int) r7     // Catch: java.lang.Throwable -> L69
            byte[] r0 = new byte[r5]     // Catch: java.lang.Throwable -> L69
            r3.readFully(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L69
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L69
            com.parse.ParseInstallation.installationId = r5     // Catch: java.lang.Throwable -> L69
            if (r3 == 0) goto L30
            r3.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5a java.io.FileNotFoundException -> L66
        L30:
            java.lang.String r5 = com.parse.ParseInstallation.installationId     // Catch: java.lang.Throwable -> L57
            if (r5 != 0) goto L43
            java.util.UUID r5 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L57
            com.parse.ParseInstallation.installationId = r5     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = com.parse.ParseInstallation.installationId     // Catch: java.lang.Throwable -> L57
            setCurrentInstallationId(r5)     // Catch: java.lang.Throwable -> L57
        L43:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = com.parse.ParseInstallation.installationId
            return r5
        L47:
            r5 = move-exception
        L48:
            if (r2 == 0) goto L4d
            r2.close()     // Catch: java.io.FileNotFoundException -> L4e java.lang.Throwable -> L57 java.io.IOException -> L64
        L4d:
            throw r5     // Catch: java.io.FileNotFoundException -> L4e java.lang.Throwable -> L57 java.io.IOException -> L64
        L4e:
            r1 = move-exception
        L4f:
            java.lang.String r5 = "com.parse.ParseInstallation"
            java.lang.String r7 = "Couldn't find existing installationId file. Creating one instead."
            com.parse.Parse.logI(r5, r7)     // Catch: java.lang.Throwable -> L57
            goto L30
        L57:
            r5 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = move-exception
            r2 = r3
        L5c:
            java.lang.String r5 = "com.parse.ParseInstallation"
            java.lang.String r7 = "Unexpected exception reading installation id from disk"
            com.parse.Parse.logE(r5, r7, r1)     // Catch: java.lang.Throwable -> L57
            goto L30
        L64:
            r1 = move-exception
            goto L5c
        L66:
            r1 = move-exception
            r2 = r3
            goto L4f
        L69:
            r5 = move-exception
            r2 = r3
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.parse.ParseInstallation.getOrCreateCurrentInstallationId():java.lang.String");
    }

    static void setCurrentInstallationId(String newInstallationId) {
        synchronized (installationLock) {
            File installationIdFile = new File(Parse.getParseDir(), INSTALLATION_ID_LOCATION);
            RandomAccessFile f = null;
            try {
                RandomAccessFile f2 = new RandomAccessFile(installationIdFile, "rw");
                try {
                    f2.setLength(0L);
                    f2.writeBytes(newInstallationId);
                    if (f2 != null) {
                        try {
                            f2.close();
                        } catch (IOException e) {
                            e = e;
                            Parse.logE(TAG, "Unexpected exception writing installation id to disk", e);
                            installationId = newInstallationId;
                        }
                    }
                    installationId = newInstallationId;
                } catch (Throwable th) {
                    th = th;
                    f = f2;
                    if (f != null) {
                        try {
                            f.close();
                        } catch (IOException e2) {
                            e = e2;
                            Parse.logE(TAG, "Unexpected exception writing installation id to disk", e);
                            installationId = newInstallationId;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public String getInstallationId() {
        return getString(INSTALLATION_ID_LOCATION);
    }

    void checkKeyIsMutable(String key) throws IllegalArgumentException {
        synchronized (this.mutex) {
            if (readonlyFields.contains(key)) {
                throw new IllegalArgumentException("Cannot change " + key + " property of an installation object.");
            }
        }
    }

    @Override // com.parse.ParseObject
    public void put(String key, Object value) throws IllegalArgumentException {
        synchronized (this.mutex) {
            checkKeyIsMutable(key);
            super.put(key, value);
        }
    }

    @Override // com.parse.ParseObject
    public void remove(String key) {
        synchronized (this.mutex) {
            checkKeyIsMutable(key);
            super.remove(key);
        }
    }

    @Override // com.parse.ParseObject
    Task<Void> saveAsync(Task<Void> toAwait) {
        Task<Void> taskSaveAsync;
        synchronized (this.mutex) {
            updateTimezone();
            updateVersionInfo();
            updateDeviceInfo();
            taskSaveAsync = super.saveAsync(toAwait);
        }
        return taskSaveAsync;
    }

    @Override // com.parse.ParseObject
    public void saveEventually(SaveCallback callback) {
        synchronized (this.mutex) {
            updateTimezone();
            updateVersionInfo();
            updateDeviceInfo();
            super.saveEventually(callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.parse.ParseObject
    public <T extends ParseObject> Task<T> fetchAsync(final Task<Void> task) {
        Task<Void> taskForResult;
        Task<T> task2;
        synchronized (this.mutex) {
            if (getObjectId() == null) {
                taskForResult = saveAsync(task);
            } else {
                taskForResult = Task.forResult(null);
            }
            task2 = (Task<T>) taskForResult.onSuccessTask(new Continuation<Void, Task<T>>() { // from class: com.parse.ParseInstallation.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.parse.Continuation
                public Task<T> then(Task<Void> task3) throws Exception {
                    return ParseInstallation.super.fetchAsync(task);
                }
            });
        }
        return task2;
    }

    @Override // com.parse.ParseObject
    void handleSaveResult(String op, JSONObject result, Map<String, ParseFieldOperation> operationsBeforeSave) {
        super.handleSaveResult(op, result, operationsBeforeSave);
        maybeFlushToDisk(this);
    }

    @Override // com.parse.ParseObject
    void handleFetchResult(JSONObject result) {
        super.handleFetchResult(result);
        maybeFlushToDisk(this);
    }

    private void maybeUpdateInstallationIdOnDisk() {
        String installationIdInObject = getInstallationId();
        String installationIdOnDisk = getOrCreateCurrentInstallationId();
        boolean installationIdIsEmpty = installationIdInObject == null || installationIdInObject.length() == 0;
        if (!installationIdIsEmpty && !installationIdInObject.equals(installationIdOnDisk)) {
            Parse.logW(TAG, "Will update installation id on disk: " + installationIdOnDisk + " because it does not match installation id in ParseInstallation: " + installationIdInObject);
            setCurrentInstallationId(installationIdInObject);
        }
    }

    private void updateTimezone() {
        String zone = TimeZone.getDefault().getID();
        if ((zone.indexOf(47) > 0 || zone.equals("GMT")) && !zone.equals(get("timeZone"))) {
            super.put("timeZone", zone);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[Catch: all -> 0x0086, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0027, B:8:0x0033, B:10:0x003a, B:12:0x0046, B:15:0x004e, B:17:0x005a, B:19:0x005d, B:20:0x0062, B:22:0x0070, B:23:0x0077, B:28:0x007e), top: B:32:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void updateVersionInfo() {
        /*
            r11 = this;
            r6 = 1
            r7 = 0
            java.lang.Object r9 = r11.mutex
            monitor-enter(r9)
            android.content.Context r8 = com.parse.Parse.applicationContext     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            java.lang.String r3 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            android.content.Context r8 = com.parse.Parse.applicationContext     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            android.content.pm.PackageManager r5 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            r8 = 0
            android.content.pm.PackageInfo r4 = r5.getPackageInfo(r3, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            java.lang.String r1 = r4.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            r8 = 0
            android.content.pm.ApplicationInfo r8 = r5.getApplicationInfo(r3, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            java.lang.CharSequence r8 = r5.getApplicationLabel(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            java.lang.String r0 = r8.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            if (r3 == 0) goto L38
            java.lang.String r8 = "appIdentifier"
            java.lang.Object r8 = r11.get(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            boolean r8 = r3.equals(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            if (r8 != 0) goto L38
            java.lang.String r8 = "appIdentifier"
            super.put(r8, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
        L38:
            if (r0 == 0) goto L4b
            java.lang.String r8 = "appName"
            java.lang.Object r8 = r11.get(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            boolean r8 = r0.equals(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            if (r8 != 0) goto L4b
            java.lang.String r8 = "appName"
            super.put(r8, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
        L4b:
            if (r1 == 0) goto L79
            r8 = r6
        L4e:
            java.lang.String r10 = "appVersion"
            java.lang.Object r10 = r11.get(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            boolean r10 = r1.equals(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
            if (r10 != 0) goto L7b
        L5a:
            r6 = r6 & r8
            if (r6 == 0) goto L62
            java.lang.String r6 = "appVersion"
            super.put(r6, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d java.lang.Throwable -> L86
        L62:
            java.lang.String r6 = "1.4.3"
            java.lang.String r7 = "parseVersion"
            java.lang.Object r7 = r11.get(r7)     // Catch: java.lang.Throwable -> L86
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L86
            if (r6 != 0) goto L77
            java.lang.String r6 = "parseVersion"
            java.lang.String r7 = "1.4.3"
            super.put(r6, r7)     // Catch: java.lang.Throwable -> L86
        L77:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L86
            return
        L79:
            r8 = r7
            goto L4e
        L7b:
            r6 = r7
            goto L5a
        L7d:
            r2 = move-exception
            java.lang.String r6 = "com.parse.ParseInstallation"
            java.lang.String r7 = "Cannot load package info; will not be saved to installation"
            com.parse.Parse.logW(r6, r7)     // Catch: java.lang.Throwable -> L86
            goto L62
        L86:
            r6 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L86
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.parse.ParseInstallation.updateVersionInfo():void");
    }

    private void updateDeviceInfo() {
        if (!has(INSTALLATION_ID_LOCATION)) {
            super.put(INSTALLATION_ID_LOCATION, getOrCreateCurrentInstallationId());
        }
        if (!"android".equals(get("deviceType"))) {
            super.put("deviceType", "android");
        }
    }

    PushType getPushType() {
        return PushType.fromString(super.getString("pushType"));
    }

    void setPushType(PushType pushType) {
        if (pushType != null) {
            super.put("pushType", pushType.toString());
        }
    }

    void removePushType() {
        super.remove("pushType");
    }

    String getDeviceToken() {
        return super.getString("deviceToken");
    }

    boolean isDeviceTokenStale() {
        return super.getLong("deviceTokenLastModified") != ManifestInfo.getLastModified();
    }

    void setDeviceTokenLastModified(long lastModified) {
        super.put("deviceTokenLastModified", Long.valueOf(lastModified));
    }

    void setDeviceToken(String deviceToken) {
        if (deviceToken != null && deviceToken.length() > 0) {
            super.put("deviceToken", deviceToken);
            super.put("deviceTokenLastModified", Long.valueOf(ManifestInfo.getLastModified()));
        }
    }

    void removeDeviceToken() {
        super.remove("deviceToken");
        super.remove("deviceTokenLastModified");
    }

    private static void maybeFlushToDisk(ParseInstallation installation) {
        boolean isCurrentInstallation;
        synchronized (installationLock) {
            isCurrentInstallation = installation == currentInstallation;
        }
        if (isCurrentInstallation) {
            installation.saveToDisk(Parse.applicationContext, STORAGE_LOCATION);
            installation.maybeUpdateInstallationIdOnDisk();
        }
    }

    static void clearCurrentInstallationFromMemory() {
        synchronized (installationLock) {
            currentInstallation = null;
        }
    }

    static void clearCurrentInstallationFromDisk(Context context) {
        synchronized (installationLock) {
            currentInstallation = null;
            installationId = null;
            ParseObject.deleteDiskObject(context, STORAGE_LOCATION);
            ParseObject.deleteDiskObject(context, INSTALLATION_ID_LOCATION);
        }
    }

    @Override // com.parse.ParseObject
    boolean needsDefaultACL() {
        return false;
    }
}
