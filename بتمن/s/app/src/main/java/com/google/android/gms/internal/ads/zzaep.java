package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzaep extends zzej implements zzaen {
    zzaep(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final void j4(zzaef zzaefVar, zzaeq zzaeqVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzaefVar);
        zzel.b(parcelC, zzaeqVar);
        T(2, parcelC);
    }
}
