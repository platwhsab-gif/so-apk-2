package i3;

import f3.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    final Class<? super T> f12266a;

    /* renamed from: b, reason: collision with root package name */
    final Type f12267b;

    /* renamed from: c, reason: collision with root package name */
    final int f12268c;

    protected a() {
        Type typeD = d(getClass());
        this.f12267b = typeD;
        this.f12266a = (Class<? super T>) b.k(typeD);
        this.f12268c = typeD.hashCode();
    }

    a(Type type) {
        Type typeB = b.b((Type) f3.a.b(type));
        this.f12267b = typeB;
        this.f12266a = (Class<? super T>) b.k(typeB);
        this.f12268c = typeB.hashCode();
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    static Type d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return b.b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    public final Class<? super T> c() {
        return this.f12266a;
    }

    public final Type e() {
        return this.f12267b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.f(this.f12267b, ((a) obj).f12267b);
    }

    public final int hashCode() {
        return this.f12268c;
    }

    public final String toString() {
        return b.u(this.f12267b);
    }
}
