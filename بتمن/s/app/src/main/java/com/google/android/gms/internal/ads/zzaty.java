package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzaty extends zzej implements zzatx {
    zzaty(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    @Override // com.google.android.gms.internal.ads.zzatx
    public final zzatv E2(zzatt zzattVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzattVar);
        Parcel parcelO = O(1, parcelC);
        zzatv zzatvVar = (zzatv) zzel.a(parcelO, zzatv.CREATOR);
        parcelO.recycle();
        return zzatvVar;
    }
}
