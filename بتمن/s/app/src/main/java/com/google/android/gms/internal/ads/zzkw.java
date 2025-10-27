package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzkw extends zzej implements zzkv {
    zzkw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzkv
    public final IBinder F4(IObjectWrapper iObjectWrapper, zzjn zzjnVar, String str, zzxn zzxnVar, int i8, int i9) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjnVar);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxnVar);
        parcelC.writeInt(12451000);
        parcelC.writeInt(i9);
        Parcel parcelO = O(2, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        parcelO.recycle();
        return strongBinder;
    }
}
