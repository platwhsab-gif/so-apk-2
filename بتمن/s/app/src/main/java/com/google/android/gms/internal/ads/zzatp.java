package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzatp extends zzej implements zzatn {
    zzatp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.omid.IOmid");
    }

    @Override // com.google.android.gms.internal.ads.zzatn
    public final IObjectWrapper L3(String str, IObjectWrapper iObjectWrapper, String str2, String str3, String str4) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeString(str2);
        parcelC.writeString(str3);
        parcelC.writeString(str4);
        Parcel parcelO = O(3, parcelC);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzatn
    public final void O2(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(7, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzatn
    public final String T0() throws RemoteException {
        Parcel parcelO = O(6, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzatn
    public final boolean c3(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        Parcel parcelO = O(2, parcelC);
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzatn
    public final void l6(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(4, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzatn
    public final void n4(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.b(parcelC, iObjectWrapper2);
        T(5, parcelC);
    }
}
