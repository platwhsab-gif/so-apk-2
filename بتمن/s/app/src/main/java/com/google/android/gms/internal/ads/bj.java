package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class bj implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ cj f6497g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ dj f6498h;

    bj(ci ciVar, cj cjVar, dj djVar) {
        this.f6497g = cjVar;
        this.f6498h = djVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f6497g.a(this.f6498h);
        } catch (RemoteException e8) {
            zzane.e("Could not propagate interstitial ad event.", e8);
        }
    }
}
