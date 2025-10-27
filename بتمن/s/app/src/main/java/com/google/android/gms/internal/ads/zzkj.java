package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzkj extends zzej implements zzkh {
    zzkj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void C0() throws RemoteException {
        T(1, C());
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void D0(int i8) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        T(2, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void h0() throws RemoteException {
        T(5, C());
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void i() throws RemoteException {
        T(6, C());
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void j0() throws RemoteException {
        T(3, C());
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void m0() throws RemoteException {
        T(4, C());
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void v0() throws RemoteException {
        T(7, C());
    }
}
