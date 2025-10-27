package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzzi extends zzej implements zzzh {
    zzzi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzzh
    public final void P0(String str) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        T(3, parcelC);
    }
}
