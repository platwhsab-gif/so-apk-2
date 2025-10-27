package f7;

import n6.g;
import u6.p;

/* loaded from: classes.dex */
public final class a implements g.b {

    /* renamed from: i, reason: collision with root package name */
    public static final C0118a f11628i = new C0118a(null);

    /* renamed from: g, reason: collision with root package name */
    public final Throwable f11629g;

    /* renamed from: h, reason: collision with root package name */
    private final g.c<?> f11630h = f11628i;

    /* renamed from: f7.a$a, reason: collision with other inner class name */
    public static final class C0118a implements g.c<a> {
        private C0118a() {
        }

        public /* synthetic */ C0118a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }

    public a(Throwable th) {
        this.f11629g = th;
    }

    @Override // n6.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r8, pVar);
    }

    @Override // n6.g.b, n6.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // n6.g.b
    public g.c<?> getKey() {
        return this.f11630h;
    }

    @Override // n6.g
    public g minusKey(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // n6.g
    public g plus(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
