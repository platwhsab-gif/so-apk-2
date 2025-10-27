package com.google.android.gms.internal.ads;

@zzadh
/* loaded from: classes.dex */
public abstract class zzajx implements zzalc<zzanz> {

    /* renamed from: b, reason: collision with root package name */
    private volatile Thread f8023b;

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f8022a = new m2(this);

    /* renamed from: c, reason: collision with root package name */
    private boolean f8024c = false;

    public zzajx() {
    }

    public zzajx(boolean z8) {
    }

    @Override // com.google.android.gms.internal.ads.zzalc
    public final void cancel() {
        f();
        if (this.f8023b != null) {
            this.f8023b.interrupt();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzalc
    public final /* synthetic */ zzanz d() {
        return this.f8024c ? zzaki.c(this.f8022a) : zzaki.b(this.f8022a);
    }

    public abstract void f();

    public abstract void h();

    public final zzanz i() {
        return this.f8024c ? zzaki.c(this.f8022a) : zzaki.b(this.f8022a);
    }
}
