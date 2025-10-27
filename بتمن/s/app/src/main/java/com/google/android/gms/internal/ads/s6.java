package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class s6 implements com.google.android.gms.ads.internal.overlay.zzn {

    /* renamed from: g, reason: collision with root package name */
    private zzaqw f7102g;

    /* renamed from: h, reason: collision with root package name */
    private com.google.android.gms.ads.internal.overlay.zzn f7103h;

    public s6(zzaqw zzaqwVar, com.google.android.gms.ads.internal.overlay.zzn zznVar) {
        this.f7102g = zzaqwVar;
        this.f7103h = zznVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void i3() {
        this.f7103h.i3();
        this.f7102g.S1();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onPause() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onResume() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void y5() {
        this.f7103h.y5();
        this.f7102g.N1();
    }
}
