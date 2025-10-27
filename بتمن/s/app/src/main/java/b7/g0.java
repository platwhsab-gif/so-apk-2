package b7;

import n6.e;
import n6.g;

/* loaded from: classes.dex */
public abstract class g0 extends n6.a implements n6.e {

    /* renamed from: g, reason: collision with root package name */
    public static final a f2981g = new a(null);

    public static final class a extends n6.b<n6.e, g0> {

        /* renamed from: b7.g0$a$a, reason: collision with other inner class name */
        static final class C0048a extends kotlin.jvm.internal.j implements u6.l<g.b, g0> {

            /* renamed from: g, reason: collision with root package name */
            public static final C0048a f2982g = new C0048a();

            C0048a() {
                super(1);
            }

            @Override // u6.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g0 invoke(g.b bVar) {
                if (bVar instanceof g0) {
                    return (g0) bVar;
                }
                return null;
            }
        }

        private a() {
            super(n6.e.f15048f, C0048a.f2982g);
        }

        public /* synthetic */ a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }

    public g0() {
        super(n6.e.f15048f);
    }

    public abstract void M(n6.g gVar, Runnable runnable);

    public boolean N(n6.g gVar) {
        return true;
    }

    @Override // n6.a, n6.g.b, n6.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) e.a.a(this, cVar);
    }

    @Override // n6.a, n6.g
    public n6.g minusKey(g.c<?> cVar) {
        return e.a.b(this, cVar);
    }

    @Override // n6.e
    public final void t(n6.d<?> dVar) {
        ((kotlinx.coroutines.internal.f) dVar).r();
    }

    public String toString() {
        return r0.a(this) + '@' + r0.b(this);
    }

    @Override // n6.e
    public final <T> n6.d<T> u(n6.d<? super T> dVar) {
        return new kotlinx.coroutines.internal.f(this, dVar);
    }
}
