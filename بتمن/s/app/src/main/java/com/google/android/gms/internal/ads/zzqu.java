package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public final class zzqu extends zzej implements zzqs {
    zzqu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final boolean X2(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, iObjectWrapper);
        Parcel parcelO = O(10, parcelC);
        boolean zE = zzel.e(parcelO);
        parcelO.recycle();
        return zE;
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final IObjectWrapper g5() throws RemoteException {
        Parcel parcelO = O(9, C());
        IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcelO.readStrongBinder());
        parcelO.recycle();
        return iObjectWrapperO;
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final zzlo getVideoController() throws RemoteException {
        Parcel parcelO = O(7, C());
        zzlo zzloVarM7 = zzlp.m7(parcelO.readStrongBinder());
        parcelO.recycle();
        return zzloVarM7;
    }

    @Override // com.google.android.gms.internal.ads.zzqs, com.google.android.gms.internal.ads.zzpb
    public final String y() throws RemoteException {
        Parcel parcelO = O(4, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }
}
