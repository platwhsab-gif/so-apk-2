package com.parse.internal;

/* loaded from: classes.dex */
public interface AsyncCallback {
    void onCancel();

    void onFailure(Throwable th);

    void onSuccess(Object obj);
}
