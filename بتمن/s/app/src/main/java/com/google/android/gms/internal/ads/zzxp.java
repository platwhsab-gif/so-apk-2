package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzxp extends zzej implements zzxn {
    zzxp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzxn
    public final boolean K3(String str) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        Parcel parcelO = O(2, parcelC);
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzxn
    public final zzxq R2(String str) throws RemoteException {
        zzxq zzxsVar;
        Parcel parcelC = C();
        parcelC.writeString(str);
        Parcel parcelO = O(1, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzxsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            zzxsVar = iInterfaceQueryLocalInterface instanceof zzxq ? (zzxq) iInterfaceQueryLocalInterface : new zzxs(strongBinder);
        }
        parcelO.recycle();
        return zzxsVar;
    }
}
