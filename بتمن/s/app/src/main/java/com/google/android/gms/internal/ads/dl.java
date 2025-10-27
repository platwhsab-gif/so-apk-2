package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class dl implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzanz f6578g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzxh f6579h;

    dl(zzxh zzxhVar, zzanz zzanzVar) {
        this.f6579h = zzxhVar;
        this.f6578g = zzanzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (zzanz zzanzVar : this.f6579h.f9982k.keySet()) {
            if (zzanzVar != this.f6578g) {
                ((zzxb) this.f6579h.f9982k.get(zzanzVar)).c();
            }
        }
    }
}
