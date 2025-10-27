package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class yj implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7386g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzuw f7387h;

    yj(zzuw zzuwVar, String str) {
        this.f7387h = zzuwVar;
        this.f7386g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7387h.f9856g.loadData(this.f7386g, "text/html", "UTF-8");
    }
}
