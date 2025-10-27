package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzof extends zzej implements zzod {
    zzof(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzod
    public final void J6(zzoa zzoaVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzoaVar);
        T(1, parcelC);
    }
}
