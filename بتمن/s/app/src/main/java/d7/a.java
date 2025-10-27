package d7;

import b7.k;
import b7.q0;
import b7.r0;
import k6.l;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public abstract class a<E> extends d7.c<E> implements f<E> {

    /* renamed from: d7.a$a, reason: collision with other inner class name */
    private static final class C0101a<E> implements g<E> {

        /* renamed from: a, reason: collision with root package name */
        public final a<E> f11191a;

        /* renamed from: b, reason: collision with root package name */
        private Object f11192b = d7.b.f11202d;

        public C0101a(a<E> aVar) {
            this.f11191a = aVar;
        }

        private final boolean c(Object obj) throws Throwable {
            if (!(obj instanceof j)) {
                return true;
            }
            j jVar = (j) obj;
            if (jVar.f11221j == null) {
                return false;
            }
            throw x.k(jVar.E());
        }

        private final Object d(n6.d<? super Boolean> dVar) throws Throwable {
            Object objA;
            b7.m mVarA = b7.o.a(o6.c.c(dVar));
            b bVar = new b(this, mVarA);
            while (true) {
                if (this.f11191a.p(bVar)) {
                    this.f11191a.w(mVarA, bVar);
                    break;
                }
                Object objV = this.f11191a.v();
                e(objV);
                if (objV instanceof j) {
                    j jVar = (j) objV;
                    if (jVar.f11221j == null) {
                        objA = kotlin.coroutines.jvm.internal.b.a(false);
                        l.a aVar = k6.l.f14028g;
                    } else {
                        Throwable thE = jVar.E();
                        l.a aVar2 = k6.l.f14028g;
                        objA = k6.m.a(thE);
                    }
                    mVarA.resumeWith(k6.l.a(objA));
                } else if (objV != d7.b.f11202d) {
                    Boolean boolA = kotlin.coroutines.jvm.internal.b.a(true);
                    u6.l<E, k6.r> lVar = this.f11191a.f11206b;
                    mVarA.i(boolA, lVar == null ? null : kotlinx.coroutines.internal.t.a(lVar, objV, mVarA.getContext()));
                }
            }
            Object objW = mVarA.w();
            if (objW == o6.d.d()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objW;
        }

        @Override // d7.g
        public Object a(n6.d<? super Boolean> dVar) {
            Object objB = b();
            y yVar = d7.b.f11202d;
            if (objB == yVar) {
                e(this.f11191a.v());
                if (b() == yVar) {
                    return d(dVar);
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(c(b()));
        }

        public final Object b() {
            return this.f11192b;
        }

        public final void e(Object obj) {
            this.f11192b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // d7.g
        public E next() throws Throwable {
            E e8 = (E) this.f11192b;
            if (e8 instanceof j) {
                throw x.k(((j) e8).E());
            }
            y yVar = d7.b.f11202d;
            if (e8 == yVar) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.f11192b = yVar;
            return e8;
        }
    }

    private static class b<E> extends o<E> {

        /* renamed from: j, reason: collision with root package name */
        public final C0101a<E> f11193j;

        /* renamed from: k, reason: collision with root package name */
        public final b7.k<Boolean> f11194k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C0101a<E> c0101a, b7.k<? super Boolean> kVar) {
            this.f11193j = c0101a;
            this.f11194k = kVar;
        }

        public u6.l<Throwable, k6.r> A(E e8) {
            u6.l<E, k6.r> lVar = this.f11193j.f11191a.f11206b;
            if (lVar == null) {
                return null;
            }
            return kotlinx.coroutines.internal.t.a(lVar, e8, this.f11194k.getContext());
        }

        @Override // d7.q
        public void g(E e8) {
            this.f11193j.e(e8);
            this.f11194k.k(b7.n.f3007a);
        }

        @Override // d7.q
        public y h(E e8, n.b bVar) {
            Object objJ = this.f11194k.j(Boolean.TRUE, null, A(e8));
            if (objJ == null) {
                return null;
            }
            if (q0.a()) {
                if (!(objJ == b7.n.f3007a)) {
                    throw new AssertionError();
                }
            }
            return b7.n.f3007a;
        }

        @Override // kotlinx.coroutines.internal.n
        public String toString() {
            return kotlin.jvm.internal.i.k("ReceiveHasNext@", r0.b(this));
        }

        @Override // d7.o
        public void z(j<?> jVar) {
            Object objA = jVar.f11221j == null ? k.a.a(this.f11194k, Boolean.FALSE, null, 2, null) : this.f11194k.g(jVar.E());
            if (objA != null) {
                this.f11193j.e(jVar);
                this.f11194k.k(objA);
            }
        }
    }

    private final class c extends b7.e {

        /* renamed from: g, reason: collision with root package name */
        private final o<?> f11195g;

        public c(o<?> oVar) {
            this.f11195g = oVar;
        }

        @Override // b7.j
        public void a(Throwable th) {
            if (this.f11195g.u()) {
                a.this.t();
            }
        }

        @Override // u6.l
        public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
            a(th);
            return k6.r.f14034a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.f11195g + ']';
        }
    }

    public static final class d extends n.a {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.internal.n f11197d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f11198e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.internal.n nVar, a aVar) {
            super(nVar);
            this.f11197d = nVar;
            this.f11198e = aVar;
        }

        @Override // kotlinx.coroutines.internal.c
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.n nVar) {
            if (this.f11198e.s()) {
                return null;
            }
            return kotlinx.coroutines.internal.m.a();
        }
    }

    public a(u6.l<? super E, k6.r> lVar) {
        super(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(o<? super E> oVar) {
        boolean zQ = q(oVar);
        if (zQ) {
            u();
        }
        return zQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(b7.k<?> kVar, o<?> oVar) {
        kVar.c(new c(oVar));
    }

    @Override // d7.p
    public final g<E> iterator() {
        return new C0101a(this);
    }

    @Override // d7.c
    protected q<E> l() {
        q<E> qVarL = super.l();
        if (qVarL != null && !(qVarL instanceof j)) {
            t();
        }
        return qVarL;
    }

    protected boolean q(o<? super E> oVar) {
        int iX;
        kotlinx.coroutines.internal.n nVarQ;
        if (!r()) {
            kotlinx.coroutines.internal.n nVarE = e();
            d dVar = new d(oVar, this);
            do {
                kotlinx.coroutines.internal.n nVarQ2 = nVarE.q();
                if (!(!(nVarQ2 instanceof s))) {
                    return false;
                }
                iX = nVarQ2.x(oVar, nVarE, dVar);
                if (iX != 1) {
                }
            } while (iX != 2);
            return false;
        }
        kotlinx.coroutines.internal.n nVarE2 = e();
        do {
            nVarQ = nVarE2.q();
            if (!(!(nVarQ instanceof s))) {
                return false;
            }
        } while (!nVarQ.j(oVar, nVarE2));
        return true;
    }

    protected abstract boolean r();

    protected abstract boolean s();

    protected void t() {
    }

    protected void u() {
    }

    protected Object v() {
        while (true) {
            s sVarM = m();
            if (sVarM == null) {
                return d7.b.f11202d;
            }
            y yVarA = sVarM.A(null);
            if (yVarA != null) {
                if (q0.a()) {
                    if (!(yVarA == b7.n.f3007a)) {
                        throw new AssertionError();
                    }
                }
                sVarM.y();
                return sVarM.z();
            }
            sVarM.B();
        }
    }
}
