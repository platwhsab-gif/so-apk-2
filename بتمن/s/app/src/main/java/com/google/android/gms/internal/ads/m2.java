package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class m2 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzajx f6889g;

    m2(zzajx zzajxVar) {
        this.f6889g = zzajxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6889g.f8023b = Thread.currentThread();
        this.f6889g.h();
    }
}
