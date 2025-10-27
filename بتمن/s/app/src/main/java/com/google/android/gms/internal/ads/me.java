package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class me implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ int f6908g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ boolean f6909h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzcz f6910i;

    me(zzcz zzczVar, int i8, boolean z8) {
        this.f6910i = zzczVar;
        this.f6908g = i8;
        this.f6909h = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzba zzbaVarX = this.f6910i.x(this.f6908g, this.f6909h);
        this.f6910i.f8881j = zzbaVarX;
        if (zzcz.i(this.f6908g, zzbaVarX)) {
            this.f6910i.f(this.f6908g + 1, this.f6909h);
        }
    }
}
