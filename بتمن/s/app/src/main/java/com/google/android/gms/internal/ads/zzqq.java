package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzqq extends zzej implements zzqo {
    zzqq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeContentAd");
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzpw W0() throws RemoteException {
        zzpw zzpyVar;
        Parcel parcelO = O(6, C());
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

    @Override // com.google.android.gms.internal.ads.zzqo, com.google.android.gms.internal.ads.zzpc
    public final List a() throws RemoteException {
        Parcel parcelO = O(4, C());
        ArrayList arrayListF = zzel.f(parcelO);
        parcelO.recycle();
        return arrayListF;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String b() throws RemoteException {
        Parcel parcelO = O(3, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String d() throws RemoteException {
        Parcel parcelO = O(7, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String f() throws RemoteException {
        Parcel parcelO = O(5, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzlo getVideoController() throws RemoteException {
        Parcel parcelO = O(11, C());
        zzlo zzloVarM7 = zzlp.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzloVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzps h() throws RemoteException {
        zzps zzpuVar;
        Parcel parcelO = O(15, C());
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

    @Override // com.google.android.gms.internal.ads.zzqo
    public final IObjectWrapper r() throws RemoteException {
        Parcel parcelO = O(2, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String t() throws RemoteException {
        Parcel parcelO = O(8, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }
}
