package e7;

import k6.r;

/* loaded from: classes.dex */
public abstract class a<T> implements b<T> {

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {212}, m = "collect")
    /* renamed from: e7.a$a, reason: collision with other inner class name */
    static final class C0108a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: g, reason: collision with root package name */
        Object f11393g;

        /* renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f11394h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ a<T> f11395i;

        /* renamed from: j, reason: collision with root package name */
        int f11396j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0108a(a<T> aVar, n6.d<? super C0108a> dVar) {
            super(dVar);
            this.f11395i = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11394h = obj;
            this.f11396j |= Integer.MIN_VALUE;
            return this.f11395i.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // e7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(e7.c<? super T> r6, n6.d<? super k6.r> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof e7.a.C0108a
            if (r0 == 0) goto L13
            r0 = r7
            e7.a$a r0 = (e7.a.C0108a) r0
            int r1 = r0.f11396j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11396j = r1
            goto L18
        L13:
            e7.a$a r0 = new e7.a$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f11394h
            java.lang.Object r1 = o6.b.d()
            int r2 = r0.f11396j
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f11393g
            f7.c r6 = (f7.c) r6
            k6.m.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L59
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            k6.m.b(r7)
            f7.c r7 = new f7.c
            n6.g r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.f11393g = r7     // Catch: java.lang.Throwable -> L55
            r0.f11396j = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r5.b(r7, r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r6 = r7
        L4f:
            r6.releaseIntercepted()
            k6.r r6 = k6.r.f14034a
            return r6
        L55:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L59:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: e7.a.a(e7.c, n6.d):java.lang.Object");
    }

    public abstract Object b(c<? super T> cVar, n6.d<? super r> dVar);
}
