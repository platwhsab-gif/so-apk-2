package z1;

import a2.h;
import a2.l;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import o2.h0;
import p2.m0;
import p2.v;
import u1.e0;
import u1.p0;
import u1.q0;
import u1.u;
import u1.w0;
import u1.y0;
import v0.i3;
import v0.r1;
import w0.u1;
import z1.p;

/* loaded from: classes.dex */
public final class k implements u, p.b, l.b {
    private int C;
    private q0 D;

    /* renamed from: g, reason: collision with root package name */
    private final h f19280g;

    /* renamed from: h, reason: collision with root package name */
    private final a2.l f19281h;

    /* renamed from: i, reason: collision with root package name */
    private final g f19282i;

    /* renamed from: j, reason: collision with root package name */
    private final o2.q0 f19283j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.l f19284k;

    /* renamed from: l, reason: collision with root package name */
    private final k.a f19285l;

    /* renamed from: m, reason: collision with root package name */
    private final h0 f19286m;

    /* renamed from: n, reason: collision with root package name */
    private final e0.a f19287n;

    /* renamed from: o, reason: collision with root package name */
    private final o2.b f19288o;

    /* renamed from: r, reason: collision with root package name */
    private final u1.i f19291r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f19292s;

    /* renamed from: t, reason: collision with root package name */
    private final int f19293t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f19294u;

    /* renamed from: v, reason: collision with root package name */
    private final u1 f19295v;

    /* renamed from: w, reason: collision with root package name */
    private u.a f19296w;

    /* renamed from: x, reason: collision with root package name */
    private int f19297x;

    /* renamed from: y, reason: collision with root package name */
    private y0 f19298y;

    /* renamed from: p, reason: collision with root package name */
    private final IdentityHashMap<p0, Integer> f19289p = new IdentityHashMap<>();

    /* renamed from: q, reason: collision with root package name */
    private final r f19290q = new r();

    /* renamed from: z, reason: collision with root package name */
    private p[] f19299z = new p[0];
    private p[] A = new p[0];
    private int[][] B = new int[0][];

    public k(h hVar, a2.l lVar, g gVar, o2.q0 q0Var, com.google.android.exoplayer2.drm.l lVar2, k.a aVar, h0 h0Var, e0.a aVar2, o2.b bVar, u1.i iVar, boolean z8, int i8, boolean z9, u1 u1Var) {
        this.f19280g = hVar;
        this.f19281h = lVar;
        this.f19282i = gVar;
        this.f19283j = q0Var;
        this.f19284k = lVar2;
        this.f19285l = aVar;
        this.f19286m = h0Var;
        this.f19287n = aVar2;
        this.f19288o = bVar;
        this.f19291r = iVar;
        this.f19292s = z8;
        this.f19293t = i8;
        this.f19294u = z9;
        this.f19295v = u1Var;
        this.D = iVar.a(new q0[0]);
    }

