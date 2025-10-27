package u1;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import u1.r0;
import u1.x;
import v0.r3;
import v0.z1;

/* loaded from: classes.dex */
public final class k extends g<e> {
    private static final z1 C = new z1.c().f(Uri.EMPTY).a();
    private Set<d> A;
    private r0 B;

    /* renamed from: q, reason: collision with root package name */
    private final List<e> f16833q;

    /* renamed from: r, reason: collision with root package name */
    private final Set<d> f16834r;

    /* renamed from: s, reason: collision with root package name */
    private Handler f16835s;

    /* renamed from: t, reason: collision with root package name */
    private final List<e> f16836t;

    /* renamed from: u, reason: collision with root package name */
    private final IdentityHashMap<u, e> f16837u;

    /* renamed from: v, reason: collision with root package name */
    private final Map<Object, e> f16838v;

    /* renamed from: w, reason: collision with root package name */
    private final Set<e> f16839w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f16840x;

    /* renamed from: y, reason: collision with root package name */
    private final boolean f16841y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f16842z;

    private static final class b extends v0.a {

        /* renamed from: l, reason: collision with root package name */
        private final int f16843l;

        /* renamed from: m, reason: collision with root package name */
        private final int f16844m;

        /* renamed from: n, reason: collision with root package name */
        private final int[] f16845n;

        /* renamed from: o, reason: collision with root package name */
        private final int[] f16846o;

        /* renamed from: p, reason: collision with root package name */
        private final r3[] f16847p;

        /* renamed from: q, reason: collision with root package name */
        private final Object[] f16848q;

        /* renamed from: r, reason: collision with root package name */
        private final HashMap<Object, Integer> f16849r;

        public b(Collection<e> collection, r0 r0Var, boolean z8) {
            super(z8, r0Var);
            int size = collection.size();
            this.f16845n = new int[size];
            this.f16846o = new int[size];
            this.f16847p = new r3[size];
            this.f16848q = new Object[size];
            this.f16849r = new HashMap<>();
            int iT = 0;
            int iM = 0;
            int i8 = 0;
            for (e eVar : collection) {
                this.f16847p[i8] = eVar.f16852a.T();
                this.f16846o[i8] = iT;
                this.f16845n[i8] = iM;
                iT += this.f16847p[i8].t();
                iM += this.f16847p[i8].m();
                Object[] objArr = this.f16848q;
                objArr[i8] = eVar.f16853b;
                this.f16849r.put(objArr[i8], Integer.valueOf(i8));
                i8++;
            }
            this.f16843l = iT;
            this.f16844m = iM;
        }

        @Override // v0.a
        protected Object C(int i8) {
            return this.f16848q[i8];
        }

        @Override // v0.a
        protected int E(int i8) {
            return this.f16845n[i8];
        }

        @Override // v0.a
        protected int F(int i8) {
            return this.f16846o[i8];
        }

        @Override // v0.a
        protected r3 I(int i8) {
            return this.f16847p[i8];
        }

        @Override // v0.r3
        public int m() {
            return this.f16844m;
        }

        @Override // v0.r3
        public int t() {
            return this.f16843l;
        }

        @Override // v0.a
        protected int x(Object obj) {
            Integer num = this.f16849r.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // v0.a
        protected int y(int i8) {
            return p2.m0.h(this.f16845n, i8 + 1, false, false);
        }

        @Override // v0.a
        protected int z(int i8) {
            return p2.m0.h(this.f16846o, i8 + 1, false, false);
        }
    }

    private static final class c extends u1.a {
        private c() {
        }

        @Override // u1.a
        protected void C(o2.q0 q0Var) {
        }

        @Override // u1.a
        protected void E() {
        }

        @Override // u1.x
        public z1 g() {
            return k.C;
        }

        @Override // u1.x
        public void j(u uVar) {
        }

        @Override // u1.x
        public void l() {
        }

        @Override // u1.x
        public u p(x.b bVar, o2.b bVar2, long j8) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f16850a;

        /* renamed from: b, reason: collision with root package name */
        private final Runnable f16851b;

        public d(Handler handler, Runnable runnable) {
            this.f16850a = handler;
            this.f16851b = runnable;
        }

