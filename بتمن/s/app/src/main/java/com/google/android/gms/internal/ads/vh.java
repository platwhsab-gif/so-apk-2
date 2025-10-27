package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class vh implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7265g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ long f7266h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzr f7267i;

    vh(zzr zzrVar, String str, long j8) {
        this.f7267i = zzrVar;
        this.f7265g = str;
        this.f7266h = j8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7267i.f9793g.a(this.f7265g, this.f7266h);
        this.f7267i.f9793g.b(toString());
    }
}
