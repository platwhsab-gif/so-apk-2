package o6;

import k6.m;
import k6.r;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.j;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.n;
import n6.g;
import u6.l;
import u6.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c {

    public static final class a extends j {

        /* renamed from: g, reason: collision with root package name */
        private int f15406g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ l f15407h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n6.d dVar, l lVar) {
            super(dVar);
            this.f15407h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i8 = this.f15406g;
            if (i8 == 0) {
                this.f15406g = 1;
                m.b(obj);
                return ((l) n.a(this.f15407h, 1)).invoke(this);
            }
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f15406g = 2;
            m.b(obj);
            return obj;
        }
    }

    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: g, reason: collision with root package name */
        private int f15408g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ l f15409h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n6.d dVar, g gVar, l lVar) {
            super(dVar, gVar);
            this.f15409h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i8 = this.f15408g;
            if (i8 == 0) {
                this.f15408g = 1;
                m.b(obj);
                return ((l) n.a(this.f15409h, 1)).invoke(this);
            }
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f15408g = 2;
            m.b(obj);
            return obj;
        }
    }

    /* renamed from: o6.c$c, reason: collision with other inner class name */
    public static final class C0186c extends j {

        /* renamed from: g, reason: collision with root package name */
        private int f15410g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ p f15411h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Object f15412i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0186c(n6.d dVar, p pVar, Object obj) {
            super(dVar);
            this.f15411h = pVar;
            this.f15412i = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i8 = this.f15410g;
            if (i8 == 0) {
                this.f15410g = 1;
                m.b(obj);
                return ((p) n.a(this.f15411h, 2)).invoke(this.f15412i, this);
            }
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f15410g = 2;
            m.b(obj);
            return obj;
        }
    }

    public static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: g, reason: collision with root package name */
        private int f15413g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ p f15414h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Object f15415i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n6.d dVar, g gVar, p pVar, Object obj) {
            super(dVar, gVar);
            this.f15414h = pVar;
            this.f15415i = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i8 = this.f15413g;
            if (i8 == 0) {
                this.f15413g = 1;
                m.b(obj);
                return ((p) n.a(this.f15414h, 2)).invoke(this.f15415i, this);
            }
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f15413g = 2;
            m.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> n6.d<r> a(l<? super n6.d<? super T>, ? extends Object> lVar, n6.d<? super T> completion) {
        i.e(lVar, "<this>");
        i.e(completion, "completion");
        n6.d<?> dVarA = h.a(completion);
        if (lVar instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) lVar).create(dVarA);
        }
        g context = dVarA.getContext();
        return context == n6.h.f15051g ? new a(dVarA, lVar) : new b(dVarA, context, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R, T> n6.d<r> b(p<? super R, ? super n6.d<? super T>, ? extends Object> pVar, R r8, n6.d<? super T> completion) {
        i.e(pVar, "<this>");
        i.e(completion, "completion");
        n6.d<?> dVarA = h.a(completion);
        if (pVar instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) pVar).create(r8, dVarA);
        }
        g context = dVarA.getContext();
        return context == n6.h.f15051g ? new C0186c(dVarA, pVar, r8) : new d(dVarA, context, pVar, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> n6.d<T> c(n6.d<? super T> dVar) {
        n6.d<T> dVar2;
        i.e(dVar, "<this>");
        kotlin.coroutines.jvm.internal.d dVar3 = dVar instanceof kotlin.coroutines.jvm.internal.d ? (kotlin.coroutines.jvm.internal.d) dVar : null;
        return (dVar3 == null || (dVar2 = (n6.d<T>) dVar3.intercepted()) == null) ? dVar : dVar2;
    }
}
