package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzql extends zzek implements zzqk {
    public zzql() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        IInterface iInterfaceR;
        String strB;
        switch (i8) {
            case 2:
                iInterfaceR = r();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 3:
                strB = b();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 4:
                List listA = a();
                parcel2.writeNoException();
                parcel2.writeList(listA);
                return true;
            case 5:
                strB = f();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 6:
                iInterfaceR = m();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 7:
                strB = d();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 8:
                double dO = o();
                parcel2.writeNoException();
                parcel2.writeDouble(dO);
                return true;
            case 9:
                strB = u();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 10:
                strB = k();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 11:
                Bundle extras = getExtras();
                parcel2.writeNoException();
                zzel.g(parcel2, extras);
                return true;
            case 12:
                destroy();
                parcel2.writeNoException();
                return true;
            case 13:
                iInterfaceR = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 14:
                j((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zP = p((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                zzel.d(parcel2, zP);
                return true;
            case 16:
                s((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 17:
                iInterfaceR = h();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 18:
                iInterfaceR = c();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 19:
                strB = g();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            default:
                return false;
        }
    }
}
