package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class rg implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ qg f7082g;

    rg(qg qgVar) {
        this.f7082g = qgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7082g.f7051g.f9417g != null) {
            try {
                this.f7082g.f7051g.f9417g.D0(1);
            } catch (RemoteException e8) {
                zzane.e("Could not notify onAdFailedToLoad event.", e8);
            }
        }
    }
}
