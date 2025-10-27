package v0;

import android.os.Handler;
import com.google.android.exoplayer2.drm.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import u1.e0;
import u1.r0;
import u1.x;

/* loaded from: classes.dex */
final class l2 {

    /* renamed from: a, reason: collision with root package name */
    private final w0.u1 f17386a;

    /* renamed from: e, reason: collision with root package name */
    private final d f17390e;

    /* renamed from: f, reason: collision with root package name */
    private final e0.a f17391f;

    /* renamed from: g, reason: collision with root package name */
    private final k.a f17392g;

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<c, b> f17393h;

    /* renamed from: i, reason: collision with root package name */
    private final Set<c> f17394i;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17396k;

    /* renamed from: l, reason: collision with root package name */
    private o2.q0 f17397l;

    /* renamed from: j, reason: collision with root package name */
    private u1.r0 f17395j = new r0.a(0);

    /* renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<u1.u, c> f17388c = new IdentityHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final Map<Object, c> f17389d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final List<c> f17387b = new ArrayList();

    private final class a implements u1.e0, com.google.android.exoplayer2.drm.k {

        /* renamed from: g, reason: collision with root package name */
        private final c f17398g;

        /* renamed from: h, reason: collision with root package name */
        private e0.a f17399h;

        /* renamed from: i, reason: collision with root package name */
        private k.a f17400i;

        public a(c cVar) {
            this.f17399h = l2.this.f17391f;
            this.f17400i = l2.this.f17392g;
            this.f17398g = cVar;
        }

        private boolean b(int i8, x.b bVar) {
            x.b bVarN;
            if (bVar != null) {
                bVarN = l2.n(this.f17398g, bVar);
                if (bVarN == null) {
                    return false;
                }
            } else {
                bVarN = null;
            }
            int iR = l2.r(this.f17398g, i8);
            e0.a aVar = this.f17399h;
            if (aVar.f16766a != iR || !p2.m0.c(aVar.f16767b, bVarN)) {
                this.f17399h = l2.this.f17391f.F(iR, bVarN, 0L);
            }
            k.a aVar2 = this.f17400i;
            if (aVar2.f4521a == iR && p2.m0.c(aVar2.f4522b, bVarN)) {
                return true;
            }
            this.f17400i = l2.this.f17392g.u(iR, bVarN);
            return true;
        }

        @Override // u1.e0
        public void F(int i8, x.b bVar, u1.q qVar, u1.t tVar) {
            if (b(i8, bVar)) {
                this.f17399h.v(qVar, tVar);
            }
        }

        @Override // u1.e0
        public void G(int i8, x.b bVar, u1.q qVar, u1.t tVar) {
            if (b(i8, bVar)) {
                this.f17399h.s(qVar, tVar);
            }
        }

