package com.parse;

import android.os.AsyncTask;

/* loaded from: classes.dex */
abstract class BackgroundTask<T> extends AsyncTask<Void, Void, Void> {
    private ParseCallback<T> callback;
    private T result = null;
    private ParseException exception = null;

    public abstract T run() throws ParseException;

    BackgroundTask(ParseCallback<T> theCallback) {
        this.callback = theCallback;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... params) {
        try {
            this.result = run();
        } catch (ParseException e) {
            this.exception = e;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Void v) {
        if (this.callback != null) {
            this.callback.internalDone(this.result, this.exception);
        }
    }

    void executeInThisThread() {
        doInBackground(new Void[0]);
        onPostExecute((Void) null);
    }

    static int executeTask(BackgroundTask<?> task) {
        task.execute(new Void[0]);
        return 0;
    }
}
