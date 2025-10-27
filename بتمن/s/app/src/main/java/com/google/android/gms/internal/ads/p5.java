package com.google.android.gms.internal.ads;

import android.os.Handler;

@zzadh
/* loaded from: classes.dex */
final class p5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private zzapi f6990g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6991h = false;

    p5(zzapi zzapiVar) {
        this.f6990g = zzapiVar;
    }

    private final void c() {
        Handler handler = zzakk.f8052h;
        handler.removeCallbacks(this);
        handler.postDelayed(this, 250L);
    }

    public final void a() {
        this.f6991h = true;
    }

    public final void b() {
        this.f6991h = false;
        c();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6991h) {
            return;
        }
        this.f6990g.A();
        c();
    }
}
