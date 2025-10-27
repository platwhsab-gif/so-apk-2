package com.google.android.exoplayer2.source.smoothstreaming;

import c2.a;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.l;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import java.io.IOException;
import java.util.ArrayList;
import n2.t;
import o2.h0;
import o2.j0;
import u1.e0;
import u1.p0;
import u1.q0;
import u1.u;
import u1.w0;
import u1.y0;
import v0.i3;
import v0.r1;
import w1.i;

/* loaded from: classes.dex */
final class c implements u, q0.a<i<b>> {

    /* renamed from: g, reason: collision with root package name */
    private final b.a f4856g;

    /* renamed from: h, reason: collision with root package name */
    private final o2.q0 f4857h;

    /* renamed from: i, reason: collision with root package name */
    private final j0 f4858i;

    /* renamed from: j, reason: collision with root package name */
    private final l f4859j;

    /* renamed from: k, reason: collision with root package name */
    private final k.a f4860k;

    /* renamed from: l, reason: collision with root package name */
    private final h0 f4861l;

    /* renamed from: m, reason: collision with root package name */
    private final e0.a f4862m;

    /* renamed from: n, reason: collision with root package name */
    private final o2.b f4863n;

    /* renamed from: o, reason: collision with root package name */
    private final y0 f4864o;

    /* renamed from: p, reason: collision with root package name */
    private final u1.i f4865p;

    /* renamed from: q, reason: collision with root package name */
    private u.a f4866q;

    /* renamed from: r, reason: collision with root package name */
    private c2.a f4867r;

    /* renamed from: s, reason: collision with root package name */
    private i<b>[] f4868s;

    /* renamed from: t, reason: collision with root package name */
    private q0 f4869t;

    public c(c2.a aVar, b.a aVar2, o2.q0 q0Var, u1.i iVar, l lVar, k.a aVar3, h0 h0Var, e0.a aVar4, j0 j0Var, o2.b bVar) {
        this.f4867r = aVar;
        this.f4856g = aVar2;
        this.f4857h = q0Var;
        this.f4858i = j0Var;
        this.f4859j = lVar;
        this.f4860k = aVar3;
        this.f4861l = h0Var;
        this.f4862m = aVar4;
        this.f4863n = bVar;
        this.f4865p = iVar;
        this.f4864o = m(aVar, lVar);
        i<b>[] iVarArrO = o(0);
        this.f4868s = iVarArrO;
        this.f4869t = iVar.a(iVarArrO);
    }

    private i<b> d(t tVar, long j8) {
        int iC = this.f4864o.c(tVar.a());
        return new i<>(this.f4867r.f3116f[iC].f3122a, null, null, this.f4856g.a(this.f4858i, this.f4867r, iC, tVar, this.f4857h), this, this.f4863n, j8, this.f4859j, this.f4860k, this.f4861l, this.f4862m);
    }

    private static y0 m(c2.a aVar, l lVar) {
        w0[] w0VarArr = new w0[aVar.f3116f.length];
        int i8 = 0;
        while (true) {
            a.b[] bVarArr = aVar.f3116f;
            if (i8 >= bVarArr.length) {
                return new y0(w0VarArr);
            }
            r1[] r1VarArr = bVarArr[i8].f3131j;
            r1[] r1VarArr2 = new r1[r1VarArr.length];
            for (int i9 = 0; i9 < r1VarArr.length; i9++) {
                r1 r1Var = r1VarArr[i9];
                r1VarArr2[i9] = r1Var.c(lVar.d(r1Var));
            }
            w0VarArr[i8] = new w0(Integer.toString(i8), r1VarArr2);
            i8++;
        }
    }

    private static i<b>[] o(int i8) {
        return new i[i8];
    }

    @Override // u1.u, u1.q0
    public long a() {
        return this.f4869t.a();
    }

    @Override // u1.u, u1.q0
    public boolean c(long j8) {
        return this.f4869t.c(j8);
    }

    @Override // u1.u, u1.q0
    public long e() {
        return this.f4869t.e();
    }

    @Override // u1.u
    public long f(long j8, i3 i3Var) {
        for (i<b> iVar : this.f4868s) {
            if (iVar.f18267g == 2) {
                return iVar.f(j8, i3Var);
            }
        }
        return j8;
    }

    @Override // u1.u, u1.q0
    public void g(long j8) {
        this.f4869t.g(j8);
    }

    @Override // u1.u
    public void i(u.a aVar, long j8) {
        this.f4866q = aVar;
        aVar.j(this);
    }

    @Override // u1.u
    public void k() throws IOException {
        this.f4858i.b();
    }

    @Override // u1.u
    public long l(long j8) {
        for (i<b> iVar : this.f4868s) {
            iVar.S(j8);
        }
        return j8;
    }

    @Override // u1.u, u1.q0
    public boolean n() {
        return this.f4869t.n();
    }

    @Override // u1.u
    public long p() {
        return -9223372036854775807L;
    }

    @Override // u1.u
    public y0 q() {
        return this.f4864o;
    }

    @Override // u1.u
    public void s(long j8, boolean z8) {
        for (i<b> iVar : this.f4868s) {
            iVar.s(j8, z8);
        }
    }

    @Override // u1.q0.a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void h(i<b> iVar) {
        this.f4866q.h(this);
    }

    @Override // u1.u
    public long u(t[] tVarArr, boolean[] zArr, p0[] p0VarArr, boolean[] zArr2, long j8) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < tVarArr.length; i8++) {
            if (p0VarArr[i8] != null) {
                i iVar = (i) p0VarArr[i8];
                if (tVarArr[i8] == null || !zArr[i8]) {
                    iVar.P();
                    p0VarArr[i8] = null;
                } else {
                    ((b) iVar.D()).c(tVarArr[i8]);
                    arrayList.add(iVar);
                }
            }
            if (p0VarArr[i8] == null && tVarArr[i8] != null) {
                i<b> iVarD = d(tVarArr[i8], j8);
                arrayList.add(iVarD);
                p0VarArr[i8] = iVarD;
                zArr2[i8] = true;
            }
        }
        i<b>[] iVarArrO = o(arrayList.size());
        this.f4868s = iVarArrO;
        arrayList.toArray(iVarArrO);
        this.f4869t = this.f4865p.a(this.f4868s);
        return j8;
    }

    public void v() {
        for (i<b> iVar : this.f4868s) {
            iVar.P();
        }
        this.f4866q = null;
    }

    public void w(c2.a aVar) {
        this.f4867r = aVar;
        for (i<b> iVar : this.f4868s) {
            ((b) iVar.D()).g(aVar);
        }
        this.f4866q.h(this);
    }
}
