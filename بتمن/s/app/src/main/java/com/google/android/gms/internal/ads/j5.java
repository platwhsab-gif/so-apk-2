package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class j5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzapi f6758g;

    j5(zzapi zzapiVar) {
        this.f6758g = zzapiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6758g.s("surfaceDestroyed", new String[0]);
    }
}
