package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzrn extends zzej implements zzrl {
    zzrn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzrl
    public final void w4(zzrr zzrrVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzrrVar);
        T(1, parcelC);
    }
}
