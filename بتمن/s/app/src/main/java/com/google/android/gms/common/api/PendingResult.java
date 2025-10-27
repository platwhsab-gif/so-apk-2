package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class PendingResult<R extends Result> {

    @KeepForSdk
    public interface StatusListener {
        @KeepForSdk
        void a(Status status);
    }

    @KeepForSdk
    public void b(StatusListener statusListener) {
        throw new UnsupportedOperationException();
    }

    public abstract void c();
}
