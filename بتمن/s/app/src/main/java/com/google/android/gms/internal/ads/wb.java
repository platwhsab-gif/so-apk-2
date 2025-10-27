package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
final class wb implements mb {

    /* renamed from: a, reason: collision with root package name */
    private final zzbcu f7293a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7294b;

    /* renamed from: c, reason: collision with root package name */
    private final xb f7295c;

    wb(zzbcu zzbcuVar, String str, Object[] objArr) {
        this.f7293a = zzbcuVar;
        this.f7294b = str;
        this.f7295c = new xb(zzbcuVar.getClass(), str, objArr);
    }

    @Override // com.google.android.gms.internal.ads.mb
    public final int a() {
        return (this.f7295c.f7327d & 1) == 1 ? zzbbo.zze.f8573i : zzbbo.zze.f8574j;
    }

    @Override // com.google.android.gms.internal.ads.mb
    public final boolean b() {
        return (this.f7295c.f7327d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.ads.mb
    public final zzbcu c() {
        return this.f7293a;
    }

    public final int d() {
        return this.f7295c.f7328e;
    }

    final xb e() {
        return this.f7295c;
    }

    public final int f() {
        return this.f7295c.f7331h;
    }

    public final int g() {
        return this.f7295c.f7332i;
    }

    public final int h() {
        return this.f7295c.f7333j;
    }

    public final int i() {
        return this.f7295c.f7336m;
    }

    final int[] j() {
        return this.f7295c.f7337n;
    }

    public final int k() {
        return this.f7295c.f7335l;
    }

    public final int l() {
        return this.f7295c.f7334k;
    }
}
