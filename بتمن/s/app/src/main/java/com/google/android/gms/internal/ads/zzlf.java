package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzlf extends zzej implements zzld {
    zzlf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final zzkn createAdLoaderBuilder(IObjectWrapper iObjectWrapper, String str, zzxn zzxnVar, int i8) throws RemoteException {
        zzkn zzkpVar;
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxnVar);
        parcelC.writeInt(i8);
        Parcel parcelO = O(3, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzkpVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            zzkpVar = iInterfaceQueryLocalInterface instanceof zzkn ? (zzkn) iInterfaceQueryLocalInterface : new zzkp(strongBinder);
        }
        parcelO.recycle();
        return zzkpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final zzaap createAdOverlay(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        Parcel parcelO = O(8, parcelC);
        zzaap zzaapVarM7 = zzaaq.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzaapVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final zzks createBannerAdManager(IObjectWrapper iObjectWrapper, zzjn zzjnVar, String str, zzxn zzxnVar, int i8) throws RemoteException {
        zzks zzkuVar;
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjnVar);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxnVar);
        parcelC.writeInt(i8);
        Parcel parcelO = O(1, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzkuVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzkuVar = iInterfaceQueryLocalInterface instanceof zzks ? (zzks) iInterfaceQueryLocalInterface : new zzku(strongBinder);
        }
        parcelO.recycle();
        return zzkuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final zzks createInterstitialAdManager(IObjectWrapper iObjectWrapper, zzjn zzjnVar, String str, zzxn zzxnVar, int i8) throws RemoteException {
        zzks zzkuVar;
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjnVar);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxnVar);
        parcelC.writeInt(i8);
        Parcel parcelO = O(2, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzkuVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzkuVar = iInterfaceQueryLocalInterface instanceof zzks ? (zzks) iInterfaceQueryLocalInterface : new zzku(strongBinder);
        }
        parcelO.recycle();
        return zzkuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final zzks createSearchAdManager(IObjectWrapper iObjectWrapper, zzjn zzjnVar, String str, int i8) throws RemoteException {
        zzks zzkuVar;
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjnVar);
        parcelC.writeString(str);
        parcelC.writeInt(i8);
        Parcel parcelO = O(10, parcelC);
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzkuVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzkuVar = iInterfaceQueryLocalInterface instanceof zzks ? (zzks) iInterfaceQueryLocalInterface : new zzku(strongBinder);
        }
        parcelO.recycle();
        return zzkuVar;
    }
}
