package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class sg implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzmj f7125g;

    sg(zzmj zzmjVar) {
        this.f7125g = zzmjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7125g.f9418g != null) {
            try {
                this.f7125g.f9418g.D0(1);
            } catch (RemoteException e8) {
                zzane.e("Could not notify onAdFailedToLoad event.", e8);
            }
        }
    }
}
