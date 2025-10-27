package kotlinx.coroutines.internal;

import b7.f2;
import n6.g;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y f14065a = new y("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    private static final u6.p<Object, g.b, Object> f14066b = a.f14069g;

    /* renamed from: c, reason: collision with root package name */
    private static final u6.p<f2<?>, g.b, f2<?>> f14067c = b.f14070g;

    /* renamed from: d, reason: collision with root package name */
    private static final u6.p<f0, g.b, f0> f14068d = c.f14071g;

    static final class a extends kotlin.jvm.internal.j implements u6.p<Object, g.b, Object> {

        /* renamed from: g, reason: collision with root package name */
        public static final a f14069g = new a();

        a() {
            super(2);
        }

        @Override // u6.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, g.b bVar) {
            if (!(bVar instanceof f2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num == null ? 1 : num.intValue();
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    static final class b extends kotlin.jvm.internal.j implements u6.p<f2<?>, g.b, f2<?>> {

        /* renamed from: g, reason: collision with root package name */
        public static final b f14070g = new b();

        b() {
            super(2);
        }

        @Override // u6.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f2<?> invoke(f2<?> f2Var, g.b bVar) {
            if (f2Var != null) {
                return f2Var;
            }
            if (bVar instanceof f2) {
                return (f2) bVar;
            }
            return null;
        }
    }

    static final class c extends kotlin.jvm.internal.j implements u6.p<f0, g.b, f0> {

        /* renamed from: g, reason: collision with root package name */
        public static final c f14071g = new c();

        c() {
            super(2);
        }

        @Override // u6.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0 invoke(f0 f0Var, g.b bVar) {
            if (bVar instanceof f2) {
                f2<?> f2Var = (f2) bVar;
                f0Var.a(f2Var, f2Var.y(f0Var.f14080a));
            }
            return f0Var;
        }
    }

    public static final void a(n6.g gVar, Object obj) {
        if (obj == f14065a) {
            return;
        }
        if (obj instanceof f0) {
            ((f0) obj).b(gVar);
            return;
        }
        Object objFold = gVar.fold(null, f14067c);
        if (objFold == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((f2) objFold).K(gVar, obj);
    }

    public static final Object b(n6.g gVar) {
        Object objFold = gVar.fold(0, f14066b);
        kotlin.jvm.internal.i.c(objFold);
        return objFold;
    }

    public static final Object c(n6.g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        return obj == 0 ? f14065a : obj instanceof Integer ? gVar.fold(new f0(gVar, ((Number) obj).intValue()), f14068d) : ((f2) obj).y(gVar);
    }
}
