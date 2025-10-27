package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
final class d0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zact f5688g;

    d0(zact zactVar) {
        this.f5688g = zactVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5688g.f5849m.b(new ConnectionResult(4));
    }
}
