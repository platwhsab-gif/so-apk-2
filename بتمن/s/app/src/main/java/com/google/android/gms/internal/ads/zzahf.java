package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzahf extends zzek implements zzahe {
    public zzahf() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
    }

    public static zzahe m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof zzahe ? (zzahe) iInterfaceQueryLocalInterface : new zzahg(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        zzagu zzagwVar;
        switch (i8) {
            case 1:
                Q0();
                break;
            case 2:
                X();
                break;
            case 3:
                z();
                break;
            case 4:
                U();
                break;
            case 5:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzagwVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardItem");
                    zzagwVar = iInterfaceQueryLocalInterface instanceof zzagu ? (zzagu) iInterfaceQueryLocalInterface : new zzagw(strongBinder);
                }
                j3(zzagwVar);
                break;
            case 6:
                E();
                break;
            case 7:
                e0(parcel.readInt());
                break;
            case 8:
                B();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
