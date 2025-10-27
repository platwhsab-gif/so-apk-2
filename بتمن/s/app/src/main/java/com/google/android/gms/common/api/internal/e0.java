package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
final class e0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.signin.internal.zak f5690g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zact f5691h;

    e0(zact zactVar, com.google.android.gms.signin.internal.zak zakVar) {
        this.f5691h = zactVar;
        this.f5690g = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zact.k0(this.f5691h, this.f5690g);
    }
}
