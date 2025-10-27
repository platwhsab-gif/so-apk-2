package com.google.android.gms.internal.appset;

import com.google.android.gms.common.util.DefaultClock;

/* loaded from: classes.dex */
final class a implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzl f10052g;

    /* synthetic */ a(zzl zzlVar, zzi zziVar) {
        this.f10052g = zzlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jB = this.f10052g.b();
        if (jB == -1 || DefaultClock.d().b() <= jB) {
            return;
        }
        zzl.f(this.f10052g.f10060a);
    }
}