        @Override // u1.e0
        public void O(int i8, x.b bVar, u1.t tVar) {
            if (b(i8, bVar)) {
                this.f17399h.j(tVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void R(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f17400i.i();
            }
        }

        @Override // u1.e0
        public void S(int i8, x.b bVar, u1.q qVar, u1.t tVar) {
            if (b(i8, bVar)) {
                this.f17399h.B(qVar, tVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void W(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f17400i.h();
            }
        }

        @Override // u1.e0
        public void a0(int i8, x.b bVar, u1.q qVar, u1.t tVar, IOException iOException, boolean z8) {
            if (b(i8, bVar)) {
                this.f17399h.y(qVar, tVar, iOException, z8);
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void g0(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f17400i.j();
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void h0(int i8, x.b bVar) {
            if (b(i8, bVar)) {
                this.f17400i.m();
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public /* synthetic */ void i0(int i8, x.b bVar) {
            z0.e.a(this, i8, bVar);
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void j0(int i8, x.b bVar, int i9) {
            if (b(i8, bVar)) {
                this.f17400i.k(i9);
            }
        }

        @Override // u1.e0
        public void k0(int i8, x.b bVar, u1.t tVar) {
            if (b(i8, bVar)) {
                this.f17399h.E(tVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.k
        public void p0(int i8, x.b bVar, Exception exc) {
            if (b(i8, bVar)) {
                this.f17400i.l(exc);
            }
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final u1.x f17402a;

        /* renamed from: b, reason: collision with root package name */
        public final x.c f17403b;

        /* renamed from: c, reason: collision with root package name */
        public final a f17404c;

        public b(u1.x xVar, x.c cVar, a aVar) {
            this.f17402a = xVar;
            this.f17403b = cVar;
            this.f17404c = aVar;
        }
    }

    static final class c implements j2 {

        /* renamed from: a, reason: collision with root package name */
        public final u1.s f17405a;

        /* renamed from: d, reason: collision with root package name */
        public int f17408d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f17409e;

        /* renamed from: c, reason: collision with root package name */
        public final List<x.b> f17407c = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final Object f17406b = new Object();

        public c(u1.x xVar, boolean z8) {
            this.f17405a = new u1.s(xVar, z8);
        }

        @Override // v0.j2
        public Object a() {
            return this.f17406b;
        }

        @Override // v0.j2
        public r3 b() {
            return this.f17405a.T();
        }

        public void c(int i8) {
            this.f17408d = i8;
            this.f17409e = false;
            this.f17407c.clear();
        }
    }

    public interface d {
        void d();
    }

    public l2(d dVar, w0.a aVar, Handler handler, w0.u1 u1Var) {
        this.f17386a = u1Var;
        this.f17390e = dVar;
        e0.a aVar2 = new e0.a();
        this.f17391f = aVar2;
        k.a aVar3 = new k.a();
        this.f17392g = aVar3;
        this.f17393h = new HashMap<>();
        this.f17394i = new HashSet();
        aVar2.g(handler, aVar);
        aVar3.g(handler, aVar);
    }

    private void B(int i8, int i9) {
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            c cVarRemove = this.f17387b.remove(i10);
            this.f17389d.remove(cVarRemove.f17406b);
            g(i10, -cVarRemove.f17405a.T().t());
            cVarRemove.f17409e = true;
            if (this.f17396k) {
                u(cVarRemove);
            }
        }
    }

    private void g(int i8, int i9) {
        while (i8 < this.f17387b.size()) {
            this.f17387b.get(i8).f17408d += i9;
            i8++;
        }
    }

    private void j(c cVar) {
        b bVar = this.f17393h.get(cVar);
        if (bVar != null) {
            bVar.f17402a.d(bVar.f17403b);
        }
    }

    private void k() {
        Iterator<c> it = this.f17394i.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f17407c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f17394i.add(cVar);
        b bVar = this.f17393h.get(cVar);
        if (bVar != null) {
            bVar.f17402a.a(bVar.f17403b);
        }
    }

    private static Object m(Object obj) {
        return v0.a.A(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x.b n(c cVar, x.b bVar) {
        for (int i8 = 0; i8 < cVar.f17407c.size(); i8++) {
            if (cVar.f17407c.get(i8).f17016d == bVar.f17016d) {
                return bVar.c(p(cVar, bVar.f17013a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return v0.a.B(obj);
    }

    private static Object p(c cVar, Object obj) {
        return v0.a.D(cVar.f17406b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(c cVar, int i8) {
        return i8 + cVar.f17408d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(u1.x xVar, r3 r3Var) {
        this.f17390e.d();
    }

    private void u(c cVar) {
        if (cVar.f17409e && cVar.f17407c.isEmpty()) {
            b bVar = (b) p2.a.e(this.f17393h.remove(cVar));
            bVar.f17402a.f(bVar.f17403b);
            bVar.f17402a.b(bVar.f17404c);
            bVar.f17402a.k(bVar.f17404c);
            this.f17394i.remove(cVar);
        }
    }

    private void x(c cVar) {
        u1.s sVar = cVar.f17405a;
        x.c cVar2 = new x.c() { // from class: v0.k2
            @Override // u1.x.c
            public final void a(u1.x xVar, r3 r3Var) {
                this.f17360a.t(xVar, r3Var);
            }
        };
        a aVar = new a(cVar);
        this.f17393h.put(cVar, new b(sVar, cVar2, aVar));
        sVar.h(p2.m0.y(), aVar);
        sVar.i(p2.m0.y(), aVar);
        sVar.c(cVar2, this.f17397l, this.f17386a);
    }

    public r3 A(int i8, int i9, u1.r0 r0Var) {
        p2.a.a(i8 >= 0 && i8 <= i9 && i9 <= q());
        this.f17395j = r0Var;
        B(i8, i9);
        return i();
    }

    public r3 C(List<c> list, u1.r0 r0Var) {
        B(0, this.f17387b.size());
        return f(this.f17387b.size(), list, r0Var);
    }

    public r3 D(u1.r0 r0Var) {
        int iQ = q();
        if (r0Var.a() != iQ) {
            r0Var = r0Var.h().f(0, iQ);
        }
        this.f17395j = r0Var;
        return i();
    }

    public r3 f(int i8, List<c> list, u1.r0 r0Var) {
        int iT;
        if (!list.isEmpty()) {
            this.f17395j = r0Var;
            for (int i9 = i8; i9 < list.size() + i8; i9++) {
                c cVar = list.get(i9 - i8);
                if (i9 > 0) {
                    c cVar2 = this.f17387b.get(i9 - 1);
                    iT = cVar2.f17408d + cVar2.f17405a.T().t();
                } else {
                    iT = 0;
                }
                cVar.c(iT);
                g(i9, cVar.f17405a.T().t());
                this.f17387b.add(i9, cVar);
                this.f17389d.put(cVar.f17406b, cVar);
                if (this.f17396k) {
                    x(cVar);
                    if (this.f17388c.isEmpty()) {
                        this.f17394i.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public u1.u h(x.b bVar, o2.b bVar2, long j8) {
        Object objO = o(bVar.f17013a);
        x.b bVarC = bVar.c(m(bVar.f17013a));
        c cVar = (c) p2.a.e(this.f17389d.get(objO));
        l(cVar);
        cVar.f17407c.add(bVarC);
        u1.r rVarP = cVar.f17405a.p(bVarC, bVar2, j8);
        this.f17388c.put(rVarP, cVar);
        k();
        return rVarP;
    }

    public r3 i() {
        if (this.f17387b.isEmpty()) {
            return r3.f17593g;
        }
        int iT = 0;
        for (int i8 = 0; i8 < this.f17387b.size(); i8++) {
            c cVar = this.f17387b.get(i8);
            cVar.f17408d = iT;
            iT += cVar.f17405a.T().t();
        }
        return new z2(this.f17387b, this.f17395j);
    }

    public int q() {
        return this.f17387b.size();
    }

    public boolean s() {
        return this.f17396k;
    }

    public r3 v(int i8, int i9, int i10, u1.r0 r0Var) {
        p2.a.a(i8 >= 0 && i8 <= i9 && i9 <= q() && i10 >= 0);
        this.f17395j = r0Var;
        if (i8 == i9 || i8 == i10) {
            return i();
        }
        int iMin = Math.min(i8, i10);
        int iMax = Math.max(((i9 - i8) + i10) - 1, i9 - 1);
        int iT = this.f17387b.get(iMin).f17408d;
        p2.m0.A0(this.f17387b, i8, i9, i10);
        while (iMin <= iMax) {
            c cVar = this.f17387b.get(iMin);
            cVar.f17408d = iT;
            iT += cVar.f17405a.T().t();
            iMin++;
        }
        return i();
    }

    public void w(o2.q0 q0Var) {
        p2.a.f(!this.f17396k);
        this.f17397l = q0Var;
        for (int i8 = 0; i8 < this.f17387b.size(); i8++) {
            c cVar = this.f17387b.get(i8);
            x(cVar);
            this.f17394i.add(cVar);
        }
        this.f17396k = true;
    }

    public void y() {
        for (b bVar : this.f17393h.values()) {
            try {
                bVar.f17402a.f(bVar.f17403b);
            } catch (RuntimeException e8) {
                p2.r.d("MediaSourceList", "Failed to release child source.", e8);
            }
            bVar.f17402a.b(bVar.f17404c);
            bVar.f17402a.k(bVar.f17404c);
        }
        this.f17393h.clear();
        this.f17394i.clear();
        this.f17396k = false;
    }

    public void z(u1.u uVar) {
        c cVar = (c) p2.a.e(this.f17388c.remove(uVar));
        cVar.f17405a.j(uVar);
        cVar.f17407c.remove(((u1.r) uVar).f16950g);
        if (!this.f17388c.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
