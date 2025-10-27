package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzg extends zza implements zze {
    zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zze
    public final String i0() throws RemoteException {
        Parcel parcelO = O(1, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zze
    public final boolean r3(boolean z8) throws RemoteException {
        Parcel parcelC = C();
        zzc.a(parcelC, true);
        Parcel parcelO = O(2, parcelC);
        boolean zB = zzc.b(parcelO);
        parcelO.recycle();
        return zB;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zze
    public final boolean v() throws RemoteException {
        Parcel parcelO = O(6, C());
        boolean zB = zzc.b(parcelO);
        parcelO.recycle();
        return zB;
    }
}
