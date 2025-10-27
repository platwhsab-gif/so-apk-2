package com.parse;

import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ParseFile {
    private String contentType;
    private Set<Task<?>.TaskCompletionSource> currentTasks;
    byte[] data;
    private boolean dirty;
    private String name;
    private ParseAWSRequest request;
    final TaskQueue taskQueue;
    private String url;

    static File getCacheDir() {
        return Parse.getParseCacheDir("files");
    }

    static File getFilesDir() {
        return Parse.getParseFilesDir("files");
    }

    static void clearCache() {
        File[] arr$ = getCacheDir().listFiles();
        for (File file : arr$) {
            file.delete();
        }
    }

    public ParseFile(String name, byte[] data, String contentType) {
        this.dirty = false;
        this.name = null;
        this.url = null;
        this.contentType = null;
        this.taskQueue = new TaskQueue();
        this.currentTasks = Collections.synchronizedSet(new HashSet());
        if (data.length > Parse.maxParseFileSize) {
            throw new IllegalArgumentException(String.format("ParseFile must be less than %d bytes", Integer.valueOf(Parse.maxParseFileSize)));
        }
        this.name = name;
        this.data = data;
        this.contentType = contentType;
        this.dirty = true;
    }

    public ParseFile(byte[] data) {
        this(null, data, null);
    }

    public ParseFile(String name, byte[] data) {
        this(name, data, null);
    }

    public ParseFile(byte[] data, String contentType) {
        this(null, data, contentType);
    }

    ParseFile(String name, String url) {
        this.dirty = false;
        this.name = null;
        this.url = null;
        this.contentType = null;
        this.taskQueue = new TaskQueue();
        this.currentTasks = Collections.synchronizedSet(new HashSet());
        this.name = name;
        this.url = url;
    }

    private String getFilename() {
        return this.name;
    }

    File getCacheFile() {
        String filename = getFilename();
        if (filename != null) {
            return new File(getCacheDir(), filename);
        }
        return null;
    }

    File getFilesFile() {
        String filename = getFilename();
        if (filename != null) {
            return new File(getFilesDir(), filename);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public boolean isDataAvailable() {
        return this.data != null || (isPinned() ? getFilesFile().exists() : getCacheFile().exists());
    }

    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getCachedData() {
        if (this.data != null) {
            return this.data;
        }
        try {
            File file = getCacheFile();
            if (file != null) {
                return ParseFileUtils.readFileToByteArray(file);
            }
        } catch (IOException e) {
        }
        try {
            File file2 = getFilesFile();
            if (file2 != null) {
                return ParseFileUtils.readFileToByteArray(file2);
            }
        } catch (IOException e2) {
        }
        return null;
    }

    boolean isPinned() {
        File file = getFilesFile();
        return file != null && file.exists();
    }

    void pin() throws Exception {
        setPinned(true);
    }

    void unpin() throws Exception {
        setPinned(false);
    }

    void pinInBackground() {
        pinInBackground(null);
    }

    void unpinInBackground() {
        unpinInBackground(null);
    }

    void pinInBackground(ParseCallback<Void> callback) {
        setPinnedInBackground(true, callback);
    }

    void unpinInBackground(ParseCallback<Void> callback) {
        setPinnedInBackground(false, callback);
    }

    private void setPinned(boolean pinned) throws Exception {
        Parse.waitForTask(setPinnedAsync(pinned));
    }

    private void setPinnedInBackground(boolean pinned, ParseCallback<Void> callback) {
        Parse.callbackOnMainThreadAsync(setPinnedAsync(pinned), callback);
    }

    private Task<Void> setPinnedAsync(final boolean pinned) {
        return this.taskQueue.enqueue(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseFile.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return task;
            }
        }).continueWith(new Continuation<Void, Void>() { // from class: com.parse.ParseFile.1
            @Override // com.parse.Continuation
            public Void then(Task<Void> task) throws Exception {
                File src;
                File dest;
                if ((!pinned || !ParseFile.this.isPinned()) && (pinned || ParseFile.this.isPinned())) {
                    if (pinned) {
                        src = ParseFile.this.getCacheFile();
                        dest = ParseFile.this.getFilesFile();
                    } else {
                        src = ParseFile.this.getFilesFile();
                        dest = ParseFile.this.getCacheFile();
                    }
                    if (dest == null) {
                        throw new IllegalStateException("Unable to pin file before saving");
                    }
                    if (dest.exists()) {
                        ParseFileUtils.deleteQuietly(dest);
                    }
                    if (pinned && ParseFile.this.data != null) {
                        ParseFileUtils.writeByteArrayToFile(dest, ParseFile.this.data);
                        if (src.exists()) {
                            ParseFileUtils.deleteQuietly(src);
                        }
                    } else {
                        if (src == null || !src.exists()) {
                            throw new IllegalStateException("Unable to pin file before retrieving");
                        }
                        ParseFileUtils.moveFile(src, dest);
                    }
                }
                return null;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ParseCommand constructFileUploadCommand(String sessionToken) {
        ParseCommand currentCommand = new ParseCommand("upload_file", sessionToken);
        currentCommand.enableRetrying();
        if (this.name != null) {
            currentCommand.put("name", this.name);
        }
        return currentCommand;
    }

    private void prepareFileUploadPost(JSONObject result, ProgressCallback progressCallback) {
        String mimeType = null;
        try {
            this.name = result.getString("name");
            this.url = result.getString("url");
            JSONObject postParams = result.getJSONObject("post_params");
            if (this.contentType != null) {
                mimeType = this.contentType;
            } else if (this.name.lastIndexOf(".") != -1) {
                String extension = this.name.substring(this.name.lastIndexOf(".") + 1);
                mimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
            }
            if (mimeType == null) {
                mimeType = "application/octet-stream";
            }
            try {
                String url = result.getString("post_url");
                this.request = new ParseAWSRequest(1, url);
                this.request.setProgressCallback(progressCallback);
                this.request.setMimeType(mimeType);
                this.request.setPostParams(postParams);
                this.request.setData(getCachedData());
            } catch (JSONException e) {
                throw new RuntimeException(e.getMessage());
            }
        } catch (JSONException e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> handleFileUploadResultAsync(JSONObject result, ProgressCallback progressCallback) {
        if (this.request == null) {
            prepareFileUploadPost(result, progressCallback);
        }
        return this.request.executeAsync().makeVoid();
    }

    public void save() throws Exception {
        save(null);
    }

    private void save(ProgressCallback progressCallback) throws Exception {
        Parse.waitForTask(saveAsync(progressCallback));
    }

    Task<Void> saveAsync(final ProgressCallback progressCallback, Task<Void> toAwait) {
        if (!isDirty()) {
            return Task.forResult(null);
        }
        final Task<Void>.TaskCompletionSource tcs = Task.create();
        this.currentTasks.add(tcs);
        toAwait.continueWith(new Continuation<Void, Void>() { // from class: com.parse.ParseFile.3
            @Override // com.parse.Continuation
            public Void then(Task<Void> task) throws Exception {
                if (!ParseFile.this.isDirty()) {
                    tcs.trySetResult(null);
                } else {
                    final String sessionToken = ParseUser.getCurrentSessionToken();
                    Task.call(new Callable<ParseCommand>() { // from class: com.parse.ParseFile.3.5
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public ParseCommand call() throws Exception {
                            final ParseCommand command = ParseFile.this.constructFileUploadCommand(sessionToken);
                            tcs.getTask().continueWith(new Continuation<Void, Void>() { // from class: com.parse.ParseFile.3.5.1
                                @Override // com.parse.Continuation
                                public Void then(Task<Void> task2) throws Exception {
                                    if (task2.isCancelled()) {
                                        command.cancel();
                                        return null;
                                    }
                                    return null;
                                }
                            });
                            return command;
                        }
                    }).onSuccessTask(new Continuation<ParseCommand, Task<Object>>() { // from class: com.parse.ParseFile.3.4
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Object> then(Task<ParseCommand> task2) throws Exception {
                            return task2.getResult().executeAsync();
                        }
                    }).onSuccessTask(new Continuation<Object, Task<Void>>() { // from class: com.parse.ParseFile.3.3
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Object> task2) throws Exception {
                            return ParseFile.this.handleFileUploadResultAsync((JSONObject) task2.getResult(), progressCallback);
                        }
                    }).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseFile.3.2
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<Void> then(Task<Void> task2) throws Exception {
                            if (!task2.isFaulted()) {
                                try {
                                    ParseFileUtils.writeByteArrayToFile(ParseFile.this.getCacheFile(), ParseFile.this.data);
                                } catch (IOException e) {
                                }
                                ParseFile.this.dirty = false;
                            }
                            return task2;
                        }
                    }).continueWith(new Continuation<Void, Void>() { // from class: com.parse.ParseFile.3.1
                        @Override // com.parse.Continuation
                        public Void then(Task<Void> task2) throws Exception {
                            ParseFile.this.currentTasks.remove(tcs);
                            if (task2.isCancelled()) {
                                tcs.trySetCancelled();
                                return null;
                            }
                            if (task2.isFaulted()) {
                                tcs.trySetError(task2.getError());
                                return null;
                            }
                            tcs.trySetResult(task2.getResult());
                            return null;
                        }
                    });
                }
                return null;
            }
        });
        return tcs.getTask();
    }

    Task<Void> saveAsync(final ProgressCallback progressCallback) {
        return this.taskQueue.enqueue(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseFile.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return ParseFile.this.saveAsync(progressCallback, task);
            }
        });
    }

    public synchronized void saveInBackground(SaveCallback saveCallback, ProgressCallback progressCallback) {
        Parse.callbackOnMainThreadAsync(saveAsync(progressCallback), saveCallback);
    }

    public void saveInBackground(SaveCallback callback) {
        saveInBackground(callback, null);
    }

    public void saveInBackground() {
        saveInBackground(null);
    }

    public byte[] getData() throws ParseException {
        return (byte[]) Parse.waitForTask(getDataAsync(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<byte[]> getDataAsync(final ProgressCallback progressCallback, Task<Void> toAwait) {
        if (this.data != null) {
            return Task.forResult(this.data);
        }
        final Task<?>.TaskCompletionSource taskCompletionSourceCreate = Task.create();
        this.currentTasks.add(taskCompletionSourceCreate);
        toAwait.continueWith(new Continuation<Void, byte[]>() { // from class: com.parse.ParseFile.6
            @Override // com.parse.Continuation
            public byte[] then(Task<Void> task) throws Exception {
                return ParseFile.this.getCachedData();
            }
        }, Task.BACKGROUND_EXECUTOR).continueWith(new Continuation<byte[], Void>() { // from class: com.parse.ParseFile.5
            @Override // com.parse.Continuation
            public Void then(Task<byte[]> task) throws Exception {
                byte[] result = task.getResult();
                if (result != null) {
                    taskCompletionSourceCreate.trySetResult(result);
                } else {
                    ParseAWSRequest request = new ParseAWSRequest(ParseFile.this.url);
                    request.executeAsync(progressCallback).continueWithTask(new Continuation<byte[], Task<byte[]>>() { // from class: com.parse.ParseFile.5.2
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.parse.Continuation
                        public Task<byte[]> then(Task<byte[]> task2) throws Exception {
                            if (task2.isFaulted() && (task2.getError() instanceof IllegalStateException)) {
                                return Task.forError(new ParseException(100, task2.getError().getMessage()));
                            }
                            if (taskCompletionSourceCreate.getTask().isCancelled()) {
                                return taskCompletionSourceCreate.getTask();
                            }
                            ParseFile.this.data = task2.getResult();
                            if (ParseFile.this.data != null) {
                                ParseFileUtils.writeByteArrayToFile(ParseFile.this.getCacheFile(), ParseFile.this.data);
                                return task2;
                            }
                            return task2;
                        }
                    }).continueWith(new Continuation<byte[], Void>() { // from class: com.parse.ParseFile.5.1
                        @Override // com.parse.Continuation
                        public Void then(Task<byte[]> task2) throws Exception {
                            ParseFile.this.currentTasks.remove(taskCompletionSourceCreate);
                            if (task2.isCancelled()) {
                                taskCompletionSourceCreate.trySetCancelled();
                                return null;
                            }
                            if (task2.isFaulted()) {
                                taskCompletionSourceCreate.trySetError(task2.getError());
                                return null;
                            }
                            taskCompletionSourceCreate.trySetResult(task2.getResult());
                            return null;
                        }
                    });
                }
                return null;
            }
        });
        return taskCompletionSourceCreate.getTask();
    }

    Task<byte[]> getDataAsync(final ProgressCallback progressCallback) {
        return this.taskQueue.enqueue(new Continuation<Void, Task<byte[]>>() { // from class: com.parse.ParseFile.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<byte[]> then(Task<Void> task) throws Exception {
                return ParseFile.this.getDataAsync(progressCallback, task);
            }
        });
    }

    public void getDataInBackground(GetDataCallback dataCallback, ProgressCallback progressCallback) {
        Parse.callbackOnMainThreadAsync(getDataAsync(progressCallback), dataCallback);
    }

    public void getDataInBackground(GetDataCallback dataCallback) {
        getDataInBackground(dataCallback, null);
    }

    public void cancel() {
        Set<Task<?>.TaskCompletionSource> tasks = new HashSet<>(this.currentTasks);
        for (Task<?>.TaskCompletionSource tcs : tasks) {
            tcs.trySetCancelled();
        }
        this.currentTasks.removeAll(tasks);
    }
}
