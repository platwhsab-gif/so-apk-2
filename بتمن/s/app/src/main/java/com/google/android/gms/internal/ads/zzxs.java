package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public final class zzxs extends zzej implements zzxq {
    zzxs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void A() throws RemoteException {
        T(9, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void F5(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, String str2, zzxt zzxtVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        parcelC.writeString(str2);
        zzel.b(parcelC, zzxtVar);
        T(7, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzxz H4() throws RemoteException {
        zzxz zzybVar;
        Parcel parcelO = O(15, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzybVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            zzybVar = iInterfaceQueryLocalInterface instanceof zzxz ? (zzxz) iInterfaceQueryLocalInterface : new zzyb(strongBinder);
        }
        parcelO.recycle();
        return zzybVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void I(boolean z8) throws RemoteException {
        Parcel parcelC = C();
        zzel.d(parcelC, z8);
        T(25, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void J4(IObjectWrapper iObjectWrapper, zzaic zzaicVar, List<String> list) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.b(parcelC, zzaicVar);
        parcelC.writeStringList(list);
        T(23, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void L2(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, zzxt zzxtVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxtVar);
        T(3, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void O1(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, zzaic zzaicVar, String str2) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        zzel.b(parcelC, zzaicVar);
        parcelC.writeString(str2);
        T(10, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void R6(zzjj zzjjVar, String str, String str2) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        parcelC.writeString(str2);
        T(20, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final Bundle S3() throws RemoteException {
        Parcel parcelO = O(19, C());
        Bundle bundle = (Bundle) zzel.a(parcelO, Bundle.CREATOR);
        parcelO.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void U5(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, String str2, zzxt zzxtVar, zzpl zzplVar, List<String> list) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        parcelC.writeString(str2);
        zzel.b(parcelC, zzxtVar);
        zzel.c(parcelC, zzplVar);
        parcelC.writeStringList(list);
        T(14, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void destroy() throws RemoteException {
        T(5, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final Bundle getInterstitialAdapterInfo() throws RemoteException {
        Parcel parcelO = O(18, C());
        Bundle bundle = (Bundle) zzel.a(parcelO, Bundle.CREATOR);
        parcelO.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final IObjectWrapper getView() throws RemoteException {
        Parcel parcelO = O(2, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final boolean isInitialized() throws RemoteException {
        Parcel parcelO = O(13, C());
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzyf n6() throws RemoteException {
        zzyf zzyhVar;
        Parcel parcelO = O(27, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzyhVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            zzyhVar = iInterfaceQueryLocalInterface instanceof zzyf ? (zzyf) iInterfaceQueryLocalInterface : new zzyh(strongBinder);
        }
        parcelO.recycle();
        return zzyhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void pause() throws RemoteException {
        T(8, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final boolean q1() throws RemoteException {
        Parcel parcelO = O(22, C());
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void showInterstitial() throws RemoteException {
        T(4, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void showVideo() throws RemoteException {
        T(12, C());
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void t2(zzjj zzjjVar, String str) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        T(11, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzqs u2() throws RemoteException {
        Parcel parcelO = O(24, C());
        zzqs zzqsVarM7 = zzqt.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzqsVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzyc u5() throws RemoteException {
        zzyc zzyeVar;
        Parcel parcelO = O(16, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzyeVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            zzyeVar = iInterfaceQueryLocalInterface instanceof zzyc ? (zzyc) iInterfaceQueryLocalInterface : new zzye(strongBinder);
        }
        parcelO.recycle();
        return zzyeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void u6(IObjectWrapper iObjectWrapper, zzjn zzjnVar, zzjj zzjjVar, String str, String str2, zzxt zzxtVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjnVar);
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        parcelC.writeString(str2);
        zzel.b(parcelC, zzxtVar);
        T(6, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void v4(IObjectWrapper iObjectWrapper, zzjn zzjnVar, zzjj zzjjVar, String str, zzxt zzxtVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.c(parcelC, zzjnVar);
        zzel.c(parcelC, zzjjVar);
        parcelC.writeString(str);
        zzel.b(parcelC, zzxtVar);
        T(1, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void v5(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(21, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final Bundle zzmq() throws RemoteException {
        Parcel parcelO = O(17, C());
        Bundle bundle = (Bundle) zzel.a(parcelO, Bundle.CREATOR);
        parcelO.recycle();
        return bundle;
    }
}
