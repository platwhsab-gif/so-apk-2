package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzaha extends zzek implements zzagz {
    public zzaha() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 == 1) {
            e6((zzahk) zzel.a(parcel, zzahk.CREATOR));
        } else if (i8 != 2) {
            zzahe zzahgVar = null;
            zzagx zzagyVar = null;
            if (i8 == 3) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    zzahgVar = iInterfaceQueryLocalInterface instanceof zzahe ? (zzahe) iInterfaceQueryLocalInterface : new zzahg(strongBinder);
                }
                y0(zzahgVar);
            } else if (i8 != 34) {
                switch (i8) {
                    case 5:
                        boolean zZ4 = z4();
                        parcel2.writeNoException();
                        zzel.d(parcel2, zZ4);
                        return true;
                    case 6:
                        pause();
                        break;
                    case 7:
                        A();
                        break;
                    case 8:
                        destroy();
                        break;
                    case 9:
                        V5(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                        break;
                    case 10:
                        a2(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                        break;
                    case 11:
                        o1(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                        break;
                    case 12:
                        String strG = g();
                        parcel2.writeNoException();
                        parcel2.writeString(strG);
                        return true;
                    case 13:
                        f0(parcel.readString());
                        break;
                    case 14:
                        J0(zzky.m7(parcel.readStrongBinder()));
                        break;
                    case 15:
                        Bundle bundleQ0 = q0();
                        parcel2.writeNoException();
                        zzel.g(parcel2, bundleQ0);
                        return true;
                    case 16:
                        IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                            zzagyVar = iInterfaceQueryLocalInterface2 instanceof zzagx ? (zzagx) iInterfaceQueryLocalInterface2 : new zzagy(strongBinder2);
                        }
                        D6(zzagyVar);
                        break;
                    default:
                        return false;
                }
            } else {
                I(zzel.e(parcel));
            }
        } else {
            K();
        }
        parcel2.writeNoException();
        return true;
    }
}
