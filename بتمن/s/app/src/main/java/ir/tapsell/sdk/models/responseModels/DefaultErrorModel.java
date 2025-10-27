package ir.tapsell.sdk.models.responseModels;

import e3.c;

/* loaded from: classes.dex */
public class DefaultErrorModel {

    @c("error")
    String error;

    @c("message")
    String message;

    @c("path")
    String path;

    @c("status")
    int status;

    @c("timestamp")
    double timestamp;

    public String getMessage() {
        return this.message;
    }
}
