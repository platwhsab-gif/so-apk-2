package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzqb extends zzek implements zzqa {
    public zzqb() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i8) {
            case 1:
                p3(parcel.readString(), IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 2:
                IObjectWrapper iObjectWrapperH3 = H3(parcel.readString());
                parcel2.writeNoException();
                zzel.b(parcel2, iObjectWrapperH3);
                return true;
            case 3:
                G0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 4:
                destroy();
                break;
            case 5:
                I6(IObjectWrapper.Stub.O(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 6:
                R0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
