package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzxo extends zzek implements zzxn {
    public zzxo() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzxn m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof zzxn ? (zzxn) iInterfaceQueryLocalInterface : new zzxp(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        IInterface iInterfaceR2;
        if (i8 == 1) {
            iInterfaceR2 = R2(parcel.readString());
        } else {
            if (i8 == 2) {
                boolean zK3 = K3(parcel.readString());
                parcel2.writeNoException();
                zzel.d(parcel2, zK3);
                return true;
            }
            if (i8 != 3) {
                return false;
            }
            iInterfaceR2 = N2(parcel.readString());
        }
        parcel2.writeNoException();
        zzel.b(parcel2, iInterfaceR2);
        return true;
    }
}
