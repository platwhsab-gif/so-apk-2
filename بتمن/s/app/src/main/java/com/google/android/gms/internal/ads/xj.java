package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class xj implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7357g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzuw f7358h;

    xj(zzuw zzuwVar, String str) {
        this.f7358h = zzuwVar;
        this.f7357g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7358h.f9856g.loadData(this.f7357g, "text/html", "UTF-8");
    }
}
