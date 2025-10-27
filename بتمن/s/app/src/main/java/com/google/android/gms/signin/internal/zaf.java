package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.IAccountAccessor;

/* loaded from: classes.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa {
    zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void c0(int i8) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        T(7, parcelC);
    }

    public final void g0(IAccountAccessor iAccountAccessor, int i8, boolean z8) throws RemoteException {
        Parcel parcelC = C();
        com.google.android.gms.internal.base.zac.d(parcelC, iAccountAccessor);
        parcelC.writeInt(i8);
        com.google.android.gms.internal.base.zac.b(parcelC, z8);
        T(9, parcelC);
    }

    public final void k0(zai zaiVar, zae zaeVar) throws RemoteException {
        Parcel parcelC = C();
        com.google.android.gms.internal.base.zac.c(parcelC, zaiVar);
        com.google.android.gms.internal.base.zac.d(parcelC, zaeVar);
        T(12, parcelC);
    }
}
