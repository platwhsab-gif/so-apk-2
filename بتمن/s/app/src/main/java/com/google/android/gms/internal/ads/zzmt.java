package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.VideoController;

/* loaded from: classes.dex */
public final class zzmt extends zzls {

    /* renamed from: g, reason: collision with root package name */
    private final VideoController.VideoLifecycleCallbacks f9421g;

    public zzmt(VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks) {
        this.f9421g = videoLifecycleCallbacks;
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void b5() {
        this.f9421g.e();
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void c2() {
        this.f9421g.c();
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void g1(boolean z8) {
        this.f9421g.b(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void n5() {
        this.f9421g.d();
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void s0() {
        this.f9421g.a();
    }
}
