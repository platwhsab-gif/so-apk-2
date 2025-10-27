package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzaie extends zzej implements zzaic {
    zzaie(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void A3(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(1, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void B0(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(3, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void C6(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(5, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void I4(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(4, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void J(Bundle bundle) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, bundle);
        T(12, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void P3(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(11, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void T6(IObjectWrapper iObjectWrapper, zzaig zzaigVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzaigVar);
        T(7, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void a6(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(6, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void f2(IObjectWrapper iObjectWrapper, int i8) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeInt(i8);
        T(9, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void p1(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(10, parcelC);
    }
}
