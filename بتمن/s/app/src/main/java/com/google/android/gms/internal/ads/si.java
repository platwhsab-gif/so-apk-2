package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class si extends zzahf {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ ci f7128g;

    si(ci ciVar) {
        this.f7128g = ciVar;
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void B() throws RemoteException {
        this.f7128g.f6530a.add(new aj(this));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void E() throws RemoteException {
        this.f7128g.f6530a.add(new yi(this));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void Q0() throws RemoteException {
        this.f7128g.f6530a.add(new ti(this));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void U() throws RemoteException {
        this.f7128g.f6530a.add(new wi(this));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void X() throws RemoteException {
        this.f7128g.f6530a.add(new ui(this));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void e0(int i8) throws RemoteException {
        this.f7128g.f6530a.add(new zi(this, i8));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void j3(zzagu zzaguVar) throws RemoteException {
        this.f7128g.f6530a.add(new xi(this, zzaguVar));
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void z() throws RemoteException {
        this.f7128g.f6530a.add(new vi(this));
    }
}
