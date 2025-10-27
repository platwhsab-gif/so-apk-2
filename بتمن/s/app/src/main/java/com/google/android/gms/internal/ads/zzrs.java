package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzrs extends zzek implements zzrr {
    public zzrs() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        String strB;
        IInterface iInterfaceM;
        zzro zzrqVar;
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
                strB = t();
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
                iInterfaceM = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 12:
                strB = g();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 13:
                destroy();
                parcel2.writeNoException();
                return true;
            case 14:
                iInterfaceM = h();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 15:
                j((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 16:
                boolean zP = p((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                zzel.d(parcel2, zP);
                return true;
            case 17:
                s((Bundle) zzel.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 18:
                iInterfaceM = r();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 19:
                iInterfaceM = c();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceM);
                return true;
            case 20:
                Bundle extras = getExtras();
                parcel2.writeNoException();
                zzel.g(parcel2, extras);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzrqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    zzrqVar = iInterfaceQueryLocalInterface instanceof zzro ? (zzro) iInterfaceQueryLocalInterface : new zzrq(strongBinder);
                }
                w0(zzrqVar);
                parcel2.writeNoException();
                return true;
            case 22:
                d0();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
