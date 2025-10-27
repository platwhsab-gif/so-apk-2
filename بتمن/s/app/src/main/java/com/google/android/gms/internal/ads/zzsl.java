package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzsl extends zzej implements zzsk {
    zzsl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    @Override // com.google.android.gms.internal.ads.zzsk
    public final ParcelFileDescriptor n2(zzsg zzsgVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzsgVar);
        Parcel parcelO = O(1, parcelC);
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzel.a(parcelO, ParcelFileDescriptor.CREATOR);
        parcelO.recycle();
        return parcelFileDescriptor;
    }
}
