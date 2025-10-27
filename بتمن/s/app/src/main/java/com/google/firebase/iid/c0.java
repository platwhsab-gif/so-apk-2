package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class c0 implements b0 {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f10504g;

    c0(IBinder iBinder) {
        this.f10504g = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10504g;
    }

    @Override // com.google.firebase.iid.b0
    public final void e2(Message message) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
        parcelObtain.writeInt(1);
        message.writeToParcel(parcelObtain, 0);
        try {
            this.f10504g.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
