package v0;

import android.os.Handler;
import com.google.common.collect.q;
import u1.x;
import v0.r3;

/* loaded from: classes.dex */
final class i2 {

    /* renamed from: a, reason: collision with root package name */
    private final r3.b f17300a = new r3.b();

    /* renamed from: b, reason: collision with root package name */
    private final r3.d f17301b = new r3.d();

    /* renamed from: c, reason: collision with root package name */
    private final w0.a f17302c;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f17303d;

    /* renamed from: e, reason: collision with root package name */
    private long f17304e;

    /* renamed from: f, reason: collision with root package name */
    private int f17305f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f17306g;

    /* renamed from: h, reason: collision with root package name */
    private f2 f17307h;

    /* renamed from: i, reason: collision with root package name */
    private f2 f17308i;

    /* renamed from: j, reason: collision with root package name */
    private f2 f17309j;

    /* renamed from: k, reason: collision with root package name */
    private int f17310k;

    /* renamed from: l, reason: collision with root package name */
    private Object f17311l;

    /* renamed from: m, reason: collision with root package name */
    private long f17312m;

    public i2(w0.a aVar, Handler handler) {
        this.f17302c = aVar;
        this.f17303d = handler;
    }

    private static x.b A(r3 r3Var, Object obj, long j8, long j9, r3.d dVar, r3.b bVar) {
        r3Var.l(obj, bVar);
        r3Var.r(bVar.f17598i, dVar);
        int iF = r3Var.f(obj);
        Object objE = obj;
        while (bVar.f17599j == 0 && bVar.f() > 0 && bVar.t(bVar.r()) && bVar.h(0L) == -1) {
            int i8 = iF + 1;
            if (iF >= dVar.f17625v) {
                break;
            }
            r3Var.k(i8, bVar, true);
            objE = p2.a.e(bVar.f17597h);
            iF = i8;
        }
        r3Var.l(objE, bVar);
        int iH = bVar.h(j8);
        return iH == -1 ? new x.b(objE, j9, bVar.g(j8)) : new x.b(objE, iH, bVar.n(iH), j9);
    }

    private long C(r3 r3Var, Object obj) {
        int iF;
        int i8 = r3Var.l(obj, this.f17300a).f17598i;
        Object obj2 = this.f17311l;
        if (obj2 != null && (iF = r3Var.f(obj2)) != -1 && r3Var.j(iF, this.f17300a).f17598i == i8) {
            return this.f17312m;
        }
        f2 f2VarJ = this.f17307h;
        while (true) {
            if (f2VarJ == null) {
                f2VarJ = this.f17307h;
                while (f2VarJ != null) {
                    int iF2 = r3Var.f(f2VarJ.f17265b);
                    if (iF2 == -1 || r3Var.j(iF2, this.f17300a).f17598i != i8) {
                        f2VarJ = f2VarJ.j();
                    }
                }
                long j8 = this.f17304e;
                this.f17304e = 1 + j8;
                if (this.f17307h == null) {
                    this.f17311l = obj;
                    this.f17312m = j8;
                }
                return j8;
            }
            if (f2VarJ.f17265b.equals(obj)) {
                break;
            }
            f2VarJ = f2VarJ.j();
        }
        return f2VarJ.f17269f.f17281a.f17016d;
    }

    private boolean E(r3 r3Var) {
        f2 f2VarJ = this.f17307h;
        if (f2VarJ == null) {
            return true;
        }
        int iF = r3Var.f(f2VarJ.f17265b);
        while (true) {
            iF = r3Var.h(iF, this.f17300a, this.f17301b, this.f17305f, this.f17306g);
            while (f2VarJ.j() != null && !f2VarJ.f17269f.f17287g) {
                f2VarJ = f2VarJ.j();
            }
            f2 f2VarJ2 = f2VarJ.j();
            if (iF == -1 || f2VarJ2 == null || r3Var.f(f2VarJ2.f17265b) != iF) {
                break;
            }
            f2VarJ = f2VarJ2;
        }
        boolean z8 = z(f2VarJ);
        f2VarJ.f17269f = r(r3Var, f2VarJ.f17269f);
        return !z8;
    }

    private boolean d(long j8, long j9) {
        return j8 == -9223372036854775807L || j8 == j9;
    }

    private boolean e(g2 g2Var, g2 g2Var2) {
        return g2Var.f17282b == g2Var2.f17282b && g2Var.f17281a.equals(g2Var2.f17281a);
    }

    private g2 h(r2 r2Var) {
        return k(r2Var.f17574a, r2Var.f17575b, r2Var.f17576c, r2Var.f17592s);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private v0.g2 i(v0.r3 r20, v0.f2 r21, long r22) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.i2.i(v0.r3, v0.f2, long):v0.g2");
    }

