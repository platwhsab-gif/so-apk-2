package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzqy extends zzej implements zzqw {
    zzqy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzqw
    public final void R1(zzqk zzqkVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqkVar);
        T(1, parcelC);
    }
}
