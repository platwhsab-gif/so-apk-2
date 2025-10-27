package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
final class t0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f5734g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f5735h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zzd f5736i;

    t0(zzd zzdVar, LifecycleCallback lifecycleCallback, String str) {
        this.f5736i = zzdVar;
        this.f5734g = lifecycleCallback;
        this.f5735h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzd zzdVar = this.f5736i;
        if (zzdVar.f5887i0 > 0) {
            this.f5734g.f(zzdVar.f5888j0 != null ? zzdVar.f5888j0.getBundle(this.f5735h) : null);
        }
        if (this.f5736i.f5887i0 >= 2) {
            this.f5734g.j();
        }
        if (this.f5736i.f5887i0 >= 3) {
            this.f5734g.h();
        }
        if (this.f5736i.f5887i0 >= 4) {
            this.f5734g.k();
        }
        if (this.f5736i.f5887i0 >= 5) {
            this.f5734g.g();
        }
    }
}
