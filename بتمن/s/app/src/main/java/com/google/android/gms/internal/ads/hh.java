package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class hh implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzoo f6705g;

    hh(zzoo zzooVar) {
        this.f6705g = zzooVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6705g.f9673v != null) {
            this.f6705g.f9673v.R0();
            this.f6705g.f9673v.V0();
            this.f6705g.f9673v.E0();
        }
        zzoo.m7(this.f6705g, null);
    }
}
