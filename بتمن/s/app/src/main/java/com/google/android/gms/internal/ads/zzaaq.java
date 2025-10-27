package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzaaq extends zzek implements zzaap {
    public zzaaq() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    public static zzaap m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
        return iInterfaceQueryLocalInterface instanceof zzaap ? (zzaap) iInterfaceQueryLocalInterface : new zzaar(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i8) {
            case 1:
                d7((Bundle) zzel.a(parcel, Bundle.CREATOR));
                break;
            case 2:
                J5();
                break;
            case 3:
                onStart();
                break;
            case 4:
                onResume();
                break;
            case 5:
                onPause();
                break;
            case 6:
                Bundle bundle = (Bundle) zzel.a(parcel, Bundle.CREATOR);
                H(bundle);
                parcel2.writeNoException();
                zzel.g(parcel2, bundle);
                return true;
            case 7:
                Q();
                break;
            case 8:
                onDestroy();
                break;
            case 9:
                U1();
                break;
            case 10:
                t6();
                break;
            case 11:
                boolean zE4 = E4();
                parcel2.writeNoException();
                zzel.d(parcel2, zE4);
                return true;
            case 12:
                w(parcel.readInt(), parcel.readInt(), (Intent) zzel.a(parcel, Intent.CREATOR));
                break;
            case 13:
                W1(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
