package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class qg extends zzkl {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzmf f7051g;

    private qg(zzmf zzmfVar) {
        this.f7051g = zzmfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final String g() throws RemoteException {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final String l0() throws RemoteException {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final boolean n() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final void o6(zzjj zzjjVar) throws RemoteException {
        v3(zzjjVar, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final void v3(zzjj zzjjVar, int i8) throws RemoteException {
        zzane.a("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        zzamu.f8138a.post(new rg(this));
    }
}
