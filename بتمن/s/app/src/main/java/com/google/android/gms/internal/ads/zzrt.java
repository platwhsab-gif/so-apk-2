package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzrt extends zzej implements zzrr {
    zzrt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzrr, com.google.android.gms.internal.ads.zzpc
    public final List a() throws RemoteException {
        Parcel parcelO = O(3, C());
        ArrayList arrayListF = zzel.f(parcelO);
        parcelO.recycle();
        return arrayListF;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String b() throws RemoteException {
        Parcel parcelO = O(2, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final IObjectWrapper c() throws RemoteException {
        Parcel parcelO = O(19, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String d() throws RemoteException {
        Parcel parcelO = O(6, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String f() throws RemoteException {
        Parcel parcelO = O(4, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final zzlo getVideoController() throws RemoteException {
        Parcel parcelO = O(11, C());
        zzlo zzloVarM7 = zzlp.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzloVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final zzps h() throws RemoteException {
        zzps zzpuVar;
        Parcel parcelO = O(14, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzpuVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            zzpuVar = iInterfaceQueryLocalInterface instanceof zzps ? (zzps) iInterfaceQueryLocalInterface : new zzpu(strongBinder);
        }
        parcelO.recycle();
        return zzpuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String k() throws RemoteException {
        Parcel parcelO = O(10, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final zzpw m() throws RemoteException {
        zzpw zzpyVar;
        Parcel parcelO = O(5, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzpyVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            zzpyVar = iInterfaceQueryLocalInterface instanceof zzpw ? (zzpw) iInterfaceQueryLocalInterface : new zzpy(strongBinder);
        }
        parcelO.recycle();
        return zzpyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final double o() throws RemoteException {
        Parcel parcelO = O(8, C());
        double d8 = parcelO.readDouble();
        parcelO.recycle();
        return d8;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final IObjectWrapper r() throws RemoteException {
        Parcel parcelO = O(18, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String t() throws RemoteException {
        Parcel parcelO = O(7, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String u() throws RemoteException {
        Parcel parcelO = O(9, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }
}
