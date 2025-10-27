package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzkr extends zzej implements zzkq {
    zzkr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzkq
    public final IBinder O6(IObjectWrapper iObjectWrapper, String str, zzxn zzxnVar, int i8) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxnVar);
        parcelC.writeInt(12451000);
        Parcel parcelO = O(1, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        parcelO.recycle();
        return strongBinder;
    }
}
