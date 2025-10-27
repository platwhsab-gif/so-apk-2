package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzaid extends zzek implements zzaic {
    public zzaid() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public static zzaic m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof zzaic ? (zzaic) iInterfaceQueryLocalInterface : new zzaie(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i8) {
            case 1:
                A3(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 2:
                m1(IObjectWrapper.Stub.O(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 3:
                B0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 4:
                I4(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 5:
                C6(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 6:
                a6(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 7:
                T6(IObjectWrapper.Stub.O(parcel.readStrongBinder()), (zzaig) zzel.a(parcel, zzaig.CREATOR));
                break;
            case 8:
                s2(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 9:
                f2(IObjectWrapper.Stub.O(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 10:
                p1(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 11:
                P3(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 12:
                J((Bundle) zzel.a(parcel, Bundle.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
