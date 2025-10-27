package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final /* synthetic */ class h5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final zzapg f6681g;

    private h5(zzapg zzapgVar) {
        this.f6681g = zzapgVar;
    }

    static Runnable a(zzapg zzapgVar) {
        return new h5(zzapgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6681g.e();
    }
}
