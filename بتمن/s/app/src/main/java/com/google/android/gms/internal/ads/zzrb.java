package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzrb extends zzej implements zzqz {
    zzrb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzqz
    public final void A4(zzqo zzqoVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqoVar);
        T(1, parcelC);
    }
}
