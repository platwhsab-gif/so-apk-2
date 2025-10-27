package f3;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes.dex */
public abstract class l {

    class a extends l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f11615a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f11616b;

        a(Method method, Object obj) {
            this.f11615a = method;
            this.f11616b = obj;
        }

        @Override // f3.l
        public <T> T c(Class<T> cls) throws Exception {
            l.a(cls);
            return (T) this.f11615a.invoke(this.f11616b, cls);
        }
    }

    class b extends l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f11617a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11618b;

        b(Method method, int i8) {
            this.f11617a = method;
            this.f11618b = i8;
        }

        @Override // f3.l
        public <T> T c(Class<T> cls) throws Exception {
            l.a(cls);
            return (T) this.f11617a.invoke(null, cls, Integer.valueOf(this.f11618b));
        }
    }

    class c extends l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f11619a;

        c(Method method) {
            this.f11619a = method;
        }

        @Override // f3.l
        public <T> T c(Class<T> cls) throws Exception {
            l.a(cls);
            return (T) this.f11619a.invoke(null, cls, Object.class);
        }
    }

    class d extends l {
        d() {
        }

        @Override // f3.l
        public <T> T c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static l b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    return new c(declaredMethod3);
                }
            } catch (Exception unused3) {
                return new d();
            }
        }
    }

    public abstract <T> T c(Class<T> cls) throws Exception;
}
