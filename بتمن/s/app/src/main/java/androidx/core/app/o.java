package androidx.core.app;

import android.app.RemoteInput;

/* loaded from: classes.dex */
public final class o {
    static RemoteInput a(o oVar) {
        throw null;
    }

    static RemoteInput[] b(o[] oVarArr) {
        if (oVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[oVarArr.length];
        for (int i8 = 0; i8 < oVarArr.length; i8++) {
            remoteInputArr[i8] = a(oVarArr[i8]);
        }
        return remoteInputArr;
    }
}
