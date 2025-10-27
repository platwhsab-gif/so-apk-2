package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzqt extends zzek implements zzqs {
    public zzqt() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    public static zzqs m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof zzqs ? (zzqs) iInterfaceQueryLocalInterface : new zzqu(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        String strW6;
        IInterface iInterfaceG7;
        switch (i8) {
            case 1:
                strW6 = w6(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strW6);
                return true;
            case 2:
                iInterfaceG7 = g7(parcel.readString());
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceG7);
                return true;
            case 3:
                List<String> listU4 = u4();
                parcel2.writeNoException();
                parcel2.writeStringList(listU4);
                return true;
            case 4:
                strW6 = y();
                parcel2.writeNoException();
                parcel2.writeString(strW6);
                return true;
            case 5:
                d5(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                e();
                parcel2.writeNoException();
                return true;
            case 7:
                iInterfaceG7 = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceG7);
                return true;
            case 8:
                destroy();
                parcel2.writeNoException();
                return true;
            case 9:
                iInterfaceG7 = g5();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceG7);
                return true;
            case 10:
                boolean zX2 = X2(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                zzel.d(parcel2, zX2);
                return true;
            case 11:
                iInterfaceG7 = r();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceG7);
                return true;
            default:
                return false;
        }
    }
}
