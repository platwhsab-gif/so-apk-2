package com.google.android.exoplayer2.source.hls;

import a2.e;
import a2.g;
import a2.k;
import a2.l;
import android.os.Looper;
import com.google.android.exoplayer2.offline.StreamKey;
import java.io.IOException;
import java.util.List;
import o2.b;
import o2.h0;
import o2.l;
import o2.q0;
import o2.y;
import p2.m0;
import u1.e0;
import u1.i;
import u1.t0;
import u1.u;
import u1.x;
import v0.o1;
import v0.z1;
import z0.o;
import z1.c;
import z1.g;
import z1.h;

/* loaded from: classes.dex */
public final class HlsMediaSource extends u1.a implements l.e {
    private q0 A;

    /* renamed from: n, reason: collision with root package name */
    private final h f4789n;

    /* renamed from: o, reason: collision with root package name */
    private final z1.h f4790o;

    /* renamed from: p, reason: collision with root package name */
    private final g f4791p;

    /* renamed from: q, reason: collision with root package name */
    private final i f4792q;

    /* renamed from: r, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f4793r;

    /* renamed from: s, reason: collision with root package name */
    private final h0 f4794s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f4795t;

    /* renamed from: u, reason: collision with root package name */
    private final int f4796u;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f4797v;

    /* renamed from: w, reason: collision with root package name */
    private final l f4798w;

    /* renamed from: x, reason: collision with root package name */
    private final long f4799x;

    /* renamed from: y, reason: collision with root package name */
    private final z1 f4800y;

    /* renamed from: z, reason: collision with root package name */
    private z1.g f4801z;

    public static final class Factory implements x.a {

        /* renamed from: a, reason: collision with root package name */
        private final g f4802a;

        /* renamed from: b, reason: collision with root package name */
        private h f4803b;

        /* renamed from: c, reason: collision with root package name */
        private k f4804c;

        /* renamed from: d, reason: collision with root package name */
        private l.a f4805d;

        /* renamed from: e, reason: collision with root package name */
        private i f4806e;

        /* renamed from: f, reason: collision with root package name */
        private o f4807f;

        /* renamed from: g, reason: collision with root package name */
        private h0 f4808g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f4809h;

        /* renamed from: i, reason: collision with root package name */
        private int f4810i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f4811j;

        /* renamed from: k, reason: collision with root package name */
        private long f4812k;

        public Factory(l.a aVar) {
            this(new c(aVar));
        }

        public Factory(g gVar) {
            this.f4802a = (g) p2.a.e(gVar);
            this.f4807f = new com.google.android.exoplayer2.drm.i();
            this.f4804c = new a2.a();
            this.f4805d = a2.c.f213v;
            this.f4803b = h.f19263a;
            this.f4808g = new y();
            this.f4806e = new u1.l();
            this.f4810i = 1;
            this.f4812k = -9223372036854775807L;
            this.f4809h = true;
        }

        public HlsMediaSource a(z1 z1Var) {
            p2.a.e(z1Var.f17744h);
            k eVar = this.f4804c;
            List<StreamKey> list = z1Var.f17744h.f17812e;
            if (!list.isEmpty()) {
                eVar = new e(eVar, list);
            }
            g gVar = this.f4802a;
            h hVar = this.f4803b;
            i iVar = this.f4806e;
            com.google.android.exoplayer2.drm.l lVarA = this.f4807f.a(z1Var);
            h0 h0Var = this.f4808g;
            return new HlsMediaSource(z1Var, gVar, hVar, iVar, lVarA, h0Var, this.f4805d.a(this.f4802a, h0Var, eVar), this.f4812k, this.f4809h, this.f4810i, this.f4811j);
        }
    }

    static {
        o1.a("goog.exo.hls");
    }

    private HlsMediaSource(z1 z1Var, g gVar, h hVar, i iVar, com.google.android.exoplayer2.drm.l lVar, h0 h0Var, a2.l lVar2, long j8, boolean z8, int i8, boolean z9) {
        this.f4790o = (z1.h) p2.a.e(z1Var.f17744h);
        this.f4800y = z1Var;
        this.f4801z = z1Var.f17746j;
        this.f4791p = gVar;
        this.f4789n = hVar;
        this.f4792q = iVar;
        this.f4793r = lVar;
        this.f4794s = h0Var;
        this.f4798w = lVar2;
        this.f4799x = j8;
        this.f4795t = z8;
        this.f4796u = i8;
        this.f4797v = z9;
    }

