package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzrq extends zzej implements zzro {
    zzrq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzro
    public final void F0(String str) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        T(1, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzro
    public final void V0() throws RemoteException {
        T(2, C());
    }
}
