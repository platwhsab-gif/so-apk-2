package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzagw extends zzej implements zzagu {
    zzagw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzagu
    public final int o0() throws RemoteException {
        Parcel parcelO = O(2, C());
        int i8 = parcelO.readInt();
        parcelO.recycle();
        return i8;
    }

    @Override // com.google.android.gms.internal.ads.zzagu
    public final String x() throws RemoteException {
        Parcel parcelO = O(1, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }
}
