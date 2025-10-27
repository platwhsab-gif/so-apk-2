package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class zzq extends zza {
    zzq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int Z() throws RemoteException {
        Parcel parcelC = C(6, T());
        int i8 = parcelC.readInt();
        parcelC.recycle();
        return i8;
    }

    public final int c0(IObjectWrapper iObjectWrapper, String str, boolean z8) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        zzc.b(parcelT, z8);
        Parcel parcelC = C(3, parcelT);
        int i8 = parcelC.readInt();
        parcelC.recycle();
        return i8;
    }

    public final int g0(IObjectWrapper iObjectWrapper, String str, boolean z8) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        zzc.b(parcelT, z8);
        Parcel parcelC = C(5, parcelT);
        int i8 = parcelC.readInt();
        parcelC.recycle();
        return i8;
    }

    public final IObjectWrapper k0(IObjectWrapper iObjectWrapper, String str, int i8) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        parcelT.writeInt(i8);
        Parcel parcelC = C(2, parcelT);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }

    public final IObjectWrapper r0(IObjectWrapper iObjectWrapper, String str, int i8, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        parcelT.writeInt(i8);
        zzc.e(parcelT, iObjectWrapper2);
        Parcel parcelC = C(8, parcelT);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }

    public final IObjectWrapper t0(IObjectWrapper iObjectWrapper, String str, int i8) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        parcelT.writeInt(i8);
        Parcel parcelC = C(4, parcelT);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }

    public final IObjectWrapper u0(IObjectWrapper iObjectWrapper, String str, boolean z8, long j8) throws RemoteException {
        Parcel parcelT = T();
        zzc.e(parcelT, iObjectWrapper);
        parcelT.writeString(str);
        zzc.b(parcelT, z8);
        parcelT.writeLong(j8);
        Parcel parcelC = C(7, parcelT);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }
}
