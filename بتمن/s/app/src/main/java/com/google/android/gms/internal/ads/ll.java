package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class ll implements com.google.android.gms.ads.internal.overlay.zzn {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzzv f6882g;

    ll(zzzv zzzvVar) {
        this.f6882g = zzzvVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void i3() {
        zzane.f("Opening AdMobCustomTabsAdapter overlay.");
        this.f6882g.f10040b.v(this.f6882g);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onPause() {
        zzane.f("AdMobCustomTabsAdapter overlay is paused.");
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onResume() {
        zzane.f("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void y5() {
        zzane.f("AdMobCustomTabsAdapter overlay is closed.");
        this.f6882g.f10040b.q(this.f6882g);
    }
}
