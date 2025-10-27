package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzlc extends zzej implements zzla {
    zzlc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void l(String str, String str2) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        parcelC.writeString(str2);
        T(1, parcelC);
    }
}
