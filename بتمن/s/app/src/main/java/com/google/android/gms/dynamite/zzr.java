package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class zzr extends zza {
    zzr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper Z(IObjectWrapper iObjectWrapper, String str, int i8, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        parcelT.writeInt(i8);
        zzc.e(parcelT, iObjectWrapper2);
        Parcel parcelC = C(2, parcelT);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }

    public final IObjectWrapper c0(IObjectWrapper iObjectWrapper, String str, int i8, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        parcelT.writeInt(i8);
        zzc.e(parcelT, iObjectWrapper2);
        Parcel parcelC = C(3, parcelT);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }
}
