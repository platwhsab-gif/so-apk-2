package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class f implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzabf f6604g;

    f(zzabf zzabfVar) {
        this.f6604g = zzabfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6604g.f7477h.get()) {
            zzane.a("Timed out waiting for WebView to finish loading.");
            this.f6604g.cancel();
        }
    }
}
