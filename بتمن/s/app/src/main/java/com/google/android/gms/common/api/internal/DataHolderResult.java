package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class DataHolderResult implements Result, Releasable {

    /* renamed from: g, reason: collision with root package name */
    @KeepForSdk
    protected final Status f5596g;

    /* renamed from: h, reason: collision with root package name */
    @KeepForSdk
    protected final DataHolder f5597h;

    @Override // com.google.android.gms.common.api.Releasable
    @KeepForSdk
    public void a() {
        DataHolder dataHolder = this.f5597h;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // com.google.android.gms.common.api.Result
    @KeepForSdk
    public Status l() {
        return this.f5596g;
    }
}
