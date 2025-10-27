package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzya extends zzek implements zzxz {
    public zzya() {
        super("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        String strB;
        IInterface iInterfaceM;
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
                iInterfaceM = m();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 6:
                strB = d();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 7:
                double dO = o();
                parcel2.writeNoException();
                parcel2.writeDouble(dO);
                return true;
            case 8:
                strB = u();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 9:
                strB = k();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 10:
                e();
                parcel2.writeNoException();
                return true;
            case 11:
                R(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 12:
                M(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 13:
                zG = G();
                parcel2.writeNoException();
                zzel.d(parcel2, zG);
                return true;
            case 14:
                zG = Y();
                parcel2.writeNoException();
                zzel.d(parcel2, zG);
                return true;
            case 15:
                Bundle extras = getExtras();
                parcel2.writeNoException();
                zzel.g(parcel2, extras);
                return true;
            case 16:
                a0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 17:
                iInterfaceM = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 18:
                iInterfaceM = b0();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 19:
                iInterfaceM = h();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 20:
                iInterfaceM = N();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 21:
                iInterfaceM = c();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 22:
                V(IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
