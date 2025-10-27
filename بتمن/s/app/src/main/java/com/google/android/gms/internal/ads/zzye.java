package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzye extends zzej implements zzyc {
    zzye(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final boolean G() throws RemoteException {
        Parcel parcelO = O(11, C());
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void M(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(10, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final IObjectWrapper N() throws RemoteException {
        Parcel parcelO = O(20, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void R(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(9, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void V(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        zzel.b(parcelC, iObjectWrapper2);
        zzel.b(parcelC, iObjectWrapper3);
        T(22, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final zzpw W0() throws RemoteException {
        Parcel parcelO = O(5, C());
        zzpw zzpwVarM7 = zzpx.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzpwVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final boolean Y() throws RemoteException {
        Parcel parcelO = O(12, C());
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final List a() throws RemoteException {
        Parcel parcelO = O(3, C());
        ArrayList arrayListF = zzel.f(parcelO);
        parcelO.recycle();
        return arrayListF;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void a0(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        T(14, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String b() throws RemoteException {
        Parcel parcelO = O(2, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final IObjectWrapper b0() throws RemoteException {
        Parcel parcelO = O(15, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final IObjectWrapper c() throws RemoteException {
        Parcel parcelO = O(21, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String d() throws RemoteException {
        Parcel parcelO = O(6, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void e() throws RemoteException {
        T(8, C());
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String f() throws RemoteException {
        Parcel parcelO = O(4, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final Bundle getExtras() throws RemoteException {
        Parcel parcelO = O(13, C());
        Bundle bundle = (Bundle) zzel.a(parcelO, Bundle.CREATOR);
        parcelO.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final zzlo getVideoController() throws RemoteException {
        Parcel parcelO = O(16, C());
        zzlo zzloVarM7 = zzlp.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzloVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String t() throws RemoteException {
        Parcel parcelO = O(7, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }
}
