package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
final class i extends r {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f5700b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f5701c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(k kVar, zabf zabfVar, ConnectionResult connectionResult) {
        super(zabfVar);
        this.f5701c = kVar;
        this.f5700b = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.r
    public final void a() {
        this.f5701c.f5706i.k(this.f5700b);
    }
}
