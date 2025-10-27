package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
final class s0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f5730g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f5731h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zzb f5732i;

    s0(zzb zzbVar, LifecycleCallback lifecycleCallback, String str) {
        this.f5732i = zzbVar;
        this.f5730g = lifecycleCallback;
        this.f5731h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzb zzbVar = this.f5732i;
        if (zzbVar.f5883h > 0) {
            this.f5730g.f(zzbVar.f5884i != null ? zzbVar.f5884i.getBundle(this.f5731h) : null);
        }
        if (this.f5732i.f5883h >= 2) {
            this.f5730g.j();
        }
        if (this.f5732i.f5883h >= 3) {
            this.f5730g.h();
        }
        if (this.f5732i.f5883h >= 4) {
            this.f5730g.k();
        }
        if (this.f5732i.f5883h >= 5) {
            this.f5730g.g();
        }
    }
}
