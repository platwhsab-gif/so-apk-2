package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class r1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaji f7063g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzagr f7064h;

    r1(zzagr zzagrVar, zzaji zzajiVar) {
        this.f7064h = zzagrVar;
        this.f7063g = zzajiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7064h.i6(new zzajh(this.f7063g, null, null, null, null, null, null, null));
    }
}
