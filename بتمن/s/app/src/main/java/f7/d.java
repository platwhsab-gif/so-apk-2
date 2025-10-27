package f7;

import k6.r;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import u6.q;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final q<e7.c<Object>, Object, n6.d<? super r>, Object> f11639a = (q) n.a(a.f11640g, 3);

    /* synthetic */ class a extends h implements q {

        /* renamed from: g, reason: collision with root package name */
        public static final a f11640g = new a();

        a() {
            super(3, e7.c.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // u6.q
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object d(e7.c<Object> cVar, Object obj, n6.d<? super r> dVar) {
            return cVar.emit(obj, dVar);
        }
    }
}
