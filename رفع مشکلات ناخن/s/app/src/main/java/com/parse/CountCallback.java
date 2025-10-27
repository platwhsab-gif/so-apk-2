package com.parse;

/* loaded from: classes.dex */
public abstract class CountCallback extends ParseCallback<Integer> {
    public abstract void done(int i, ParseException parseException);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.parse.ParseCallback
    public void internalDone(Integer returnValue, ParseException e) {
        if (e == null) {
            done(returnValue.intValue(), null);
        } else {
            done(-1, e);
        }
    }
}
