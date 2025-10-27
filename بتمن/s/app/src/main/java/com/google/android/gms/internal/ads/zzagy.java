package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzagy extends zzej implements zzagx {
    zzagy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
    }

    @Override // com.google.android.gms.internal.ads.zzagx
    public final void M2(zzagu zzaguVar, String str) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzaguVar);
        parcelC.writeString(str);
        T(1, parcelC);
    }
}
