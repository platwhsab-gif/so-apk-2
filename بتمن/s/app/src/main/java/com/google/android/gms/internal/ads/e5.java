package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class e5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaov f6590g;

    e5(zzaov zzaovVar) {
        this.f6590g = zzaovVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6590g.f8187w != null) {
            this.f6590g.f8187w.c();
            this.f6590g.f8187w.g();
        }
    }
}
