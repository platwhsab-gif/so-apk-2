package com.google.android.gms.internal.ads;

import android.os.Bundle;

@zzadh
/* loaded from: classes.dex */
public final class zzua {

    /* renamed from: f, reason: collision with root package name */
    private static zzua f9842f = new zzua();

    /* renamed from: a, reason: collision with root package name */
    private int f9843a;

    /* renamed from: b, reason: collision with root package name */
    private int f9844b;

    /* renamed from: c, reason: collision with root package name */
    private int f9845c;

    /* renamed from: d, reason: collision with root package name */
    private int f9846d;

    /* renamed from: e, reason: collision with root package name */
    private int f9847e;

    public static zzua a() {
        return f9842f;
    }

    final void b() {
        this.f9844b++;
    }

    final void c() {
        this.f9845c++;
    }

    final void d() {
        this.f9846d++;
    }

    final void e() {
        this.f9847e++;
    }

    public final int f() {
        return this.f9844b;
    }

    public final int g() {
        return this.f9845c;
    }

    public final int h() {
        return this.f9846d;
    }

    public final int i() {
        return this.f9847e;
    }

    public final Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putInt("ipl", this.f9843a);
        bundle.putInt("ipds", this.f9844b);
        bundle.putInt("ipde", this.f9845c);
        bundle.putInt("iph", this.f9846d);
        bundle.putInt("ipm", this.f9847e);
        return bundle;
    }

    final void k(int i8) {
        this.f9843a += i8;
    }
}
