package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class f6 implements com.google.android.gms.ads.internal.overlay.zzn {

    /* renamed from: g, reason: collision with root package name */
    private zzaqw f6614g;

    /* renamed from: h, reason: collision with root package name */
    private com.google.android.gms.ads.internal.overlay.zzn f6615h;

    public f6(zzaqw zzaqwVar, com.google.android.gms.ads.internal.overlay.zzn zznVar) {
        this.f6614g = zzaqwVar;
        this.f6615h = zznVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void i3() {
        this.f6615h.i3();
        this.f6614g.S1();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onPause() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onResume() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void y5() {
        this.f6615h.y5();
        this.f6614g.N1();
    }
}
