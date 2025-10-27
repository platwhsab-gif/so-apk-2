package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import c2.a;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.smoothstreaming.a;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o2.h0;
import o2.i0;
import o2.j0;
import o2.k0;
import o2.l;
import o2.q0;
import o2.y;
import p2.m0;
import u1.e0;
import u1.i;
import u1.q;
import u1.t;
import u1.t0;
import u1.u;
import u1.x;
import v0.o1;
import v0.z1;
import z0.o;

/* loaded from: classes.dex */
public final class SsMediaSource extends u1.a implements i0.b<k0<c2.a>> {
    private l A;
    private i0 B;
    private j0 C;
    private q0 D;
    private long E;
    private c2.a F;
    private Handler G;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f4825n;

    /* renamed from: o, reason: collision with root package name */
    private final Uri f4826o;

    /* renamed from: p, reason: collision with root package name */
    private final z1.h f4827p;

    /* renamed from: q, reason: collision with root package name */
    private final z1 f4828q;

    /* renamed from: r, reason: collision with root package name */
    private final l.a f4829r;

    /* renamed from: s, reason: collision with root package name */
    private final b.a f4830s;

    /* renamed from: t, reason: collision with root package name */
    private final i f4831t;

    /* renamed from: u, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f4832u;

    /* renamed from: v, reason: collision with root package name */
    private final h0 f4833v;

    /* renamed from: w, reason: collision with root package name */
    private final long f4834w;

    /* renamed from: x, reason: collision with root package name */
    private final e0.a f4835x;

    /* renamed from: y, reason: collision with root package name */
    private final k0.a<? extends c2.a> f4836y;

    /* renamed from: z, reason: collision with root package name */
    private final ArrayList<c> f4837z;

    public static final class Factory implements x.a {

        /* renamed from: a, reason: collision with root package name */
        private final b.a f4838a;

        /* renamed from: b, reason: collision with root package name */
        private final l.a f4839b;

        /* renamed from: c, reason: collision with root package name */
        private i f4840c;

        /* renamed from: d, reason: collision with root package name */
        private o f4841d;

        /* renamed from: e, reason: collision with root package name */
        private h0 f4842e;

        /* renamed from: f, reason: collision with root package name */
        private long f4843f;

        /* renamed from: g, reason: collision with root package name */
        private k0.a<? extends c2.a> f4844g;

        public Factory(b.a aVar, l.a aVar2) {
            this.f4838a = (b.a) p2.a.e(aVar);
            this.f4839b = aVar2;
            this.f4841d = new com.google.android.exoplayer2.drm.i();
            this.f4842e = new y();
            this.f4843f = 30000L;
            this.f4840c = new u1.l();
        }

        public Factory(l.a aVar) {
            this(new a.C0075a(aVar), aVar);
        }

        public SsMediaSource a(z1 z1Var) {
            p2.a.e(z1Var.f17744h);
            k0.a bVar = this.f4844g;
            if (bVar == null) {
                bVar = new c2.b();
            }
            List<StreamKey> list = z1Var.f17744h.f17812e;
            return new SsMediaSource(z1Var, null, this.f4839b, !list.isEmpty() ? new t1.b(bVar, list) : bVar, this.f4838a, this.f4840c, this.f4841d.a(z1Var), this.f4842e, this.f4843f);
        }
    }

    static {
        o1.a("goog.exo.smoothstreaming");
    }

    private SsMediaSource(z1 z1Var, c2.a aVar, l.a aVar2, k0.a<? extends c2.a> aVar3, b.a aVar4, i iVar, com.google.android.exoplayer2.drm.l lVar, h0 h0Var, long j8) {
        p2.a.f(aVar == null || !aVar.f3114d);
        this.f4828q = z1Var;
        z1.h hVar = (z1.h) p2.a.e(z1Var.f17744h);
        this.f4827p = hVar;
        this.F = aVar;
        this.f4826o = hVar.f17808a.equals(Uri.EMPTY) ? null : m0.B(hVar.f17808a);
        this.f4829r = aVar2;
        this.f4836y = aVar3;
        this.f4830s = aVar4;
        this.f4831t = iVar;
        this.f4832u = lVar;
        this.f4833v = h0Var;
        this.f4834w = j8;
        this.f4835x = w(null);
        this.f4825n = aVar != null;
        this.f4837z = new ArrayList<>();
    }

