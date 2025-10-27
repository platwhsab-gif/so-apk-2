package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzli extends zzej implements zzlg {
    zzli(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
    }

    @Override // com.google.android.gms.internal.ads.zzlg
    public final long getValue() throws RemoteException {
        Parcel parcelO = O(1, C());
        long j8 = parcelO.readLong();
        parcelO.recycle();
        return j8;
    }
}
