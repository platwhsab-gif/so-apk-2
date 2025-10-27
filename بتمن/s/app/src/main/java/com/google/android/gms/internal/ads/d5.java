package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class d5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ int f6547g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ int f6548h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzaov f6549i;

    d5(zzaov zzaovVar, int i8, int i9) {
        this.f6549i = zzaovVar;
        this.f6547g = i8;
        this.f6548h = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6549i.f8187w != null) {
            this.f6549i.f8187w.f(this.f6547g, this.f6548h);
        }
    }
}
