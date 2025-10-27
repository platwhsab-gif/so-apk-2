package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzaqe extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    final zzapw f8270d;

    /* renamed from: e, reason: collision with root package name */
    final zzaqh f8271e;

    /* renamed from: f, reason: collision with root package name */
    private final String f8272f;

    zzaqe(zzapw zzapwVar, zzaqh zzaqhVar, String str) {
        this.f8270d = zzapwVar;
        this.f8271e = zzaqhVar;
        this.f8272f = str;
        zzbv.A().a(this);
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
        this.f8271e.b();
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        try {
            this.f8271e.h(this.f8272f);
        } finally {
            zzakk.f8052h.post(new r5(this));
        }
    }
}
