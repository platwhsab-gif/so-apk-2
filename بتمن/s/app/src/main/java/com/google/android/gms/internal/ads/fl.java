package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class fl implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ t0.a f6630g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzyq f6631h;

    fl(zzyq zzyqVar, t0.a aVar) {
        this.f6631h = zzyqVar;
        this.f6630g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f6631h.f10033a.D0(zzzc.a(this.f6630g));
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
