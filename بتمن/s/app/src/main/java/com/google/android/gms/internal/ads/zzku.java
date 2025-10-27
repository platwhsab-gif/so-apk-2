package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzku extends zzej implements zzks {
    zzku(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void A() throws RemoteException {
        T(6, C());
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void I(boolean z8) throws RemoteException {
        Parcel parcelC = C();
        zzel.d(parcelC, z8);
        T(34, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void J0(zzkx zzkxVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzkxVar);
        T(36, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzkh L5() throws RemoteException {
        zzkh zzkjVar;
        Parcel parcelO = O(33, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzkjVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
            zzkjVar = iInterfaceQueryLocalInterface instanceof zzkh ? (zzkh) iInterfaceQueryLocalInterface : new zzkj(strongBinder);
        }
        parcelO.recycle();
        return zzkjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String M0() throws RemoteException {
        Parcel parcelO = O(31, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean P6(zzjj zzjjVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzjjVar);
        Parcel parcelO = O(4, parcelC);
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void R5(zzlg zzlgVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzlgVar);
        T(21, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void T1(boolean z8) throws RemoteException {
        Parcel parcelC = C();
        zzel.d(parcelC, z8);
        T(22, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzla U4() throws RemoteException {
        zzla zzlcVar;
        Parcel parcelO = O(32, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzlcVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            zzlcVar = iInterfaceQueryLocalInterface instanceof zzla ? (zzla) iInterfaceQueryLocalInterface : new zzlc(strongBinder);
        }
        parcelO.recycle();
        return zzlcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final IObjectWrapper V1() throws RemoteException {
        Parcel parcelO = O(1, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void W6(zzla zzlaVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzlaVar);
        T(8, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzjn Z0() throws RemoteException {
        Parcel parcelO = O(12, C());
        zzjn zzjnVar = (zzjn) zzel.a(parcelO, zzjn.CREATOR);
        parcelO.recycle();
        return zzjnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void Z4(zzke zzkeVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzkeVar);
        T(20, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void destroy() throws RemoteException {
        T(2, C());
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f7(zzmu zzmuVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzmuVar);
        T(29, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzlo getVideoController() throws RemoteException {
        zzlo zzlqVar;
        Parcel parcelO = O(26, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzlqVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            zzlqVar = iInterfaceQueryLocalInterface instanceof zzlo ? (zzlo) iInterfaceQueryLocalInterface : new zzlq(strongBinder);
        }
        parcelO.recycle();
        return zzlqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void k2(zzkh zzkhVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzkhVar);
        T(7, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String l0() throws RemoteException {
        Parcel parcelO = O(35, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void pause() throws RemoteException {
        T(5, C());
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final Bundle q0() throws RemoteException {
        Parcel parcelO = O(37, C());
        Bundle bundle = (Bundle) zzel.a(parcelO, Bundle.CREATOR);
        parcelO.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() throws RemoteException {
        T(9, C());
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void v2(zzjn zzjnVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzjnVar);
        T(13, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y0(zzahe zzaheVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzaheVar);
        T(24, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y2(zzod zzodVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzodVar);
        T(19, parcelC);
    }
}
