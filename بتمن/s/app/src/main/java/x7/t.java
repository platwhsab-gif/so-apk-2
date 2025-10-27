package x7;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
abstract class t<T> {
    t() {
    }

    static <T> t<T> b(s sVar, Method method) {
        q qVarB = q.b(sVar, method);
        Type genericReturnType = method.getGenericReturnType();
        if (w.k(genericReturnType)) {
            throw w.n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return i.f(sVar, method, qVarB);
        }
        throw w.n(method, "Service methods cannot return void.", new Object[0]);
    }

    abstract T a(Object[] objArr);
}
