package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class k5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ boolean f6809g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzapi f6810h;

    k5(zzapi zzapiVar, boolean z8) {
        this.f6810h = zzapiVar;
        this.f6809g = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6810h.s("windowVisibilityChanged", "isVisible", String.valueOf(this.f6809g));
    }
}
