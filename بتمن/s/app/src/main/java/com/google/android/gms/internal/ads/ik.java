package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final /* synthetic */ class ik implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final zzuu f6747g;

    private ik(zzuu zzuuVar) {
        this.f6747g = zzuuVar;
    }

    static Runnable a(zzuu zzuuVar) {
        return new ik(zzuuVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6747g.destroy();
    }
}
