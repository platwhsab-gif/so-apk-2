package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.IStatusCallback;

@KeepForSdk
/* loaded from: classes.dex */
public class StatusCallback extends IStatusCallback.Stub {

    /* renamed from: g, reason: collision with root package name */
    @KeepForSdk
    private final BaseImplementation.ResultHolder<Status> f5645g;

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    @KeepForSdk
    public void W2(Status status) {
        this.f5645g.a(status);
    }
}
