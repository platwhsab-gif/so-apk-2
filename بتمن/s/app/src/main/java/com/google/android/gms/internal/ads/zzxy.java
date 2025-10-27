package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzxy extends zzej implements zzxw {
    zzxy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final int Z5() throws RemoteException {
        Parcel parcelO = O(1, C());
        int i8 = parcelO.readInt();
        parcelO.recycle();
        return i8;
    }
}
