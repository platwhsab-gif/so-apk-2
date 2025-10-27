package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzre extends zzej implements zzrc {
    zzre(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzrc
    public final void p0(zzqs zzqsVar, String str) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqsVar);
        parcelC.writeString(str);
        T(1, parcelC);
    }
}
