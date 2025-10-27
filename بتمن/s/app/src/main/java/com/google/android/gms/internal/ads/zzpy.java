package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzpy extends zzej implements zzpw {
    zzpy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzpw
    public final double C4() throws RemoteException {
        Parcel parcelO = O(3, C());
        double d8 = parcelO.readDouble();
        parcelO.recycle();
        return d8;
    }

    @Override // com.google.android.gms.internal.ads.zzpw
    public final IObjectWrapper S2() throws RemoteException {
        Parcel parcelO = O(1, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzpw
    public final Uri U0() throws RemoteException {
        Parcel parcelO = O(2, C());
        Uri uri = (Uri) zzel.a(parcelO, Uri.CREATOR);
        parcelO.recycle();
        return uri;
    }
}
