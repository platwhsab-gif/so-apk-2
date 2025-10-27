package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzqc extends zzej implements zzqa {
    @Override // com.google.android.gms.internal.ads.zzqa
    public final void G0(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(3, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final IObjectWrapper H3(String str) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        Parcel parcelO = O(2, parcelC);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void I6(IObjectWrapper iObjectWrapper, int i8) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeInt(i8);
        T(5, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void R0(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(6, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void p3(String str, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        zzel.b(parcelC, iObjectWrapper);
        T(1, parcelC);
    }
}
