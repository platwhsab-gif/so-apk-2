package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzpu extends zzej implements zzps {
    zzpu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // com.google.android.gms.internal.ads.zzps
    public final List<zzpw> F1() throws RemoteException {
        Parcel parcelO = O(3, C());
        ArrayList arrayListF = zzel.f(parcelO);
        parcelO.recycle();
        return arrayListF;
    }

    @Override // com.google.android.gms.internal.ads.zzps
    public final String H1() throws RemoteException {
        Parcel parcelO = O(2, C());
        String string = parcelO.readString();
        parcelO.recycle();
        return string;
    }
}
