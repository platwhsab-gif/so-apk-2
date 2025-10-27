package com.parse;

/* loaded from: classes.dex */
public abstract class FunctionCallback<T> extends ParseCallback<T> {
    public abstract void done(T t, ParseException parseException);

    @Override // com.parse.ParseCallback
    final void internalDone(T returnValue, ParseException e) {
        done(returnValue, e);
    }
}
