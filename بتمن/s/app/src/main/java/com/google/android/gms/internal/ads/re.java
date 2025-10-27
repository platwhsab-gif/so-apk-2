package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class re implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzr f7079g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzd f7080h;

    re(zzd zzdVar, zzr zzrVar) {
        this.f7080h = zzdVar;
        this.f7079g = zzrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7080h.f8893h.put(this.f7079g);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
