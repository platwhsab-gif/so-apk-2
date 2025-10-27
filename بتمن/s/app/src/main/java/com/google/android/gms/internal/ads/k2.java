package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class k2 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f6803a;

    /* renamed from: b, reason: collision with root package name */
    private volatile int f6804b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f6805c;

    private k2() {
        this.f6803a = new Object();
        this.f6804b = l2.f6851a;
        this.f6805c = 0L;
    }

    /* synthetic */ k2(j2 j2Var) {
        this();
    }

    private final void b(int i8, int i9) {
        f();
        long jB = zzbv.m().b();
        synchronized (this.f6803a) {
            if (this.f6804b != i8) {
                return;
            }
            this.f6804b = i9;
            if (this.f6804b == l2.f6853c) {
                this.f6805c = jB;
            }
        }
    }

    private final void f() {
        long jB = zzbv.m().b();
        synchronized (this.f6803a) {
            if (this.f6804b == l2.f6853c) {
                if (this.f6805c + ((Long) zzkb.g().c(zznk.N4)).longValue() <= jB) {
                    this.f6804b = l2.f6851a;
                }
            }
        }
    }

    public final void a(boolean z8) {
        int i8;
        int i9;
        if (z8) {
            i8 = l2.f6851a;
            i9 = l2.f6852b;
        } else {
            i8 = l2.f6852b;
            i9 = l2.f6851a;
        }
        b(i8, i9);
    }

    public final boolean c() {
        f();
        return this.f6804b == l2.f6852b;
    }

    public final boolean d() {
        f();
        return this.f6804b == l2.f6853c;
    }

    public final void e() {
        b(l2.f6852b, l2.f6853c);
    }
}
