package f7;

import a7.f;
import b7.t1;
import k6.l;
import k6.r;
import kotlin.jvm.internal.j;
import n6.g;
import n6.h;
import u6.p;

/* loaded from: classes.dex */
public final class c<T> extends kotlin.coroutines.jvm.internal.d implements e7.c<T> {

    /* renamed from: g, reason: collision with root package name */
    public final e7.c<T> f11633g;

    /* renamed from: h, reason: collision with root package name */
    public final g f11634h;

    /* renamed from: i, reason: collision with root package name */
    public final int f11635i;

    /* renamed from: j, reason: collision with root package name */
    private g f11636j;

    /* renamed from: k, reason: collision with root package name */
    private n6.d<? super r> f11637k;

    static final class a extends j implements p<Integer, g.b, Integer> {

        /* renamed from: g, reason: collision with root package name */
        public static final a f11638g = new a();

        a() {
            super(2);
        }

        public final Integer a(int i8, g.b bVar) {
            return Integer.valueOf(i8 + 1);
        }

        @Override // u6.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, g.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(e7.c<? super T> cVar, g gVar) {
        super(b.f11631g, h.f15051g);
        this.f11633g = cVar;
        this.f11634h = gVar;
        this.f11635i = ((Number) gVar.fold(0, a.f11638g)).intValue();
    }

    private final void b(g gVar, g gVar2, T t8) {
        if (gVar2 instanceof f7.a) {
            f((f7.a) gVar2, t8);
        }
        e.a(this, gVar);
        this.f11636j = gVar;
    }

    private final Object e(n6.d<? super r> dVar, T t8) {
        g context = dVar.getContext();
        t1.e(context);
        g gVar = this.f11636j;
        if (gVar != context) {
            b(context, gVar, t8);
        }
        this.f11637k = dVar;
        return d.f11639a.d(this.f11633g, t8, this);
    }

    private final void f(f7.a aVar, Object obj) {
        throw new IllegalStateException(f.e("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + aVar.f11629g + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // e7.c
    public Object emit(T t8, n6.d<? super r> dVar) {
        try {
            Object objE = e(dVar, t8);
            if (objE == o6.d.d()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objE == o6.d.d() ? objE : r.f14034a;
        } catch (Throwable th) {
            this.f11636j = new f7.a(th);
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.a, kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        n6.d<? super r> dVar = this.f11637k;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.d, n6.d
    public g getContext() {
        n6.d<? super r> dVar = this.f11637k;
        g context = dVar == null ? null : dVar.getContext();
        return context == null ? h.f15051g : context;
    }

    @Override // kotlin.coroutines.jvm.internal.a, kotlin.coroutines.jvm.internal.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public Object invokeSuspend(Object obj) {
        Throwable thB = l.b(obj);
        if (thB != null) {
            this.f11636j = new f7.a(thB);
        }
        n6.d<? super r> dVar = this.f11637k;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return o6.d.d();
    }

    @Override // kotlin.coroutines.jvm.internal.d, kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
