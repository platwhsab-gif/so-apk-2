package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzob extends zzek implements zzoa {
    public zzob() {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        String strP4;
        if (i8 == 1) {
            strP4 = P4();
        } else {
            if (i8 != 2) {
                if (i8 == 3) {
                    T3(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                } else if (i8 == 4) {
                    x2();
                } else {
                    if (i8 != 5) {
                        return false;
                    }
                    e();
                }
                parcel2.writeNoException();
                return true;
            }
            strP4 = o4();
        }
        parcel2.writeNoException();
        parcel2.writeString(strP4);
        return true;
    }
}
