package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class b1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaji f6475g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzafa f6476h;

    b1(zzafa zzafaVar, zzaji zzajiVar) {
        this.f6476h = zzafaVar;
        this.f6475g = zzajiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6476h.f7683d.h6(this.f6475g);
        if (this.f6476h.f7687h != null) {
            this.f6476h.f7687h.e();
            this.f6476h.f7687h = null;
        }
    }
}
