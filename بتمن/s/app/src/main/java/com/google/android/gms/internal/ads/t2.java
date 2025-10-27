package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes.dex */
final class t2 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Context f7138g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzakk f7139h;

    t2(zzakk zzakkVar, Context context) {
        this.f7139h = zzakkVar;
        this.f7138g = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7139h.f8053a) {
            this.f7139h.f8055c = zzakk.B(this.f7138g);
            this.f7139h.f8053a.notifyAll();
        }
    }
}
