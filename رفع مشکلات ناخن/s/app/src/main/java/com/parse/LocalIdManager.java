package com.parse;

import java.io.File;
import java.io.IOException;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class LocalIdManager {
    private static LocalIdManager defaultInstance;
    private File diskPath;
    private Random random;

    public static synchronized LocalIdManager getDefaultInstance() {
        if (defaultInstance == null) {
            defaultInstance = new LocalIdManager();
        }
        return defaultInstance;
    }

    private class MapEntry {
        String objectId;
        int retainCount;

        private MapEntry() {
        }
    }

    private LocalIdManager() {
        File parseDir = Parse.getParseDir();
        this.diskPath = new File(parseDir, "LocalId");
        this.diskPath.mkdirs();
        this.random = new Random();
    }

    private boolean isLocalId(String localId) {
        if (!localId.startsWith("local_")) {
            return false;
        }
        for (int i = 6; i < localId.length(); i++) {
            char c = localId.charAt(i);
            if ((c < '0' || c > '9') && (c < 'a' || c > 'f')) {
                return false;
            }
        }
        return true;
    }

    private synchronized MapEntry getMapEntry(String localId) {
        MapEntry entry;
        if (!isLocalId(localId)) {
            throw new IllegalStateException("Tried to get invalid local id: \"" + localId + "\".");
        }
        File file = new File(this.diskPath, localId);
        if (!file.exists()) {
            entry = new MapEntry();
        } else {
            JSONObject json = ParseObject.getDiskObject(file);
            entry = new MapEntry();
            entry.retainCount = json.optInt("retainCount", 0);
            entry.objectId = json.optString("objectId", null);
        }
        return entry;
    }

    private synchronized void putMapEntry(String localId, MapEntry entry) {
        if (!isLocalId(localId)) {
            throw new IllegalStateException("Tried to get invalid local id: \"" + localId + "\".");
        }
        JSONObject json = new JSONObject();
        try {
            json.put("retainCount", entry.retainCount);
            if (entry.objectId != null) {
                json.put("objectId", entry.objectId);
            }
            File file = new File(this.diskPath, localId);
            if (!this.diskPath.exists()) {
                this.diskPath.mkdirs();
            }
            ParseObject.saveDiskObject(file, json);
        } catch (JSONException je) {
            throw new IllegalStateException("Error creating local id map entry.", je);
        }
    }

    private synchronized void removeMapEntry(String localId) {
        if (!isLocalId(localId)) {
            throw new IllegalStateException("Tried to get invalid local id: \"" + localId + "\".");
        }
        File file = new File(this.diskPath, localId);
        file.delete();
    }

    synchronized String createLocalId() {
        String localId;
        long localIdNumber = this.random.nextLong();
        localId = "local_" + Long.toHexString(localIdNumber);
        if (!isLocalId(localId)) {
            throw new IllegalStateException("Generated an invalid local id: \"" + localId + "\". This should never happen. Contact us at https://parse.com/help");
        }
        return localId;
    }

    synchronized void retainLocalIdOnDisk(String localId) {
        MapEntry entry = getMapEntry(localId);
        entry.retainCount++;
        putMapEntry(localId, entry);
    }

    synchronized void releaseLocalIdOnDisk(String localId) {
        MapEntry entry = getMapEntry(localId);
        entry.retainCount--;
        if (entry.retainCount > 0) {
            putMapEntry(localId, entry);
        } else {
            removeMapEntry(localId);
        }
    }

    synchronized String getObjectId(String localId) {
        MapEntry entry;
        entry = getMapEntry(localId);
        return entry.objectId;
    }

    synchronized void setObjectId(String localId, String objectId) {
        MapEntry entry = getMapEntry(localId);
        if (entry.retainCount > 0) {
            if (entry.objectId != null) {
                throw new IllegalStateException("Tried to set an objectId for a localId that already has one.");
            }
            entry.objectId = objectId;
            putMapEntry(localId, entry);
        }
    }

    synchronized boolean clear() throws IOException {
        boolean z = false;
        synchronized (this) {
            String[] files = this.diskPath.list();
            if (files != null && files.length != 0) {
                for (String fileName : files) {
                    File file = new File(this.diskPath, fileName);
                    if (!file.delete()) {
                        throw new IOException("Unable to delete file " + fileName + " in localId cache.");
                    }
                }
                z = true;
            }
        }
        return z;
    }
}