        public void a() {
            this.f16850a.post(this.f16851b);
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final s f16852a;

        /* renamed from: d, reason: collision with root package name */
        public int f16855d;

        /* renamed from: e, reason: collision with root package name */
        public int f16856e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f16857f;

        /* renamed from: c, reason: collision with root package name */
        public final List<x.b> f16854c = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final Object f16853b = new Object();

        public e(x xVar, boolean z8) {
            this.f16852a = new s(xVar, z8);
        }

        public void a(int i8, int i9) {
            this.f16855d = i8;
            this.f16856e = i9;
            this.f16857f = false;
            this.f16854c.clear();
        }
    }

    private static final class f<T> {

        /* renamed from: a, reason: collision with root package name */
        public final int f16858a;

        /* renamed from: b, reason: collision with root package name */
        public final T f16859b;

        /* renamed from: c, reason: collision with root package name */
        public final d f16860c;

        public f(int i8, T t8, d dVar) {
            this.f16858a = i8;
            this.f16859b = t8;
            this.f16860c = dVar;
        }
    }

    public k(boolean z8, r0 r0Var, x... xVarArr) {
        this(z8, false, r0Var, xVarArr);
    }

    public k(boolean z8, boolean z9, r0 r0Var, x... xVarArr) {
        for (x xVar : xVarArr) {
            p2.a.e(xVar);
        }
        this.B = r0Var.a() > 0 ? r0Var.h() : r0Var;
        this.f16837u = new IdentityHashMap<>();
        this.f16838v = new HashMap();
        this.f16833q = new ArrayList();
        this.f16836t = new ArrayList();
        this.A = new HashSet();
        this.f16834r = new HashSet();
        this.f16839w = new HashSet();
        this.f16840x = z8;
        this.f16841y = z9;
        T(Arrays.asList(xVarArr));
    }

    public k(boolean z8, x... xVarArr) {
        this(z8, new r0.a(0), xVarArr);
    }

    public k(x... xVarArr) {
        this(false, xVarArr);
    }

    private void R(int i8, e eVar) {
        int iT;
        if (i8 > 0) {
            e eVar2 = this.f16836t.get(i8 - 1);
            iT = eVar2.f16856e + eVar2.f16852a.T().t();
        } else {
            iT = 0;
        }
        eVar.a(i8, iT);
        W(i8, 1, eVar.f16852a.T().t());
        this.f16836t.add(i8, eVar);
        this.f16838v.put(eVar.f16853b, eVar);
        N(eVar, eVar.f16852a);
        if (B() && this.f16837u.isEmpty()) {
            this.f16839w.add(eVar);
        } else {
            G(eVar);
        }
    }

    private void U(int i8, Collection<e> collection) {
        Iterator<e> it = collection.iterator();
        while (it.hasNext()) {
            R(i8, it.next());
            i8++;
        }
    }