    private void J() {
        t0 t0Var;
        for (int i8 = 0; i8 < this.f4837z.size(); i8++) {
            this.f4837z.get(i8).w(this.F);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (a.b bVar : this.F.f3116f) {
            if (bVar.f3132k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.f3132k - 1) + bVar.c(bVar.f3132k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j8 = this.F.f3114d ? -9223372036854775807L : 0L;
            c2.a aVar = this.F;
            boolean z8 = aVar.f3114d;
            t0Var = new t0(j8, 0L, 0L, 0L, true, z8, z8, aVar, this.f4828q);
        } else {
            c2.a aVar2 = this.F;
            if (aVar2.f3114d) {
                long j9 = aVar2.f3118h;
                if (j9 != -9223372036854775807L && j9 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j9);
                }
                long j10 = jMax2;
                long j11 = jMax - j10;
                long jB0 = j11 - m0.B0(this.f4834w);
                if (jB0 < 5000000) {
                    jB0 = Math.min(5000000L, j11 / 2);
                }
                t0Var = new t0(-9223372036854775807L, j11, j10, jB0, true, true, true, this.F, this.f4828q);
            } else {
                long j12 = aVar2.f3117g;
                long j13 = j12 != -9223372036854775807L ? j12 : jMax - jMax2;
                t0Var = new t0(jMax2 + j13, j13, jMax2, 0L, true, false, false, this.F, this.f4828q);
            }
        }
        D(t0Var);
    }

    private void K() {
        if (this.F.f3114d) {
            this.G.postDelayed(new Runnable() { // from class: b2.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2943g.L();
                }
            }, Math.max(0L, (this.E + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (this.B.i()) {
            return;
        }
        k0 k0Var = new k0(this.A, this.f4826o, 4, this.f4836y);
        this.f4835x.z(new q(k0Var.f15212a, k0Var.f15213b, this.B.n(k0Var, this, this.f4833v.c(k0Var.f15214c))), k0Var.f15214c);
    }

    @Override // u1.a
    protected void C(q0 q0Var) {
        this.D = q0Var;
        this.f4832u.D();
        this.f4832u.e(Looper.myLooper(), A());
        if (this.f4825n) {
            this.C = new j0.a();
            J();
            return;
        }
        this.A = this.f4829r.a();
        i0 i0Var = new i0("SsMediaSource");
        this.B = i0Var;
        this.C = i0Var;
        this.G = m0.w();
        L();
    }

    @Override // u1.a
    protected void E() {
        this.F = this.f4825n ? this.F : null;
        this.A = null;
        this.E = 0L;
        i0 i0Var = this.B;
        if (i0Var != null) {
            i0Var.l();
            this.B = null;
        }
        Handler handler = this.G;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.G = null;
        }
        this.f4832u.a();
    }

    @Override // o2.i0.b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void r(k0<c2.a> k0Var, long j8, long j9, boolean z8) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        this.f4833v.b(k0Var.f15212a);
        this.f4835x.q(qVar, k0Var.f15214c);
    }

    @Override // o2.i0.b
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public void m(k0<c2.a> k0Var, long j8, long j9) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        this.f4833v.b(k0Var.f15212a);
        this.f4835x.t(qVar, k0Var.f15214c);
        this.F = k0Var.e();
        this.E = j8 - j9;
        J();
        K();
    }

    @Override // o2.i0.b
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public i0.c t(k0<c2.a> k0Var, long j8, long j9, IOException iOException, int i8) {
        q qVar = new q(k0Var.f15212a, k0Var.f15213b, k0Var.f(), k0Var.d(), j8, j9, k0Var.b());
        long jA = this.f4833v.a(new h0.c(qVar, new t(k0Var.f15214c), iOException, i8));
        i0.c cVarH = jA == -9223372036854775807L ? i0.f15191g : i0.h(false, jA);
        boolean z8 = !cVarH.c();
        this.f4835x.x(qVar, k0Var.f15214c, iOException, z8);
        if (z8) {
            this.f4833v.b(k0Var.f15212a);
        }
        return cVarH;
    }

    @Override // u1.x
    public z1 g() {
        return this.f4828q;
    }

    @Override // u1.x
    public void j(u uVar) {
        ((c) uVar).v();
        this.f4837z.remove(uVar);
    }

    @Override // u1.x
    public void l() throws IOException {
        this.C.b();
    }

    @Override // u1.x
    public u p(x.b bVar, o2.b bVar2, long j8) {
        e0.a aVarW = w(bVar);
        c cVar = new c(this.F, this.f4830s, this.D, this.f4831t, this.f4832u, u(bVar), this.f4833v, aVarW, this.C, bVar2);
        this.f4837z.add(cVar);
        return cVar;
    }
}
