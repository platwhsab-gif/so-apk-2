package com.google.android.exoplayer2.source.dash;

import java.io.IOException;
import p2.m0;
import u1.p0;
import v0.r1;
import v0.s1;
import y0.g;
import y1.f;

/* loaded from: classes.dex */
final class d implements p0 {

    /* renamed from: g, reason: collision with root package name */
    private final r1 f4764g;

    /* renamed from: i, reason: collision with root package name */
    private long[] f4766i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4767j;

    /* renamed from: k, reason: collision with root package name */
    private f f4768k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4769l;

    /* renamed from: m, reason: collision with root package name */
    private int f4770m;

    /* renamed from: h, reason: collision with root package name */
    private final p1.b f4765h = new p1.b();

    /* renamed from: n, reason: collision with root package name */
    private long f4771n = -9223372036854775807L;

    public d(f fVar, r1 r1Var, boolean z8) {
        this.f4764g = r1Var;
        this.f4768k = fVar;
        this.f4766i = fVar.f19058b;
        e(fVar, z8);
    }

    @Override // u1.p0
    public boolean F() {
        return true;
    }

    public String a() {
        return this.f4768k.a();
    }

    @Override // u1.p0
    public void b() throws IOException {
    }

    public void c(long j8) {
        int iE = m0.e(this.f4766i, j8, true, false);
        this.f4770m = iE;
        if (!(this.f4767j && iE == this.f4766i.length)) {
            j8 = -9223372036854775807L;
        }
        this.f4771n = j8;
    }

    @Override // u1.p0
    public int d(long j8) {
        int iMax = Math.max(this.f4770m, m0.e(this.f4766i, j8, true, false));
        int i8 = iMax - this.f4770m;
        this.f4770m = iMax;
        return i8;
    }

    public void e(f fVar, boolean z8) {
        int i8 = this.f4770m;
        long j8 = i8 == 0 ? -9223372036854775807L : this.f4766i[i8 - 1];
        this.f4767j = z8;
        this.f4768k = fVar;
        long[] jArr = fVar.f19058b;
        this.f4766i = jArr;
        long j9 = this.f4771n;
        if (j9 != -9223372036854775807L) {
            c(j9);
        } else if (j8 != -9223372036854775807L) {
            this.f4770m = m0.e(jArr, j8, false, false);
        }
    }

    @Override // u1.p0
    public int j(s1 s1Var, g gVar, int i8) {
        int i9 = this.f4770m;
        boolean z8 = i9 == this.f4766i.length;
        if (z8 && !this.f4767j) {
            gVar.t(4);
            return -4;
        }
        if ((i8 & 2) != 0 || !this.f4769l) {
            s1Var.f17629b = this.f4764g;
            this.f4769l = true;
            return -5;
        }
        if (z8) {
            return -3;
        }
        if ((i8 & 1) == 0) {
            this.f4770m = i9 + 1;
        }
        if ((i8 & 4) == 0) {
            byte[] bArrA = this.f4765h.a(this.f4768k.f19057a[i9]);
            gVar.v(bArrA.length);
            gVar.f18988i.put(bArrA);
        }
        gVar.f18990k = this.f4766i[i9];
        gVar.t(1);
        return -4;
    }
}
