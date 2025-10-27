package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzap extends zza implements zzao {
    zzap(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void E5(boolean z8) throws RemoteException {
        Parcel parcelC = C();
        zzc.c(parcelC, z8);
        O(12, parcelC);
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void X5(zzbf zzbfVar) throws RemoteException {
        Parcel parcelC = C();
        zzc.b(parcelC, zzbfVar);
        O(59, parcelC);
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void g4(zzo zzoVar) throws RemoteException {
        Parcel parcelC = C();
        zzc.b(parcelC, zzoVar);
        O(75, parcelC);
    }
}
