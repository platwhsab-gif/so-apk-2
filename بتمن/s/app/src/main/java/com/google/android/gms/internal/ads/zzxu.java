package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzxu extends zzek implements zzxt {
    public zzxu() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static zzxt m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof zzxt ? (zzxt) iInterfaceQueryLocalInterface : new zzxv(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        zzxw zzxyVar;
        switch (i8) {
            case 1:
                i();
                break;
            case 2:
                C0();
                break;
            case 3:
                D0(parcel.readInt());
                break;
            case 4:
                j0();
                break;
            case 5:
                h0();
                break;
            case 6:
                m0();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzxyVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                    zzxyVar = iInterfaceQueryLocalInterface instanceof zzxw ? (zzxw) iInterfaceQueryLocalInterface : new zzxy(strongBinder);
                }
                K2(zzxyVar);
                break;
            case 8:
                v0();
                break;
            case 9:
                l(parcel.readString(), parcel.readString());
                break;
            case 10:
                p0(zzqt.m7(parcel.readStrongBinder()), parcel.readString());
                break;
            case 11:
                s0();
                break;
            case 12:
                M6(parcel.readString());
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
