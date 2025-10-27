package com.google.android.gms.internal.gcm;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public class zzd implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f10127g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10128h;

    protected zzd(IBinder iBinder, String str) {
        this.f10127g = iBinder;
        this.f10128h = str;
    }

    protected final Parcel C() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f10128h);
        return parcelObtain;
    }

    protected final void O(int i8, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f10127g.transact(2, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f10127g;
    }
}
