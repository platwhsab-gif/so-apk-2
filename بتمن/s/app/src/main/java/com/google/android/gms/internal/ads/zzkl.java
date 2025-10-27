package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzkl extends zzek implements zzkk {
    public zzkl() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        String strG;
        if (i8 != 1) {
            if (i8 == 2) {
                strG = g();
            } else {
                if (i8 == 3) {
                    boolean zN = n();
                    parcel2.writeNoException();
                    zzel.d(parcel2, zN);
                    return true;
                }
                if (i8 == 4) {
                    strG = l0();
                } else {
                    if (i8 != 5) {
                        return false;
                    }
                    v3((zzjj) zzel.a(parcel, zzjj.CREATOR), parcel.readInt());
                }
            }
            parcel2.writeNoException();
            parcel2.writeString(strG);
            return true;
        }
        o6((zzjj) zzel.a(parcel, zzjj.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
