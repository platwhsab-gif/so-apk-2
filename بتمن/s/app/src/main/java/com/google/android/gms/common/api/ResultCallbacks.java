package com.google.android.gms.common.api;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;

/* loaded from: classes.dex */
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    @Override // com.google.android.gms.common.api.ResultCallback
    @KeepForSdk
    public final void a(R r8) {
        Status statusL = r8.l();
        if (statusL.C()) {
            c(r8);
            return;
        }
        b(statusL);
        if (r8 instanceof Releasable) {
            try {
                ((Releasable) r8).a();
            } catch (RuntimeException e8) {
                Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(r8)), e8);
            }
        }
    }

    public abstract void b(Status status);

    public abstract void c(R r8);
}
