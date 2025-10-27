package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzyd extends zzek implements zzyc {
    public zzyd() {
        super("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        String strB;
        IInterface iInterfaceW0;
        boolean zG;
        switch (i8) {
            case 2:
                strB = b();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 3:
                List listA = a();
                parcel2.writeNoException();
                parcel2.writeList(listA);
                return true;
            case 4:
                strB = f();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 5:
                iInterfaceW0 = W0();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceW0);
                return true;
            case 6:
                strB = d();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 7:
                strB = t();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 8:
                e();
                parcel2.writeNoException();
                return true;
            case 9:
                R(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 10:
                M(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 11:
                zG = G();
                parcel2.writeNoException();
                zzel.d(parcel2, zG);
                return true;
            case 12:
                zG = Y();
                parcel2.writeNoException();
                zzel.d(parcel2, zG);
                return true;
            case 13:
                Bundle extras = getExtras();
                parcel2.writeNoException();
                zzel.g(parcel2, extras);
                return true;
            case 14:
                a0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 15:
                iInterfaceW0 = b0();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceW0);
                return true;
            case 16:
                iInterfaceW0 = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceW0);
                return true;
            case 17:
            case 18:
            default:
                return false;
            case 19:
                iInterfaceW0 = h();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceW0);
                return true;
            case 20:
                iInterfaceW0 = N();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceW0);
                return true;
            case 21:
                iInterfaceW0 = c();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceW0);
                return true;
            case 22:
                V(IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
        }
    }
}
