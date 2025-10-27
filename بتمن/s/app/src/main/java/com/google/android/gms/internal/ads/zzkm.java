package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzkm extends zzej implements zzkk {
    zzkm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final void o6(zzjj zzjjVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzjjVar);
        T(1, parcelC);
    }
}
