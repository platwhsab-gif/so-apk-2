package x7;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.a0;
import okhttp3.c0;

/* loaded from: classes.dex */
public interface f<F, T> {

    public static abstract class a {
        protected static Type a(int i8, ParameterizedType parameterizedType) {
            return w.h(i8, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return w.i(type);
        }

        public f<?, a0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
            return null;
        }

        public f<c0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
            return null;
        }

        public f<?, String> e(Type type, Annotation[] annotationArr, s sVar) {
            return null;
        }
    }

    T a(F f8) throws IOException;
}
