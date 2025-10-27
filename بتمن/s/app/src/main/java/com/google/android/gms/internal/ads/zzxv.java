package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzxv extends zzej implements zzxt {
    zzxv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void C0() throws RemoteException {
        T(2, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void D0(int i8) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        T(3, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void h0() throws RemoteException {
        T(5, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void i() throws RemoteException {
        T(1, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void j0() throws RemoteException {
        T(4, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void l(String str, String str2) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        parcelC.writeString(str2);
        T(9, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void m0() throws RemoteException {
        T(6, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void p0(zzqs zzqsVar, String str) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqsVar);
        parcelC.writeString(str);
        T(10, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void v0() throws RemoteException {
        T(8, C());
    }
}
