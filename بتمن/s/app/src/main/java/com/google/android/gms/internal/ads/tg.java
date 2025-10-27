package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class tg implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzmo f7167g;

    tg(zzmo zzmoVar) {
        this.f7167g = zzmoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7167g.f9419g != null) {
            try {
                this.f7167g.f9419g.e0(1);
            } catch (RemoteException e8) {
                zzane.e("Could not notify onRewardedVideoAdFailedToLoad event.", e8);
            }
        }
    }
}
