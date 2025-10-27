package x7;

import java.lang.reflect.Method;
import k6.l;

/* loaded from: classes.dex */
public final class k {

    static final class a extends kotlin.jvm.internal.j implements u6.l<Throwable, k6.r> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ x7.b f18798g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x7.b bVar) {
            super(1);
            this.f18798g = bVar;
        }

        public final void a(Throwable th) {
            this.f18798g.cancel();
        }

        @Override // u6.l
        public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
            a(th);
            return k6.r.f14034a;
        }
    }

    static final class b extends kotlin.jvm.internal.j implements u6.l<Throwable, k6.r> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ x7.b f18799g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x7.b bVar) {
            super(1);
            this.f18799g = bVar;
        }

        public final void a(Throwable th) {
            this.f18799g.cancel();
        }

        @Override // u6.l
        public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
            a(th);
            return k6.r.f14034a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class c<T> implements x7.d<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b7.k f18800a;

        c(b7.k kVar) {
            this.f18800a = kVar;
        }

        @Override // x7.d
        public void a(x7.b<T> call, r<T> response) {
            b7.k kVar;
            Object objA;
            kotlin.jvm.internal.i.f(call, "call");
            kotlin.jvm.internal.i.f(response, "response");
            if (response.e()) {
                objA = response.a();
                if (objA == null) {
                    Object objH = call.a().h(j.class);
                    if (objH == null) {
                        kotlin.jvm.internal.i.m();
                    }
                    kotlin.jvm.internal.i.b(objH, "call.request().tag(Invocation::class.java)!!");
                    Method method = ((j) objH).a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Response from ");
                    kotlin.jvm.internal.i.b(method, "method");
                    Class<?> declaringClass = method.getDeclaringClass();
                    kotlin.jvm.internal.i.b(declaringClass, "method.declaringClass");
                    sb.append(declaringClass.getName());
                    sb.append('.');
                    sb.append(method.getName());
                    sb.append(" was null but response body type was declared as non-null");
                    k6.e eVar = new k6.e(sb.toString());
                    kVar = this.f18800a;
                    l.a aVar = k6.l.f14028g;
                    objA = k6.m.a(eVar);
                } else {
                    kVar = this.f18800a;
                    l.a aVar2 = k6.l.f14028g;
                }
            } else {
                kVar = this.f18800a;
                x7.h hVar = new x7.h(response);
                l.a aVar3 = k6.l.f14028g;
                objA = k6.m.a(hVar);
            }
            kVar.resumeWith(k6.l.a(objA));
        }

        @Override // x7.d
        public void b(x7.b<T> call, Throwable t8) {
            kotlin.jvm.internal.i.f(call, "call");
            kotlin.jvm.internal.i.f(t8, "t");
            b7.k kVar = this.f18800a;
            l.a aVar = k6.l.f14028g;
            kVar.resumeWith(k6.l.a(k6.m.a(t8)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class d<T> implements x7.d<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b7.k f18801a;

        d(b7.k kVar) {
            this.f18801a = kVar;
        }

        @Override // x7.d
        public void a(x7.b<T> call, r<T> response) {
            b7.k kVar;
            Object objA;
            kotlin.jvm.internal.i.f(call, "call");
            kotlin.jvm.internal.i.f(response, "response");
            if (response.e()) {
                kVar = this.f18801a;
                objA = response.a();
                l.a aVar = k6.l.f14028g;
            } else {
                kVar = this.f18801a;
                x7.h hVar = new x7.h(response);
                l.a aVar2 = k6.l.f14028g;
                objA = k6.m.a(hVar);
            }
            kVar.resumeWith(k6.l.a(objA));
        }

        @Override // x7.d
        public void b(x7.b<T> call, Throwable t8) {
            kotlin.jvm.internal.i.f(call, "call");
            kotlin.jvm.internal.i.f(t8, "t");
            b7.k kVar = this.f18801a;
            l.a aVar = k6.l.f14028g;
            kVar.resumeWith(k6.l.a(k6.m.a(t8)));
        }
    }

    static final class e extends kotlin.jvm.internal.j implements u6.l<Throwable, k6.r> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ x7.b f18802g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(x7.b bVar) {
            super(1);
            this.f18802g = bVar;
        }

        public final void a(Throwable th) {
            this.f18802g.cancel();
        }

        @Override // u6.l
        public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
            a(th);
            return k6.r.f14034a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class f<T> implements x7.d<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b7.k f18803a;

        f(b7.k kVar) {
            this.f18803a = kVar;
        }

        @Override // x7.d
        public void a(x7.b<T> call, r<T> response) {
            kotlin.jvm.internal.i.f(call, "call");
            kotlin.jvm.internal.i.f(response, "response");
            b7.k kVar = this.f18803a;
            l.a aVar = k6.l.f14028g;
            kVar.resumeWith(k6.l.a(response));
        }

        @Override // x7.d
        public void b(x7.b<T> call, Throwable t8) {
            kotlin.jvm.internal.i.f(call, "call");
            kotlin.jvm.internal.i.f(t8, "t");
            b7.k kVar = this.f18803a;
            l.a aVar = k6.l.f14028g;
            kVar.resumeWith(k6.l.a(k6.m.a(t8)));
        }
    }

    static final class g implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ n6.d f18804g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Exception f18805h;

        g(n6.d dVar, Exception exc) {
            this.f18804g = dVar;
            this.f18805h = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n6.d dVarC = o6.c.c(this.f18804g);
            Exception exc = this.f18805h;
            l.a aVar = k6.l.f14028g;
            dVarC.resumeWith(k6.l.a(k6.m.a(exc)));
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "retrofit2/KotlinExtensions", f = "KotlinExtensions.kt", l = {112, 119}, m = "suspendAndThrow")
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f18806g;

        /* renamed from: h, reason: collision with root package name */
        int f18807h;

        /* renamed from: i, reason: collision with root package name */
        Object f18808i;

        h(n6.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f18806g = obj;
            this.f18807h |= Integer.MIN_VALUE;
            return k.d(null, this);
        }
    }

    public static final <T> Object a(x7.b<T> bVar, n6.d<? super T> dVar) throws Throwable {
        b7.m mVar = new b7.m(o6.c.c(dVar), 1);
        mVar.c(new a(bVar));
        bVar.r(new c(mVar));
        Object objW = mVar.w();
        if (objW == o6.d.d()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objW;
    }

    public static final <T> Object b(x7.b<T> bVar, n6.d<? super T> dVar) throws Throwable {
        b7.m mVar = new b7.m(o6.c.c(dVar), 1);
        mVar.c(new b(bVar));
        bVar.r(new d(mVar));
        Object objW = mVar.w();
        if (objW == o6.d.d()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objW;
    }

    public static final <T> Object c(x7.b<T> bVar, n6.d<? super r<T>> dVar) throws Throwable {
        b7.m mVar = new b7.m(o6.c.c(dVar), 1);
        mVar.c(new e(bVar));
        bVar.r(new f(mVar));
        Object objW = mVar.w();
        if (objW == o6.d.d()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objW;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(java.lang.Exception r4, n6.d<?> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof x7.k.h
            if (r0 == 0) goto L13
            r0 = r5
            x7.k$h r0 = (x7.k.h) r0
            int r1 = r0.f18807h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18807h = r1
            goto L18
        L13:
            x7.k$h r0 = new x7.k$h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f18806g
            java.lang.Object r1 = o6.b.d()
            int r2 = r0.f18807h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f18808i
            java.lang.Exception r4 = (java.lang.Exception) r4
            boolean r4 = r5 instanceof k6.l.b
            if (r4 != 0) goto L2e
            goto L63
        L2e:
            k6.l$b r5 = (k6.l.b) r5
            java.lang.Throwable r4 = r5.f14029g
            throw r4
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            boolean r2 = r5 instanceof k6.l.b
            if (r2 != 0) goto L66
            r0.f18808i = r4
            r0.f18807h = r3
            b7.g0 r5 = b7.x0.a()
            n6.g r2 = r0.getContext()
            x7.k$g r3 = new x7.k$g
            r3.<init>(r0, r4)
            r5.M(r2, r3)
            java.lang.Object r4 = o6.b.d()
            java.lang.Object r5 = o6.b.d()
            if (r4 != r5) goto L60
            kotlin.coroutines.jvm.internal.h.c(r0)
        L60:
            if (r4 != r1) goto L63
            return r1
        L63:
            k6.r r4 = k6.r.f14034a
            return r4
        L66:
            k6.l$b r5 = (k6.l.b) r5
            java.lang.Throwable r4 = r5.f14029g
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: x7.k.d(java.lang.Exception, n6.d):java.lang.Object");
    }
}
