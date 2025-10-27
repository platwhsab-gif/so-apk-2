package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class i implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzajh f6716g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzabo f6717h;

    i(zzabo zzaboVar, zzajh zzajhVar) {
        this.f6717h = zzaboVar;
        this.f6716g = zzajhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6717h.f7485d.i6(this.f6716g);
    }
}
