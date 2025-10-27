package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final /* synthetic */ class ek implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final zzuu f6602g;

    private ek(zzuu zzuuVar) {
        this.f6602g = zzuuVar;
    }

    static Runnable a(zzuu zzuuVar) {
        return new ek(zzuuVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6602g.destroy();
    }
}
