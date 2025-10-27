package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzpt extends zzek implements zzps {
    public zzpt() {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 == 2) {
            String strH1 = H1();
            parcel2.writeNoException();
            parcel2.writeString(strH1);
            return true;
        }
        if (i8 != 3) {
            return false;
        }
        List<zzpw> listF1 = F1();
        parcel2.writeNoException();
        parcel2.writeList(listF1);
        return true;
    }
}
