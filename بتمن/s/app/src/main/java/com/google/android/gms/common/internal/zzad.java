package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* loaded from: classes.dex */
public final class zzad extends zza implements zzaf {
    zzad(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzaf
    public final boolean N3(com.google.android.gms.common.zzs zzsVar, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelT = T();
        com.google.android.gms.internal.common.zzc.c(parcelT, zzsVar);
        com.google.android.gms.internal.common.zzc.e(parcelT, iObjectWrapper);
        Parcel parcelC = C(5, parcelT);
        boolean zF = com.google.android.gms.internal.common.zzc.f(parcelC);
        parcelC.recycle();
        return zF;
    }
}
