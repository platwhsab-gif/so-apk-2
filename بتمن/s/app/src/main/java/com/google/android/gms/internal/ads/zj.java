package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class zj implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7412g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzuw f7413h;

    zj(zzuw zzuwVar, String str) {
        this.f7413h = zzuwVar;
        this.f7412g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7413h.f9856g.loadUrl(this.f7412g);
    }
}
