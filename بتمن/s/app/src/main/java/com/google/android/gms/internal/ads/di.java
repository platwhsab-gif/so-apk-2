package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class di extends zzki {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ ci f6568g;

    di(ci ciVar) {
        this.f6568g = ciVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void C0() throws RemoteException {
        this.f6568g.f6530a.add(new ei(this));
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void D0(int i8) throws RemoteException {
        this.f6568g.f6530a.add(new fi(this, i8));
        zzakb.l("Pooled interstitial failed to load.");
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void h0() throws RemoteException {
        this.f6568g.f6530a.add(new ii(this));
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void i() throws RemoteException {
        this.f6568g.f6530a.add(new li(this));
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void j0() throws RemoteException {
        this.f6568g.f6530a.add(new gi(this));
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void m0() throws RemoteException {
        this.f6568g.f6530a.add(new hi(this));
        zzakb.l("Pooled interstitial loaded.");
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void v0() throws RemoteException {
        this.f6568g.f6530a.add(new ki(this));
    }
}
