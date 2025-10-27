package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzqp extends zzek implements zzqo {
    public zzqp() {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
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
                iInterfaceR = W0();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 7:
                strB = d();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 8:
                strB = t();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 9:
                Bundle extras = getExtras();
                parcel2.writeNoException();
                zzel.g(parcel2, extras);
                return true;
            case 10:
                destroy();
                parcel2.writeNoException();
                return true;
            case 11:
                iInterfaceR = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 12:
                j((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zP = p((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                zzel.d(parcel2, zP);
                return true;
            case 14:
                s((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                iInterfaceR = h();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 16:
                iInterfaceR = c();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceR);
                return true;
            case 17:
                strB = g();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            default:
                return false;
        }
    }
}