    private t0 F(a2.g gVar, long j8, long j9, com.google.android.exoplayer2.source.hls.a aVar) {
        long jE = gVar.f249h - this.f4798w.e();
        long j10 = gVar.f256o ? jE + gVar.f262u : -9223372036854775807L;
        long J = J(gVar);
        long j11 = this.f4801z.f17798g;
        M(gVar, m0.r(j11 != -9223372036854775807L ? m0.B0(j11) : L(gVar, J), J, gVar.f262u + J));
        return new t0(j8, j9, -9223372036854775807L, j10, gVar.f262u, jE, K(gVar, J), true, !gVar.f256o, gVar.f245d == 2 && gVar.f247f, aVar, this.f4800y, this.f4801z);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private u1.t0 G(a2.g r25, long r26, long r28, com.google.android.exoplayer2.source.hls.a r30) {
        /*
            r24 = this;
            r0 = r25
            long r1 = r0.f246e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L2f
            java.util.List<a2.g$d> r1 = r0.f259r
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L2f
        L16:
            boolean r1 = r0.f248g
            if (r1 != 0) goto L2c
            long r1 = r0.f246e
            long r3 = r0.f262u
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L23
            goto L2c
        L23:
            java.util.List<a2.g$d> r3 = r0.f259r
            a2.g$d r1 = I(r3, r1)
            long r1 = r1.f275k
            goto L31
        L2c:
            long r1 = r0.f246e
            goto L31
        L2f:
            r1 = 0
        L31:
            r16 = r1
            u1.t0 r1 = new u1.t0
            r3 = r1
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r10 = r0.f262u
            r12 = r10
            r14 = 0
            r18 = 1
            r19 = 0
            r20 = 1
            r0 = r24
            v0.z1 r2 = r0.f4800y
            r22 = r2
            r23 = 0
            r4 = r26
            r6 = r28
            r21 = r30
            r3.<init>(r4, r6, r8, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaSource.G(a2.g, long, long, com.google.android.exoplayer2.source.hls.a):u1.t0");
    }

    private static g.b H(List<g.b> list, long j8) {
        g.b bVar = null;
        for (int i8 = 0; i8 < list.size(); i8++) {
            g.b bVar2 = list.get(i8);
            long j9 = bVar2.f275k;
            if (j9 > j8 || !bVar2.f264r) {
                if (j9 > j8) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    private static g.d I(List<g.d> list, long j8) {
        return list.get(m0.f(list, Long.valueOf(j8), true, true));
    }

    private long J(a2.g gVar) {
        if (gVar.f257p) {
            return m0.B0(m0.a0(this.f4799x)) - gVar.e();
        }
        return 0L;
    }

    private long K(a2.g gVar, long j8) {
        long jB0 = gVar.f246e;
        if (jB0 == -9223372036854775807L) {
            jB0 = (gVar.f262u + j8) - m0.B0(this.f4801z.f17798g);
        }
        if (gVar.f248g) {
            return jB0;
        }
        g.b bVarH = H(gVar.f260s, jB0);
        if (bVarH != null) {
            return bVarH.f275k;
        }
        if (gVar.f259r.isEmpty()) {
            return 0L;
        }
        g.d dVarI = I(gVar.f259r, jB0);
        g.b bVarH2 = H(dVarI.f270s, jB0);
        return bVarH2 != null ? bVarH2.f275k : dVarI.f275k;
    }

    private static long L(a2.g gVar, long j8) {
        long j9;
        g.f fVar = gVar.f263v;
        long j10 = gVar.f246e;
        if (j10 != -9223372036854775807L) {
            j9 = gVar.f262u - j10;
        } else {
            long j11 = fVar.f285d;
            if (j11 == -9223372036854775807L || gVar.f255n == -9223372036854775807L) {
                long j12 = fVar.f284c;
                j9 = j12 != -9223372036854775807L ? j12 : gVar.f254m * 3;
            } else {
                j9 = j11;
            }
        }
        return j9 + j8;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void M(a2.g r6, long r7) {
        /*
            r5 = this;
            v0.z1 r0 = r5.f4800y
            v0.z1$g r0 = r0.f17746j
            float r1 = r0.f17801j
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L28
            float r0 = r0.f17802k
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L28
            a2.g$f r6 = r6.f263v
            long r0 = r6.f284c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L28
            long r0 = r6.f285d
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L28
            r6 = 1
            goto L29
        L28:
            r6 = 0
        L29:
            v0.z1$g$a r0 = new v0.z1$g$a
            r0.<init>()
            long r7 = p2.m0.Y0(r7)
            v0.z1$g$a r7 = r0.k(r7)
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L3d
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L41
        L3d:
            v0.z1$g r0 = r5.f4801z
            float r0 = r0.f17801j
        L41:
            v0.z1$g$a r7 = r7.j(r0)
            if (r6 == 0) goto L48
            goto L4c
        L48:
            v0.z1$g r6 = r5.f4801z
            float r8 = r6.f17802k
        L4c:
            v0.z1$g$a r6 = r7.h(r8)
            v0.z1$g r6 = r6.f()
            r5.f4801z = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaSource.M(a2.g, long):void");
    }

    @Override // u1.a
    protected void C(q0 q0Var) {
        this.A = q0Var;
        this.f4793r.D();
        this.f4793r.e((Looper) p2.a.e(Looper.myLooper()), A());
        this.f4798w.a(this.f4790o.f17808a, w(null), this);
    }

    @Override // u1.a
    protected void E() {
        this.f4798w.stop();
        this.f4793r.a();
    }

    @Override // u1.x
    public z1 g() {
        return this.f4800y;
    }

    @Override // u1.x
    public void j(u uVar) {
        ((z1.k) uVar).B();
    }

    @Override // u1.x
    public void l() throws IOException {
        this.f4798w.j();
    }

    @Override // u1.x
    public u p(x.b bVar, b bVar2, long j8) {
        e0.a aVarW = w(bVar);
        return new z1.k(this.f4789n, this.f4798w, this.f4791p, this.A, this.f4793r, u(bVar), this.f4794s, aVarW, bVar2, this.f4792q, this.f4795t, this.f4796u, this.f4797v, A());
    }

    @Override // a2.l.e
    public void q(a2.g gVar) {
        long jY0 = gVar.f257p ? m0.Y0(gVar.f249h) : -9223372036854775807L;
        int i8 = gVar.f245d;
        long j8 = (i8 == 2 || i8 == 1) ? jY0 : -9223372036854775807L;
        com.google.android.exoplayer2.source.hls.a aVar = new com.google.android.exoplayer2.source.hls.a((a2.h) p2.a.e(this.f4798w.h()), gVar);
        D(this.f4798w.g() ? F(gVar, j8, jY0, aVar) : G(gVar, j8, jY0, aVar));
    }
}
