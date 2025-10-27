package com.parse;

/* loaded from: classes.dex */
public abstract class RefreshCallback extends ParseCallback<ParseObject> {
    public abstract void done(ParseObject parseObject, ParseException parseException);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.parse.ParseCallback
    public final void internalDone(ParseObject returnValue, ParseException e) {
        done(returnValue, e);
    }
}