    private g2 k(r3 r3Var, x.b bVar, long j8, long j9) {
        r3Var.l(bVar.f17013a, this.f17300a);
        boolean zB = bVar.b();
        Object obj = bVar.f17013a;
        return zB ? l(r3Var, obj, bVar.f17014b, bVar.f17015c, j8, bVar.f17016d) : m(r3Var, obj, j9, j8, bVar.f17016d);
    }

    private g2 l(r3 r3Var, Object obj, int i8, int i9, long j8, long j9) {
        x.b bVar = new x.b(obj, i8, i9, j9);
        long jE = r3Var.l(bVar.f17013a, this.f17300a).e(bVar.f17014b, bVar.f17015c);
        long j10 = i9 == this.f17300a.n(i8) ? this.f17300a.j() : 0L;
        return new g2(bVar, (jE == -9223372036854775807L || j10 < jE) ? j10 : Math.max(0L, jE - 1), j8, -9223372036854775807L, jE, this.f17300a.t(bVar.f17014b), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private v0.g2 m(v0.r3 r25, java.lang.Object r26, long r27, long r29, long r31) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            v0.r3$b r5 = r0.f17300a
            r1.l(r2, r5)
            v0.r3$b r5 = r0.f17300a
            int r5 = r5.g(r3)
            r6 = 1
            r7 = -1
            r8 = 0
            v0.r3$b r9 = r0.f17300a
            if (r5 != r7) goto L2d
            int r9 = r9.f()
            if (r9 <= 0) goto L4a
            v0.r3$b r9 = r0.f17300a
            int r10 = r9.r()
            boolean r9 = r9.t(r10)
            if (r9 == 0) goto L4a
            goto L48
        L2d:
            boolean r9 = r9.t(r5)
            if (r9 == 0) goto L4a
            v0.r3$b r9 = r0.f17300a
            long r9 = r9.i(r5)
            v0.r3$b r11 = r0.f17300a
            long r12 = r11.f17599j
            int r14 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r14 != 0) goto L4a
            boolean r9 = r11.s(r5)
            if (r9 == 0) goto L4a
            r5 = -1
        L48:
            r9 = 1
            goto L4b
        L4a:
            r9 = 0
        L4b:
            u1.x$b r11 = new u1.x$b
            r12 = r31
            r11.<init>(r2, r12, r5)
            boolean r2 = r0.s(r11)
            boolean r22 = r0.u(r1, r11)
            boolean r23 = r0.t(r1, r11, r2)
            if (r5 == r7) goto L6b
            v0.r3$b r1 = r0.f17300a
            boolean r1 = r1.t(r5)
            if (r1 == 0) goto L6b
            r20 = 1
            goto L6d
        L6b:
            r20 = 0
        L6d:
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r7) goto L7d
            v0.r3$b r1 = r0.f17300a
            long r14 = r1.i(r5)
        L7a:
            r16 = r14
            goto L86
        L7d:
            if (r9 == 0) goto L84
            v0.r3$b r1 = r0.f17300a
            long r14 = r1.f17599j
            goto L7a
        L84:
            r16 = r12
        L86:
            int r1 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r1 == 0) goto L94
            r14 = -9223372036854775808
            int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r1 != 0) goto L91
            goto L94
        L91:
            r18 = r16
            goto L9a
        L94:
            v0.r3$b r1 = r0.f17300a
            long r14 = r1.f17599j
            r18 = r14
        L9a:
            int r1 = (r18 > r12 ? 1 : (r18 == r12 ? 0 : -1))
            if (r1 == 0) goto Lb1
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 < 0) goto Lb1
            if (r23 != 0) goto La8
            if (r9 != 0) goto La7
            goto La8
        La7:
            r6 = 0
        La8:
            r3 = 0
            long r5 = (long) r6
            long r5 = r18 - r5
            long r3 = java.lang.Math.max(r3, r5)
        Lb1:
            r12 = r3
            v0.g2 r1 = new v0.g2
            r10 = r1
            r14 = r29
            r21 = r2
            r10.<init>(r11, r12, r14, r16, r18, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.i2.m(v0.r3, java.lang.Object, long, long, long):v0.g2");
    }

    private long n(r3 r3Var, Object obj, int i8) {
        r3Var.l(obj, this.f17300a);
        long jI = this.f17300a.i(i8);
        return jI == Long.MIN_VALUE ? this.f17300a.f17599j : jI + this.f17300a.l(i8);
    }

    private boolean s(x.b bVar) {
        return !bVar.b() && bVar.f17017e == -1;
    }

    private boolean t(r3 r3Var, x.b bVar, boolean z8) {
        int iF = r3Var.f(bVar.f17013a);
        return !r3Var.r(r3Var.j(iF, this.f17300a).f17598i, this.f17301b).f17618o && r3Var.v(iF, this.f17300a, this.f17301b, this.f17305f, this.f17306g) && z8;
    }

    private boolean u(r3 r3Var, x.b bVar) {
        if (s(bVar)) {
            return r3Var.r(r3Var.l(bVar.f17013a, this.f17300a).f17598i, this.f17301b).f17625v == r3Var.f(bVar.f17013a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(q.a aVar, x.b bVar) {
        this.f17302c.C(aVar.h(), bVar);
    }

    private void x() {
        final q.a aVarL = com.google.common.collect.q.l();
        for (f2 f2VarJ = this.f17307h; f2VarJ != null; f2VarJ = f2VarJ.j()) {
            aVarL.a(f2VarJ.f17269f.f17281a);
        }
        f2 f2Var = this.f17308i;
        final x.b bVar = f2Var == null ? null : f2Var.f17269f.f17281a;
        this.f17303d.post(new Runnable() { // from class: v0.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f17295g.w(aVarL, bVar);
            }
        });
    }

    public x.b B(r3 r3Var, Object obj, long j8) {
        long jC = C(r3Var, obj);
        r3Var.l(obj, this.f17300a);
        r3Var.r(this.f17300a.f17598i, this.f17301b);
        boolean z8 = false;
        for (int iF = r3Var.f(obj); iF >= this.f17301b.f17624u; iF--) {
            r3Var.k(iF, this.f17300a, true);
            boolean z9 = this.f17300a.f() > 0;
            z8 |= z9;
            r3.b bVar = this.f17300a;
            if (bVar.h(bVar.f17599j) != -1) {
                obj = p2.a.e(this.f17300a.f17597h);
            }
            if (z8 && (!z9 || this.f17300a.f17599j != 0)) {
                break;
            }
        }
        return A(r3Var, obj, j8, jC, this.f17301b, this.f17300a);
    }

    public boolean D() {
        f2 f2Var = this.f17309j;
        return f2Var == null || (!f2Var.f17269f.f17289i && f2Var.q() && this.f17309j.f17269f.f17285e != -9223372036854775807L && this.f17310k < 100);
    }

    public boolean F(r3 r3Var, long j8, long j9) {
        g2 g2VarR;
        f2 f2VarJ = this.f17307h;
        f2 f2Var = null;
        while (f2VarJ != null) {
            g2 g2Var = f2VarJ.f17269f;
            if (f2Var != null) {
                g2 g2VarI = i(r3Var, f2Var, j8);
                if (g2VarI != null && e(g2Var, g2VarI)) {
                    g2VarR = g2VarI;
                }
                return !z(f2Var);
            }
            g2VarR = r(r3Var, g2Var);
            f2VarJ.f17269f = g2VarR.a(g2Var.f17283c);
            if (!d(g2Var.f17285e, g2VarR.f17285e)) {
                f2VarJ.A();
                long j10 = g2VarR.f17285e;
                return (z(f2VarJ) || (f2VarJ == this.f17308i && !f2VarJ.f17269f.f17286f && ((j9 > Long.MIN_VALUE ? 1 : (j9 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j9 > ((j10 > (-9223372036854775807L) ? 1 : (j10 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : f2VarJ.z(j10)) ? 1 : (j9 == ((j10 > (-9223372036854775807L) ? 1 : (j10 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : f2VarJ.z(j10)) ? 0 : -1)) >= 0))) ? false : true;
            }
            f2Var = f2VarJ;
            f2VarJ = f2VarJ.j();
        }
        return true;
    }

    public boolean G(r3 r3Var, int i8) {
        this.f17305f = i8;
        return E(r3Var);
    }

    public boolean H(r3 r3Var, boolean z8) {
        this.f17306g = z8;
        return E(r3Var);
    }

    public f2 b() {
        f2 f2Var = this.f17307h;
        if (f2Var == null) {
            return null;
        }
        if (f2Var == this.f17308i) {
            this.f17308i = f2Var.j();
        }
        this.f17307h.t();
        int i8 = this.f17310k - 1;
        this.f17310k = i8;
        if (i8 == 0) {
            this.f17309j = null;
            f2 f2Var2 = this.f17307h;
            this.f17311l = f2Var2.f17265b;
            this.f17312m = f2Var2.f17269f.f17281a.f17016d;
        }
        this.f17307h = this.f17307h.j();
        x();
        return this.f17307h;
    }

    public f2 c() {
        f2 f2Var = this.f17308i;
        p2.a.f((f2Var == null || f2Var.j() == null) ? false : true);
        this.f17308i = this.f17308i.j();
        x();
        return this.f17308i;
    }

    public void f() {
        if (this.f17310k == 0) {
            return;
        }
        f2 f2VarJ = (f2) p2.a.h(this.f17307h);
        this.f17311l = f2VarJ.f17265b;
        this.f17312m = f2VarJ.f17269f.f17281a.f17016d;
        while (f2VarJ != null) {
            f2VarJ.t();
            f2VarJ = f2VarJ.j();
        }
        this.f17307h = null;
        this.f17309j = null;
        this.f17308i = null;
        this.f17310k = 0;
        x();
    }

    public f2 g(f3[] f3VarArr, n2.c0 c0Var, o2.b bVar, l2 l2Var, g2 g2Var, n2.d0 d0Var) {
        f2 f2Var = this.f17309j;
        f2 f2Var2 = new f2(f3VarArr, f2Var == null ? 1000000000000L : (f2Var.l() + this.f17309j.f17269f.f17285e) - g2Var.f17282b, c0Var, bVar, l2Var, g2Var, d0Var);
        f2 f2Var3 = this.f17309j;
        if (f2Var3 != null) {
            f2Var3.w(f2Var2);
        } else {
            this.f17307h = f2Var2;
            this.f17308i = f2Var2;
        }
        this.f17311l = null;
        this.f17309j = f2Var2;
        this.f17310k++;
        x();
        return f2Var2;
    }

    public f2 j() {
        return this.f17309j;
    }

    public g2 o(long j8, r2 r2Var) {
        f2 f2Var = this.f17309j;
        return f2Var == null ? h(r2Var) : i(r2Var.f17574a, f2Var, j8);
    }

    public f2 p() {
        return this.f17307h;
    }

    public f2 q() {
        return this.f17308i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public v0.g2 r(v0.r3 r19, v0.g2 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            u1.x$b r3 = r2.f17281a
            boolean r12 = r0.s(r3)
            boolean r13 = r0.u(r1, r3)
            boolean r14 = r0.t(r1, r3, r12)
            u1.x$b r4 = r2.f17281a
            java.lang.Object r4 = r4.f17013a
            v0.r3$b r5 = r0.f17300a
            r1.l(r4, r5)
            boolean r1 = r3.b()
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L35
            int r1 = r3.f17017e
            if (r1 != r4) goto L2e
            goto L35
        L2e:
            v0.r3$b r7 = r0.f17300a
            long r7 = r7.i(r1)
            goto L36
        L35:
            r7 = r5
        L36:
            boolean r1 = r3.b()
            if (r1 == 0) goto L48
            v0.r3$b r1 = r0.f17300a
            int r5 = r3.f17014b
            int r6 = r3.f17015c
            long r5 = r1.e(r5, r6)
        L46:
            r9 = r5
            goto L5c
        L48:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 == 0) goto L55
            r5 = -9223372036854775808
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L53
            goto L55
        L53:
            r9 = r7
            goto L5c
        L55:
            v0.r3$b r1 = r0.f17300a
            long r5 = r1.m()
            goto L46
        L5c:
            boolean r1 = r3.b()
            if (r1 == 0) goto L6c
            v0.r3$b r1 = r0.f17300a
            int r4 = r3.f17014b
            boolean r1 = r1.t(r4)
            r11 = r1
            goto L7d
        L6c:
            int r1 = r3.f17017e
            if (r1 == r4) goto L7b
            v0.r3$b r4 = r0.f17300a
            boolean r1 = r4.t(r1)
            if (r1 == 0) goto L7b
            r1 = 1
            r11 = 1
            goto L7d
        L7b:
            r1 = 0
            r11 = 0
        L7d:
            v0.g2 r15 = new v0.g2
            long r4 = r2.f17282b
            long r1 = r2.f17283c
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.i2.r(v0.r3, v0.g2):v0.g2");
    }

    public boolean v(u1.u uVar) {
        f2 f2Var = this.f17309j;
        return f2Var != null && f2Var.f17264a == uVar;
    }

    public void y(long j8) {
        f2 f2Var = this.f17309j;
        if (f2Var != null) {
            f2Var.s(j8);
        }
    }

    public boolean z(f2 f2Var) {
        boolean z8 = false;
        p2.a.f(f2Var != null);
        if (f2Var.equals(this.f17309j)) {
            return false;
        }
        this.f17309j = f2Var;
        while (f2Var.j() != null) {
            f2Var = f2Var.j();
            if (f2Var == this.f17308i) {
                this.f17308i = this.f17307h;
                z8 = true;
            }
            f2Var.t();
            this.f17310k--;
        }
        this.f17309j.w(null);
        x();
        return z8;
    }
}
