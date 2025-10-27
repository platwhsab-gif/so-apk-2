package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zam extends com.google.android.gms.internal.base.zaa {
    zam(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final IObjectWrapper c0(IObjectWrapper iObjectWrapper, zax zaxVar) throws RemoteException {
        Parcel parcelC = C();
        com.google.android.gms.internal.base.zac.d(parcelC, iObjectWrapper);
        com.google.android.gms.internal.base.zac.c(parcelC, zaxVar);
        Parcel parcelO = O(2, parcelC);
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }
}
