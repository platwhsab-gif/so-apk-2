package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzep extends zzej implements zzen {
    zzep(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void A6(int i8) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        T(6, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void D3(int[] iArr) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeIntArray(null);
        T(4, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void i1(byte[] bArr) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeByteArray(bArr);
        T(5, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void i2(IObjectWrapper iObjectWrapper, String str) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeString(str);
        T(2, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void j7(int i8) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        T(7, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void m4(IObjectWrapper iObjectWrapper, String str, String str2) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeString(str);
        parcelC.writeString(null);
        T(8, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzen
    public final void m6() throws RemoteException {
        T(3, C());
    }
}
