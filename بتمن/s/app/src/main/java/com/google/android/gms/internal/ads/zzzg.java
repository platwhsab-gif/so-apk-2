package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzzg extends zzej implements zzzf {
    zzzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzzf
    public final void P0(String str) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        T(2, parcelC);
    }
}