    private void o(long j8, List<h.a> list, List<p> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < list.size(); i8++) {
            String str = list.get(i8).f301d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z8 = true;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    if (m0.c(str, list.get(i9).f301d)) {
                        h.a aVar = list.get(i9);
                        arrayList3.add(Integer.valueOf(i9));
                        arrayList.add(aVar.f298a);
                        arrayList2.add(aVar.f299b);
                        z8 &= m0.K(aVar.f299b.f17535o, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                p pVarW = w(str2, 1, (Uri[]) arrayList.toArray((Uri[]) m0.k(new Uri[0])), (r1[]) arrayList2.toArray(new r1[0]), null, Collections.emptyList(), map, j8);
                list3.add(u2.d.k(arrayList3));
                list2.add(pVarW);
                if (this.f19292s && z8) {
                    pVarW.d0(new w0[]{new w0(str2, (r1[]) arrayList2.toArray(new r1[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void t(a2.h r21, long r22, java.util.List<z1.p> r24, java.util.List<int[]> r25, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r26) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.k.t(a2.h, long, java.util.List, java.util.List, java.util.Map):void");
    }

    private void v(long j8) {
        a2.h hVar = (a2.h) p2.a.e(this.f19281h.h());
        Map<String, DrmInitData> mapY = this.f19294u ? y(hVar.f297m) : Collections.emptyMap();
        boolean z8 = !hVar.f289e.isEmpty();
        List<h.a> list = hVar.f291g;
        List<h.a> list2 = hVar.f292h;
        this.f19297x = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z8) {
            t(hVar, j8, arrayList, arrayList2, mapY);
        }
        o(j8, list, arrayList, arrayList2, mapY);
        this.C = arrayList.size();
        int i8 = 0;
        while (i8 < list2.size()) {
            h.a aVar = list2.get(i8);
            String str = "subtitle:" + i8 + ":" + aVar.f301d;
            ArrayList arrayList3 = arrayList2;
            int i9 = i8;
            p pVarW = w(str, 3, new Uri[]{aVar.f298a}, new r1[]{aVar.f299b}, null, Collections.emptyList(), mapY, j8);
            arrayList3.add(new int[]{i9});
            arrayList.add(pVarW);
            pVarW.d0(new w0[]{new w0(str, aVar.f299b)}, 0, new int[0]);
            i8 = i9 + 1;
            arrayList2 = arrayList3;
        }
        this.f19299z = (p[]) arrayList.toArray(new p[0]);
        this.B = (int[][]) arrayList2.toArray(new int[0][]);
        this.f19297x = this.f19299z.length;
        for (int i10 = 0; i10 < this.C; i10++) {
            this.f19299z[i10].m0(true);
        }
        for (p pVar : this.f19299z) {
            pVar.B();
        }
        this.A = this.f19299z;
    }

    private p w(String str, int i8, Uri[] uriArr, r1[] r1VarArr, r1 r1Var, List<r1> list, Map<String, DrmInitData> map, long j8) {
        return new p(str, i8, this, new f(this.f19280g, this.f19281h, uriArr, r1VarArr, this.f19282i, this.f19283j, this.f19290q, list, this.f19295v), map, this.f19288o, j8, r1Var, this.f19284k, this.f19285l, this.f19286m, this.f19287n, this.f19293t);
    }

    private static r1 x(r1 r1Var, r1 r1Var2, boolean z8) {
        String str;
        Metadata metadata;
        int i8;
        int i9;
        int i10;
        String str2;
        String str3;
        if (r1Var2 != null) {
            str2 = r1Var2.f17535o;
            metadata = r1Var2.f17536p;
            int i11 = r1Var2.E;
            i9 = r1Var2.f17530j;
            int i12 = r1Var2.f17531k;
            String str4 = r1Var2.f17529i;
            str3 = r1Var2.f17528h;
            i10 = i11;
            i8 = i12;
            str = str4;
        } else {
            String strL = m0.L(r1Var.f17535o, 1);
            Metadata metadata2 = r1Var.f17536p;
            if (z8) {
                int i13 = r1Var.E;
                int i14 = r1Var.f17530j;
                int i15 = r1Var.f17531k;
                str = r1Var.f17529i;
                str2 = strL;
                str3 = r1Var.f17528h;
                i10 = i13;
                i9 = i14;
                metadata = metadata2;
                i8 = i15;
            } else {
                str = null;
                metadata = metadata2;
                i8 = 0;
                i9 = 0;
                i10 = -1;
                str2 = strL;
                str3 = null;
            }
        }
        return new r1.b().S(r1Var.f17527g).U(str3).K(r1Var.f17537q).e0(v.g(str2)).I(str2).X(metadata).G(z8 ? r1Var.f17532l : -1).Z(z8 ? r1Var.f17533m : -1).H(i10).g0(i9).c0(i8).V(str).E();
    }

    private static Map<String, DrmInitData> y(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i8 = 0;
        while (i8 < arrayList.size()) {
            DrmInitData drmInitDataG = list.get(i8);
            String str = drmInitDataG.f4429i;
            i8++;
            int i9 = i8;
            while (i9 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i9);
                if (TextUtils.equals(drmInitData.f4429i, str)) {
                    drmInitDataG = drmInitDataG.g(drmInitData);
                    arrayList.remove(i9);
                } else {
                    i9++;
                }
            }
            map.put(str, drmInitDataG);
        }
        return map;
    }

    private static r1 z(r1 r1Var) {
        String strL = m0.L(r1Var.f17535o, 2);
        return new r1.b().S(r1Var.f17527g).U(r1Var.f17528h).K(r1Var.f17537q).e0(v.g(strL)).I(strL).X(r1Var.f17536p).G(r1Var.f17532l).Z(r1Var.f17533m).j0(r1Var.f17543w).Q(r1Var.f17544x).P(r1Var.f17545y).g0(r1Var.f17530j).c0(r1Var.f17531k).E();
    }

    @Override // u1.q0.a
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void h(p pVar) {
        this.f19296w.h(this);
    }

    public void B() {
        this.f19281h.d(this);
        for (p pVar : this.f19299z) {
            pVar.f0();
        }
        this.f19296w = null;
    }

    @Override // u1.u, u1.q0
    public long a() {
        return this.D.a();
    }

    @Override // z1.p.b
    public void b() {
        int i8 = this.f19297x - 1;
        this.f19297x = i8;
        if (i8 > 0) {
            return;
        }
        int i9 = 0;
        for (p pVar : this.f19299z) {
            i9 += pVar.q().f17032g;
        }
        w0[] w0VarArr = new w0[i9];
        int i10 = 0;
        for (p pVar2 : this.f19299z) {
            int i11 = pVar2.q().f17032g;
            int i12 = 0;
            while (i12 < i11) {
                w0VarArr[i10] = pVar2.q().b(i12);
                i12++;
                i10++;
            }
        }
        this.f19298y = new y0(w0VarArr);
        this.f19296w.j(this);
    }

    @Override // u1.u, u1.q0
    public boolean c(long j8) {
        if (this.f19298y != null) {
            return this.D.c(j8);
        }
        for (p pVar : this.f19299z) {
            pVar.B();
        }
        return false;
    }

    @Override // a2.l.b
    public void d() {
        for (p pVar : this.f19299z) {
            pVar.b0();
        }
        this.f19296w.h(this);
    }

    @Override // u1.u, u1.q0
    public long e() {
        return this.D.e();
    }

    @Override // u1.u
    public long f(long j8, i3 i3Var) {
        for (p pVar : this.A) {
            if (pVar.R()) {
                return pVar.f(j8, i3Var);
            }
        }
        return j8;
    }

    @Override // u1.u, u1.q0
    public void g(long j8) {
        this.D.g(j8);
    }

    @Override // u1.u
    public void i(u.a aVar, long j8) {
        this.f19296w = aVar;
        this.f19281h.f(this);
        v(j8);
    }

    @Override // u1.u
    public void k() throws IOException {
        for (p pVar : this.f19299z) {
            pVar.k();
        }
    }

    @Override // u1.u
    public long l(long j8) {
        p[] pVarArr = this.A;
        if (pVarArr.length > 0) {
            boolean zI0 = pVarArr[0].i0(j8, false);
            int i8 = 1;
            while (true) {
                p[] pVarArr2 = this.A;
                if (i8 >= pVarArr2.length) {
                    break;
                }
                pVarArr2[i8].i0(j8, zI0);
                i8++;
            }
            if (zI0) {
                this.f19290q.b();
            }
        }
        return j8;
    }

    @Override // a2.l.b
    public boolean m(Uri uri, h0.c cVar, boolean z8) {
        boolean zA0 = true;
        for (p pVar : this.f19299z) {
            zA0 &= pVar.a0(uri, cVar, z8);
        }
        this.f19296w.h(this);
        return zA0;
    }

    @Override // u1.u, u1.q0
    public boolean n() {
        return this.D.n();
    }

    @Override // u1.u
    public long p() {
        return -9223372036854775807L;
    }

    @Override // u1.u
    public y0 q() {
        return (y0) p2.a.e(this.f19298y);
    }

    @Override // z1.p.b
    public void r(Uri uri) {
        this.f19281h.k(uri);
    }

    @Override // u1.u
    public void s(long j8, boolean z8) {
        for (p pVar : this.A) {
            pVar.s(j8, z8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // u1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long u(n2.t[] r22, boolean[] r23, u1.p0[] r24, boolean[] r25, long r26) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.k.u(n2.t[], boolean[], u1.p0[], boolean[], long):long");
    }
}
