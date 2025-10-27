package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzlp extends zzek implements zzlo {
    public zzlp() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static zzlo m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return iInterfaceQueryLocalInterface instanceof zzlo ? (zzlo) iInterfaceQueryLocalInterface : new zzlq(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        boolean zJ2;
        float fL3;
        zzlr zzltVar;
        switch (i8) {
            case 1:
                S();
                parcel2.writeNoException();
                return true;
            case 2:
                pause();
                parcel2.writeNoException();
                return true;
            case 3:
                V2(zzel.e(parcel));
                parcel2.writeNoException();
                return true;
            case 4:
                zJ2 = j2();
                parcel2.writeNoException();
                zzel.d(parcel2, zJ2);
                return true;
            case 5:
                int iQ = q();
                parcel2.writeNoException();
                parcel2.writeInt(iQ);
                return true;
            case 6:
                fL3 = l3();
                parcel2.writeNoException();
                parcel2.writeFloat(fL3);
                return true;
            case 7:
                fL3 = Z3();
                parcel2.writeNoException();
                parcel2.writeFloat(fL3);
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzltVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    zzltVar = iInterfaceQueryLocalInterface instanceof zzlr ? (zzlr) iInterfaceQueryLocalInterface : new zzlt(strongBinder);
                }
                b7(zzltVar);
                parcel2.writeNoException();
                return true;
            case 9:
                fL3 = u1();
                parcel2.writeNoException();
                parcel2.writeFloat(fL3);
                return true;
            case 10:
                zJ2 = I5();
                parcel2.writeNoException();
                zzel.d(parcel2, zJ2);
                return true;
            case 11:
                zzlr zzlrVarA1 = A1();
                parcel2.writeNoException();
                zzel.b(parcel2, zzlrVarA1);
                return true;
            case 12:
                zJ2 = t1();
                parcel2.writeNoException();
                zzel.d(parcel2, zJ2);
                return true;
            default:
                return false;
        }
    }
}
