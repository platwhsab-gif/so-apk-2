package x7;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public interface c<R, T> {

    public static abstract class a {
        protected static Type b(int i8, ParameterizedType parameterizedType) {
            return w.h(i8, parameterizedType);
        }

        protected static Class<?> c(Type type) {
            return w.i(type);
        }

        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, s sVar);
    }

    Type a();

    T b(b<R> bVar);
}
