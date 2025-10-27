package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzaar extends zzej implements zzaap {
    zzaar(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final boolean E4() throws RemoteException {
        Parcel parcelO = O(11, C());
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void H(Bundle bundle) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, bundle);
        Parcel parcelO = O(6, parcelC);
        if (parcelO.readInt() != 0) {
            bundle.readFromParcel(parcelO);
        }
        parcelO.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void J5() throws RemoteException {
        T(2, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void Q() throws RemoteException {
        T(7, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void U1() throws RemoteException {
        T(9, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void W1(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(13, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void d7(Bundle bundle) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, bundle);
        T(1, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onDestroy() throws RemoteException {
        T(8, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onPause() throws RemoteException {
        T(5, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onResume() throws RemoteException {
        T(4, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onStart() throws RemoteException {
        T(3, C());
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void w(int i8, int i9, Intent intent) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeInt(i8);
        parcelC.writeInt(i9);
        zzel.c(parcelC, intent);
        T(12, parcelC);
    }
}
