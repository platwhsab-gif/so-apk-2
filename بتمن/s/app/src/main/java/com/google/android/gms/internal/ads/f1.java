package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class f1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzafa f6607g;

    f1(zzafa zzafaVar) {
        this.f6607g = zzafaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6607g.f7687h != null) {
            this.f6607g.f7687h.e();
            this.f6607g.f7687h = null;
        }
    }
}