    private void V(int i8, Collection<x> collection, Handler handler, Runnable runnable) {
        p2.a.a((handler == null) == (runnable == null));
        Handler handler2 = this.f16835s;
        Iterator<x> it = collection.iterator();
        while (it.hasNext()) {
            p2.a.e(it.next());
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<x> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new e(it2.next(), this.f16841y));
        }
        this.f16833q.addAll(i8, arrayList);
        if (handler2 != null && !collection.isEmpty()) {
            handler2.obtainMessage(0, new f(i8, arrayList, X(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void W(int i8, int i9, int i10) {
        while (i8 < this.f16836t.size()) {
            e eVar = this.f16836t.get(i8);
            eVar.f16855d += i9;
            eVar.f16856e += i10;
            i8++;
        }
    }

    private d X(Handler handler, Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        d dVar = new d(handler, runnable);
        this.f16834r.add(dVar);
        return dVar;
    }

    private void Y() {
        Iterator<e> it = this.f16839w.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f16854c.isEmpty()) {
                G(next);
                it.remove();
            }
        }
    }

    private synchronized void Z(Set<d> set) {
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f16834r.removeAll(set);
    }

    private void a0(e eVar) {
        this.f16839w.add(eVar);
        H(eVar);
    }

    private static Object b0(Object obj) {
        return v0.a.A(obj);
    }

    private static Object d0(Object obj) {
        return v0.a.B(obj);
    }

    private static Object e0(e eVar, Object obj) {
        return v0.a.D(eVar.f16853b, obj);
    }

    private Handler f0() {
        return (Handler) p2.a.e(this.f16835s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean i0(Message message) {
        f fVar;
        int i8 = message.what;
        if (i8 == 0) {
            fVar = (f) p2.m0.j(message.obj);
            this.B = this.B.f(fVar.f16858a, ((Collection) fVar.f16859b).size());
            U(fVar.f16858a, (Collection) fVar.f16859b);
        } else if (i8 == 1) {
            fVar = (f) p2.m0.j(message.obj);
            int i9 = fVar.f16858a;
            int iIntValue = ((Integer) fVar.f16859b).intValue();
            this.B = (i9 == 0 && iIntValue == this.B.a()) ? this.B.h() : this.B.b(i9, iIntValue);
            for (int i10 = iIntValue - 1; i10 >= i9; i10--) {
                o0(i10);
            }
        } else if (i8 == 2) {
            fVar = (f) p2.m0.j(message.obj);
            r0 r0Var = this.B;
            int i11 = fVar.f16858a;
            r0 r0VarB = r0Var.b(i11, i11 + 1);
            this.B = r0VarB;
            this.B = r0VarB.f(((Integer) fVar.f16859b).intValue(), 1);
            l0(fVar.f16858a, ((Integer) fVar.f16859b).intValue());
        } else {
            if (i8 != 3) {
                if (i8 == 4) {
                    w0();
                } else {
                    if (i8 != 5) {
                        throw new IllegalStateException();
                    }
                    Z((Set) p2.m0.j(message.obj));
                }
                return true;
            }
            fVar = (f) p2.m0.j(message.obj);
            this.B = (r0) fVar.f16859b;
        }
        s0(fVar.f16860c);
        return true;
    }

    private void j0(e eVar) {
        if (eVar.f16857f && eVar.f16854c.isEmpty()) {
            this.f16839w.remove(eVar);
            O(eVar);
        }
    }

    private void l0(int i8, int i9) {
        int iMin = Math.min(i8, i9);
        int iMax = Math.max(i8, i9);
        int iT = this.f16836t.get(iMin).f16856e;
        List<e> list = this.f16836t;
        list.add(i9, list.remove(i8));
        while (iMin <= iMax) {
            e eVar = this.f16836t.get(iMin);
            eVar.f16855d = iMin;
            eVar.f16856e = iT;
            iT += eVar.f16852a.T().t();
            iMin++;
        }
    }

    private void m0(int i8, int i9, Handler handler, Runnable runnable) {
        p2.a.a((handler == null) == (runnable == null));
        Handler handler2 = this.f16835s;
        List<e> list = this.f16833q;
        list.add(i9, list.remove(i8));
        if (handler2 != null) {
            handler2.obtainMessage(2, new f(i8, Integer.valueOf(i9), X(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void o0(int i8) {
        e eVarRemove = this.f16836t.remove(i8);
        this.f16838v.remove(eVarRemove.f16853b);
        W(i8, -1, -eVarRemove.f16852a.T().t());
        eVarRemove.f16857f = true;
        j0(eVarRemove);
    }

    private void q0(int i8, int i9, Handler handler, Runnable runnable) {
        p2.a.a((handler == null) == (runnable == null));
        Handler handler2 = this.f16835s;
        p2.m0.M0(this.f16833q, i8, i9);
        if (handler2 != null) {
            handler2.obtainMessage(1, new f(i8, Integer.valueOf(i9), X(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void r0() {
        s0(null);
    }

    private void s0(d dVar) {
        if (!this.f16842z) {
            f0().obtainMessage(4).sendToTarget();
            this.f16842z = true;
        }
        if (dVar != null) {
            this.A.add(dVar);
        }
    }

    private void t0(r0 r0Var, Handler handler, Runnable runnable) {
        p2.a.a((handler == null) == (runnable == null));
        Handler handler2 = this.f16835s;
        if (handler2 != null) {
            int iG0 = g0();
            if (r0Var.a() != iG0) {
                r0Var = r0Var.h().f(0, iG0);
            }
            handler2.obtainMessage(3, new f(0, r0Var, X(handler, runnable))).sendToTarget();
            return;
        }
        if (r0Var.a() > 0) {
            r0Var = r0Var.h();
        }
        this.B = r0Var;
        if (runnable == null || handler == null) {
            return;
        }
        handler.post(runnable);
    }

    private void v0(e eVar, r3 r3Var) {
        if (eVar.f16855d + 1 < this.f16836t.size()) {
            int iT = r3Var.t() - (this.f16836t.get(eVar.f16855d + 1).f16856e - eVar.f16856e);
            if (iT != 0) {
                W(eVar.f16855d + 1, 0, iT);
            }
        }
        r0();
    }

    private void w0() {
        this.f16842z = false;
        Set<d> set = this.A;
        this.A = new HashSet();
        D(new b(this.f16836t, this.B, this.f16840x));
        f0().obtainMessage(5, set).sendToTarget();
    }

    @Override // u1.g, u1.a
    protected synchronized void C(o2.q0 q0Var) {
        super.C(q0Var);
        this.f16835s = new Handler(new Handler.Callback() { // from class: u1.j
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f16789g.i0(message);
            }
        });
        if (this.f16833q.isEmpty()) {
            w0();
        } else {
            this.B = this.B.f(0, this.f16833q.size());
            U(0, this.f16833q);
            r0();
        }
    }

    @Override // u1.g, u1.a
    protected synchronized void E() {
        super.E();
        this.f16836t.clear();
        this.f16839w.clear();
        this.f16838v.clear();
        this.B = this.B.h();
        Handler handler = this.f16835s;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16835s = null;
        }
        this.f16842z = false;
        this.A.clear();
        Z(this.f16834r);
    }

    public synchronized void S(int i8, Collection<x> collection, Handler handler, Runnable runnable) {
        V(i8, collection, handler, runnable);
    }

    public synchronized void T(Collection<x> collection) {
        V(this.f16833q.size(), collection, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u1.g
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public x.b I(e eVar, x.b bVar) {
        for (int i8 = 0; i8 < eVar.f16854c.size(); i8++) {
            if (eVar.f16854c.get(i8).f17016d == bVar.f17016d) {
                return bVar.c(e0(eVar, bVar.f17013a));
            }
        }
        return null;
    }

    @Override // u1.x
    public z1 g() {
        return C;
    }

    public synchronized int g0() {
        return this.f16833q.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u1.g
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public int K(e eVar, int i8) {
        return i8 + eVar.f16856e;
    }

    @Override // u1.x
    public void j(u uVar) {
        e eVar = (e) p2.a.e(this.f16837u.remove(uVar));
        eVar.f16852a.j(uVar);
        eVar.f16854c.remove(((r) uVar).f16950g);
        if (!this.f16837u.isEmpty()) {
            Y();
        }
        j0(eVar);
    }

    public synchronized void k0(int i8, int i9, Handler handler, Runnable runnable) {
        m0(i8, i9, handler, runnable);
    }

    @Override // u1.a, u1.x
    public boolean n() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u1.g
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void L(e eVar, x xVar, r3 r3Var) {
        v0(eVar, r3Var);
    }

    @Override // u1.a, u1.x
    public synchronized r3 o() {
        return new b(this.f16833q, this.B.a() != this.f16833q.size() ? this.B.h().f(0, this.f16833q.size()) : this.B, this.f16840x);
    }

    @Override // u1.x
    public u p(x.b bVar, o2.b bVar2, long j8) {
        Object objD0 = d0(bVar.f17013a);
        x.b bVarC = bVar.c(b0(bVar.f17013a));
        e eVar = this.f16838v.get(objD0);
        if (eVar == null) {
            eVar = new e(new c(), this.f16841y);
            eVar.f16857f = true;
            N(eVar, eVar.f16852a);
        }
        a0(eVar);
        eVar.f16854c.add(bVarC);
        r rVarP = eVar.f16852a.p(bVarC, bVar2, j8);
        this.f16837u.put(rVarP, eVar);
        Y();
        return rVarP;
    }

    public synchronized void p0(int i8, int i9, Handler handler, Runnable runnable) {
        q0(i8, i9, handler, runnable);
    }

    public synchronized void u0(r0 r0Var) {
        t0(r0Var, null, null);
    }

    @Override // u1.g, u1.a
    protected void y() {
        super.y();
        this.f16839w.clear();
    }

    @Override // u1.g, u1.a
    protected void z() {
    }
}
