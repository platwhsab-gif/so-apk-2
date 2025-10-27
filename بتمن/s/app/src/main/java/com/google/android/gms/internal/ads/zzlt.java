package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzlt extends zzej implements zzlr {
    zzlt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void b5() throws RemoteException {
        T(1, C());
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void c2() throws RemoteException {
        T(3, C());
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void g1(boolean z8) throws RemoteException {
        Parcel parcelC = C();
        zzel.d(parcelC, z8);
        T(5, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void n5() throws RemoteException {
        T(2, C());
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final void s0() throws RemoteException {
        T(4, C());
    }
}
