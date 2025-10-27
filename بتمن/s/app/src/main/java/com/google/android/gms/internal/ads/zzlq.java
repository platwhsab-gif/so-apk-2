package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzlq extends zzej implements zzlo {
    zzlq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final zzlr A1() throws RemoteException {
        zzlr zzltVar;
        Parcel parcelO = O(11, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzltVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            zzltVar = iInterfaceQueryLocalInterface instanceof zzlr ? (zzlr) iInterfaceQueryLocalInterface : new zzlt(strongBinder);
        }
        parcelO.recycle();
        return zzltVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void b7(zzlr zzlrVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzlrVar);
        T(8, parcelC);
    }
}
