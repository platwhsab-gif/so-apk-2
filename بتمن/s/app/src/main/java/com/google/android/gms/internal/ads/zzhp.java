package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzhp extends zzej implements zzho {
    zzhp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    @Override // com.google.android.gms.internal.ads.zzho
    public final zzhi G5(zzhl zzhlVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzhlVar);
        Parcel parcelO = O(1, parcelC);
        zzhi zzhiVar = (zzhi) zzel.a(parcelO, zzhi.CREATOR);
        parcelO.recycle();
        return zzhiVar;
    }
}
