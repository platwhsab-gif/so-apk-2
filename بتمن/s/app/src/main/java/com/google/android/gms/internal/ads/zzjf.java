package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;

@zzadh
/* loaded from: classes.dex */
public final class zzjf extends zzki {

    /* renamed from: g, reason: collision with root package name */
    private final AdListener f9277g;

    public zzjf(AdListener adListener) {
        this.f9277g = adListener;
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void C0() {
        this.f9277g.f();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void D0(int i8) {
        this.f9277g.g(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void h0() {
        this.f9277g.m();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void i() {
        this.f9277g.i();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void j0() {
        this.f9277g.j();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void m0() {
        this.f9277g.k();
    }

    public final AdListener m7() {
        return this.f9277g;
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void v0() {
        this.f9277g.h();
    }
}
