package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class lh implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzov f6878g;

    lh(zzov zzovVar) {
        this.f6878g = zzovVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6878g.f9712w != null) {
            this.f6878g.f9712w.R0();
            this.f6878g.f9712w.V0();
            this.f6878g.f9712w.E0();
        }
        zzov.m7(this.f6878g, null);
    }
}
