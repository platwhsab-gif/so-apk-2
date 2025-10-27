package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzrh extends zzej implements zzrf {
    zzrh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    public final void O3(zzqs zzqsVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqsVar);
        T(1, parcelC);
    }
}
