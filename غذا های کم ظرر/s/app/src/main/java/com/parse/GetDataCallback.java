package com.parse;

/* loaded from: classes.dex */
public abstract class GetDataCallback extends ParseCallback<byte[]> {
    public abstract void done(byte[] bArr, ParseException parseException);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.parse.ParseCallback
    public final void internalDone(byte[] returnValue, ParseException e) {
        done(returnValue, e);
    }
}
