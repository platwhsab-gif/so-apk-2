package r7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
class f<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Class<?> f16412a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16413b;

    /* renamed from: c, reason: collision with root package name */
    private final Class[] f16414c;

    f(Class<?> cls, String str, Class... clsArr) {
        this.f16412a = cls;
        this.f16413b = str;
        this.f16414c = clsArr;
    }

    private Method a(Class<?> cls) throws SecurityException {
        Class<?> cls2;
        String str = this.f16413b;
        if (str == null) {
            return null;
        }
        Method methodB = b(cls, str, this.f16414c);
        if (methodB == null || (cls2 = this.f16412a) == null || cls2.isAssignableFrom(methodB.getReturnType())) {
            return methodB;
        }
        return null;
    }

    private static Method b(Class<?> cls, String str, Class[] clsArr) throws SecurityException {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    public Object c(T t8, Object... objArr) throws SecurityException, InvocationTargetException {
        Method methodA = a(t8.getClass());
        if (methodA == null) {
            throw new AssertionError("Method " + this.f16413b + " not supported for object " + t8);
        }
        try {
            return methodA.invoke(t8, objArr);
        } catch (IllegalAccessException e8) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodA);
            assertionError.initCause(e8);
            throw assertionError;
        }
    }

    public Object d(T t8, Object... objArr) throws SecurityException, InvocationTargetException {
        Method methodA = a(t8.getClass());
        if (methodA == null) {
            return null;
        }
        try {
            return methodA.invoke(t8, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public Object e(T t8, Object... objArr) {
        try {
            return d(t8, objArr);
        } catch (InvocationTargetException e8) {
            Throwable targetException = e8.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object f(T t8, Object... objArr) {
        try {
            return c(t8, objArr);
        } catch (InvocationTargetException e8) {
            Throwable targetException = e8.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public boolean g(T t8) {
        return a(t8.getClass()) != null;
    }
}
