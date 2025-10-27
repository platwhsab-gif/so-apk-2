package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzki extends zzek implements zzkh {
    public zzki() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i8) {
            case 1:
                C0();
                break;
            case 2:
                D0(parcel.readInt());
                break;
            case 3:
                j0();
                break;
            case 4:
                m0();
                break;
            case 5:
                h0();
                break;
            case 6:
                i();
                break;
            case 7:
                v0();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
