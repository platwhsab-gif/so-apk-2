package x7;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d;
import x7.w;

/* loaded from: classes.dex */
abstract class i<ResponseT, ReturnT> extends t<ReturnT> {

    /* renamed from: a, reason: collision with root package name */
    private final q f18789a;

    /* renamed from: b, reason: collision with root package name */
    private final d.a f18790b;

    /* renamed from: c, reason: collision with root package name */
    private final f<c0, ResponseT> f18791c;

    static final class a<ResponseT, ReturnT> extends i<ResponseT, ReturnT> {

        /* renamed from: d, reason: collision with root package name */
        private final x7.c<ResponseT, ReturnT> f18792d;

        a(q qVar, d.a aVar, f<c0, ResponseT> fVar, x7.c<ResponseT, ReturnT> cVar) {
            super(qVar, aVar, fVar);
            this.f18792d = cVar;
        }

        @Override // x7.i
        protected ReturnT c(x7.b<ResponseT> bVar, Object[] objArr) {
            return this.f18792d.b(bVar);
        }
    }

    static final class b<ResponseT> extends i<ResponseT, Object> {

        /* renamed from: d, reason: collision with root package name */
        private final x7.c<ResponseT, x7.b<ResponseT>> f18793d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f18794e;

        b(q qVar, d.a aVar, f<c0, ResponseT> fVar, x7.c<ResponseT, x7.b<ResponseT>> cVar, boolean z8) {
            super(qVar, aVar, fVar);
            this.f18793d = cVar;
            this.f18794e = z8;
        }

        @Override // x7.i
        protected Object c(x7.b<ResponseT> bVar, Object[] objArr) {
            x7.b<ResponseT> bVarB = this.f18793d.b(bVar);
            n6.d dVar = (n6.d) objArr[objArr.length - 1];
            try {
                return this.f18794e ? k.b(bVarB, dVar) : k.a(bVarB, dVar);
            } catch (Exception e8) {
                return k.d(e8, dVar);
            }
        }
    }

    static final class c<ResponseT> extends i<ResponseT, Object> {

        /* renamed from: d, reason: collision with root package name */
        private final x7.c<ResponseT, x7.b<ResponseT>> f18795d;

        c(q qVar, d.a aVar, f<c0, ResponseT> fVar, x7.c<ResponseT, x7.b<ResponseT>> cVar) {
            super(qVar, aVar, fVar);
            this.f18795d = cVar;
        }

        @Override // x7.i
        protected Object c(x7.b<ResponseT> bVar, Object[] objArr) {
            x7.b<ResponseT> bVarB = this.f18795d.b(bVar);
            n6.d dVar = (n6.d) objArr[objArr.length - 1];
            try {
                return k.c(bVarB, dVar);
            } catch (Exception e8) {
                return k.d(e8, dVar);
            }
        }
    }

    i(q qVar, d.a aVar, f<c0, ResponseT> fVar) {
        this.f18789a = qVar;
        this.f18790b = aVar;
        this.f18791c = fVar;
    }

    private static <ResponseT, ReturnT> x7.c<ResponseT, ReturnT> d(s sVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (x7.c<ResponseT, ReturnT>) sVar.a(type, annotationArr);
        } catch (RuntimeException e8) {
            throw w.o(method, e8, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> f<c0, ResponseT> e(s sVar, Method method, Type type) {
        try {
            return sVar.i(type, method.getAnnotations());
        } catch (RuntimeException e8) {
            throw w.o(method, e8, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> i<ResponseT, ReturnT> f(s sVar, Method method, q qVar) {
        Type genericReturnType;
        boolean z8;
        boolean z9 = qVar.f18899k;
        Annotation[] annotations = method.getAnnotations();
        if (z9) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeG = w.g(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (w.i(typeG) == r.class && (typeG instanceof ParameterizedType)) {
                typeG = w.h(0, (ParameterizedType) typeG);
                z8 = true;
            } else {
                z8 = false;
            }
            genericReturnType = new w.b(null, x7.b.class, typeG);
            annotations = v.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z8 = false;
        }
        x7.c cVarD = d(sVar, method, genericReturnType, annotations);
        Type typeA = cVarD.a();
        if (typeA == b0.class) {
            throw w.n(method, "'" + w.i(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == r.class) {
            throw w.n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (qVar.f18891c.equals("HEAD") && !Void.class.equals(typeA)) {
            throw w.n(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        f fVarE = e(sVar, method, typeA);
        d.a aVar = sVar.f18929b;
        return !z9 ? new a(qVar, aVar, fVarE, cVarD) : z8 ? new c(qVar, aVar, fVarE, cVarD) : new b(qVar, aVar, fVarE, cVarD, false);
    }

    @Override // x7.t
    final ReturnT a(Object[] objArr) {
        return c(new l(this.f18789a, objArr, this.f18790b, this.f18791c), objArr);
    }

    protected abstract ReturnT c(x7.b<ResponseT> bVar, Object[] objArr);
}
