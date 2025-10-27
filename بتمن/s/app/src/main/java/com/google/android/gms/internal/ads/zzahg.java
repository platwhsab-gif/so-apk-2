package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzahg extends zzej implements zzahe {
    zzahg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void B() throws RemoteException {
        T(8, C());
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void E() throws RemoteException {
        T(6, C());
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void Q0() throws RemoteException {
        T(1, C());
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void U() throws RemoteException {
        T(4, C());
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void X() throws RemoteException {
        T(2, C());
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void e0(int i8) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        T(7, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void j3(zzagu zzaguVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzaguVar);
        T(5, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzahe
    public final void z() throws RemoteException {
        T(3, C());
    }
}
