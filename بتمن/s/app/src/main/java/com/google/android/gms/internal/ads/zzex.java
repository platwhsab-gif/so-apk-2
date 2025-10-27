package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
public final class zzex implements zzgd {

    /* renamed from: a, reason: collision with root package name */
    private zzoz f9002a;

    public zzex(zzoz zzozVar) {
        this.f9002a = zzozVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final boolean a() {
        return this.f9002a == null;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final zzgd b() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final View c() {
        zzoz zzozVar = this.f9002a;
        if (zzozVar != null) {
            return zzozVar.T0();
        }
        return null;
    }
}
