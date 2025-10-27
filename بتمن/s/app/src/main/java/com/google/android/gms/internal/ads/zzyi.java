package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzyi extends zzlp {

    /* renamed from: g, reason: collision with root package name */
    private final Object f10004g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private volatile zzlr f10005h;

    @Override // com.google.android.gms.internal.ads.zzlo
    public final zzlr A1() throws RemoteException {
        zzlr zzlrVar;
        synchronized (this.f10004g) {
            zzlrVar = this.f10005h;
        }
        return zzlrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final boolean I5() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void S() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void V2(boolean z8) throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final float Z3() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void b7(zzlr zzlrVar) throws RemoteException {
        synchronized (this.f10004g) {
            this.f10005h = zzlrVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final boolean j2() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final float l3() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void pause() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final int q() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final boolean t1() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final float u1() throws RemoteException {
        throw new RemoteException();
    }
}
