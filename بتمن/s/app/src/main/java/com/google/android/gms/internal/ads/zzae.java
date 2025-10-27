package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public class zzae extends Exception {

    /* renamed from: g, reason: collision with root package name */
    private final zzp f7568g;

    /* renamed from: h, reason: collision with root package name */
    private long f7569h;

    public zzae() {
        this.f7568g = null;
    }

    public zzae(zzp zzpVar) {
        this.f7568g = zzpVar;
    }

    public zzae(String str) {
        super(str);
        this.f7568g = null;
    }

    public zzae(Throwable th) {
        super(th);
        this.f7568g = null;
    }

    final void a(long j8) {
        this.f7569h = j8;
    }
}
