package f3;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Map<Type, com.google.gson.h<?>> f11560a;

    /* renamed from: b, reason: collision with root package name */
    private final h3.b f11561b = h3.b.a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements f3.h<T> {
        a() {
        }

        @Override // f3.h
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements f3.h<T> {
        b() {
        }

        @Override // f3.h
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: f3.c$c, reason: collision with other inner class name */
    class C0116c<T> implements f3.h<T> {
        C0116c() {
        }

        @Override // f3.h
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> implements f3.h<T> {
        d() {
        }

        @Override // f3.h
        public T a() {
            return (T) new f3.g();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class e<T> implements f3.h<T> {

        /* renamed from: a, reason: collision with root package name */
        private final f3.l f11566a = f3.l.b();

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f11567b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f11568c;

        e(Class cls, Type type) {
            this.f11567b = cls;
            this.f11568c = type;
        }

        @Override // f3.h
        public T a() {
            try {
                return (T) this.f11566a.c(this.f11567b);
            } catch (Exception e8) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f11568c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e8);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class f<T> implements f3.h<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.h f11570a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f11571b;

        f(com.google.gson.h hVar, Type type) {
            this.f11570a = hVar;
            this.f11571b = type;
        }

        @Override // f3.h
        public T a() {
            return (T) this.f11570a.a(this.f11571b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class g<T> implements f3.h<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.h f11573a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f11574b;

        g(com.google.gson.h hVar, Type type) {
            this.f11573a = hVar;
            this.f11574b = type;
        }

        @Override // f3.h
        public T a() {
            return (T) this.f11573a.a(this.f11574b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class h<T> implements f3.h<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f11576a;

        h(Constructor constructor) {
            this.f11576a = constructor;
        }

        @Override // f3.h
        public T a() {
            try {
                return (T) this.f11576a.newInstance(null);
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            } catch (InstantiationException e9) {
                throw new RuntimeException("Failed to invoke " + this.f11576a + " with no args", e9);
            } catch (InvocationTargetException e10) {
                throw new RuntimeException("Failed to invoke " + this.f11576a + " with no args", e10.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class i<T> implements f3.h<T> {
        i() {
        }

        @Override // f3.h
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class j<T> implements f3.h<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f11579a;

        j(Type type) {
            this.f11579a = type;
        }

        @Override // f3.h
        public T a() {
            Type type = this.f11579a;
            if (!(type instanceof ParameterizedType)) {
                throw new com.google.gson.m("Invalid EnumSet type: " + this.f11579a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new com.google.gson.m("Invalid EnumSet type: " + this.f11579a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class k<T> implements f3.h<T> {
        k() {
        }

        @Override // f3.h
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class l<T> implements f3.h<T> {
        l() {
        }

        @Override // f3.h
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class m<T> implements f3.h<T> {
        m() {
        }

        @Override // f3.h
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class n<T> implements f3.h<T> {
        n() {
        }

        @Override // f3.h
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public c(Map<Type, com.google.gson.h<?>> map) {
        this.f11560a = map;
    }

    private <T> f3.h<T> b(Class<? super T> cls) throws SecurityException {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f11561b.b(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> f3.h<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new i() : EnumSet.class.isAssignableFrom(cls) ? new j(type) : Set.class.isAssignableFrom(cls) ? new k() : Queue.class.isAssignableFrom(cls) ? new l() : new m();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new n() : ConcurrentMap.class.isAssignableFrom(cls) ? new a() : SortedMap.class.isAssignableFrom(cls) ? new b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(i3.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new d() : new C0116c();
        }
        return null;
    }

    private <T> f3.h<T> d(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    public <T> f3.h<T> a(i3.a<T> aVar) throws SecurityException {
        Type typeE = aVar.e();
        Class<? super T> clsC = aVar.c();
        com.google.gson.h<?> hVar = this.f11560a.get(typeE);
        if (hVar != null) {
            return new f(hVar, typeE);
        }
        com.google.gson.h<?> hVar2 = this.f11560a.get(clsC);
        if (hVar2 != null) {
            return new g(hVar2, typeE);
        }
        f3.h<T> hVarB = b(clsC);
        if (hVarB != null) {
            return hVarB;
        }
        f3.h<T> hVarC = c(typeE, clsC);
        return hVarC != null ? hVarC : d(typeE, clsC);
    }

    public String toString() {
        return this.f11560a.toString();
    }
}
