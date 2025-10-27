package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzagv extends zzek implements zzagu {
    public zzagv() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 == 1) {
            String strX = x();
            parcel2.writeNoException();
            parcel2.writeString(strX);
        } else {
            if (i8 != 2) {
                return false;
            }
            int iO0 = o0();
            parcel2.writeNoException();
            parcel2.writeInt(iO0);
        }
        return true;
    }
}
