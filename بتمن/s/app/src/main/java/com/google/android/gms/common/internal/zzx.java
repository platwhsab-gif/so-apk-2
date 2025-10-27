package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* loaded from: classes.dex */
public final class zzx extends zza implements zzz {
    zzx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.zzz
    public final IObjectWrapper P() throws RemoteException {
        Parcel parcelC = C(1, T());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.common.internal.zzz
    public final int v() throws RemoteException {
        Parcel parcelC = C(2, T());
        int i8 = parcelC.readInt();
        parcelC.recycle();
        return i8;
    }
}
