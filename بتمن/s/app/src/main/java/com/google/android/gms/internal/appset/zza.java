package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public class zza implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f10054g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10055h = "com.google.android.gms.appset.internal.IAppSetService";

    protected zza(IBinder iBinder, String str) {
        this.f10054g = iBinder;
    }

    protected final Parcel C() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f10055h);
        return parcelObtain;
    }

    protected final void O(int i8, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f10054g.transact(1, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10054g;
    }
}
