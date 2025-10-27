package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class kh implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzos f6836g;

    kh(zzos zzosVar) {
        this.f6836g = zzosVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6836g.f9695n != null) {
            this.f6836g.f9695n.R0();
            this.f6836g.f9695n.V0();
        }
        zzos.o7(this.f6836g, null);
    }
}
