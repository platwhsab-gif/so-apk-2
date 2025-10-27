package com.parse;

import com.parse.ParseObject;

/* loaded from: classes.dex */
public abstract class GetCallback<T extends ParseObject> extends ParseCallback<T> {
    public abstract void done(T t, ParseException parseException);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.parse.ParseCallback
    public final void internalDone(T returnValue, ParseException e) {
        done(returnValue, e);
    }
}
