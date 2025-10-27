package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzlk extends zzek implements zzlj {
    public zzlk() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i8) {
            case 1:
                H0();
                break;
            case 2:
                T5(parcel.readFloat());
                break;
            case 3:
                j1(parcel.readString());
                break;
            case 4:
                H2(zzel.e(parcel));
                break;
            case 5:
                d1(IObjectWrapper.Stub.O(parcel.readStrongBinder()), parcel.readString());
                break;
            case 6:
                q4(parcel.readString(), IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 7:
                float fQ2 = Q2();
                parcel2.writeNoException();
                parcel2.writeFloat(fQ2);
                return true;
            case 8:
                boolean zJ3 = J3();
                parcel2.writeNoException();
                zzel.d(parcel2, zJ3);
                return true;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
