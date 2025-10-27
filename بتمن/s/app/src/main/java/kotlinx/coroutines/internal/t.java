package kotlinx.coroutines.internal;

import b7.i0;

/* loaded from: classes.dex */
public final class t {

    static final class a extends kotlin.jvm.internal.j implements u6.l<Throwable, k6.r> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ u6.l<E, k6.r> f14120g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ E f14121h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ n6.g f14122i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(u6.l<? super E, k6.r> lVar, E e8, n6.g gVar) {
            super(1);
            this.f14120g = lVar;
            this.f14121h = e8;
            this.f14122i = gVar;
        }

        public final void a(Throwable th) {
            t.b(this.f14120g, this.f14121h, this.f14122i);
        }

        @Override // u6.l
        public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
            a(th);
            return k6.r.f14034a;
        }
    }

    public static final <E> u6.l<Throwable, k6.r> a(u6.l<? super E, k6.r> lVar, E e8, n6.g gVar) {
        return new a(lVar, e8, gVar);
    }

    public static final <E> void b(u6.l<? super E, k6.r> lVar, E e8, n6.g gVar) {
        g0 g0VarC = c(lVar, e8, null);
        if (g0VarC == null) {
            return;
        }
        i0.a(gVar, g0VarC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> g0 c(u6.l<? super E, k6.r> lVar, E e8, g0 g0Var) {
        try {
            lVar.invoke(e8);
        } catch (Throwable th) {
            if (g0Var == null || g0Var.getCause() == th) {
                return new g0(kotlin.jvm.internal.i.k("Exception in undelivered element handler for ", e8), th);
            }
            k6.b.a(g0Var, th);
        }
        return g0Var;
    }

    public static /* synthetic */ g0 d(u6.l lVar, Object obj, g0 g0Var, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            g0Var = null;
        }
        return c(lVar, obj, g0Var);
    }
}
