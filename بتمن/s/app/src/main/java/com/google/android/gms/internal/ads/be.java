package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class be implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzcc f6491g;

    be(zzcc zzccVar) {
        this.f6491g = zzccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6491g.f8833b != null) {
            return;
        }
        synchronized (zzcc.f8829c) {
            if (this.f6491g.f8833b != null) {
                return;
            }
            boolean zBooleanValue = ((Boolean) zzkb.g().c(zznk.f9535p2)).booleanValue();
            if (zBooleanValue) {
                try {
                    zzcc.f8830d = new zzhx(this.f6491g.f8832a.f8872a, "ADSHIELD", null);
                } catch (Throwable unused) {
                    zBooleanValue = false;
                }
            }
            this.f6491g.f8833b = Boolean.valueOf(zBooleanValue);
            zzcc.f8829c.open();
        }
    }
}
