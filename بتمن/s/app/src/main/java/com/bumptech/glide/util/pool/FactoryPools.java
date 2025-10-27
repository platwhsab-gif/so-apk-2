package com.bumptech.glide.util.pool;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import w.e;
import w.g;

/* loaded from: classes.dex */
public final class FactoryPools {

    /* renamed from: a, reason: collision with root package name */
    private static final Resetter<Object> f4279a = new a();

    public interface Factory<T> {
        T a();
    }

    public interface Poolable {
        StateVerifier h();
    }

    public interface Resetter<T> {
        void a(T t8);
    }

    class a implements Resetter<Object> {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
        public void a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements Factory<List<T>> {
        b() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<T> a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements Resetter<List<T>> {
        c() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<T> list) {
            list.clear();
        }
    }

    private static final class d<T> implements e<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Factory<T> f4280a;

        /* renamed from: b, reason: collision with root package name */
        private final Resetter<T> f4281b;

        /* renamed from: c, reason: collision with root package name */
        private final e<T> f4282c;

        d(e<T> eVar, Factory<T> factory, Resetter<T> resetter) {
            this.f4282c = eVar;
            this.f4280a = factory;
            this.f4281b = resetter;
        }

        @Override // w.e
        public boolean a(T t8) {
            if (t8 instanceof Poolable) {
                ((Poolable) t8).h().b(true);
            }
            this.f4281b.a(t8);
            return this.f4282c.a(t8);
        }

        @Override // w.e
        public T b() {
            T tB = this.f4282c.b();
            if (tB == null) {
                tB = this.f4280a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof Poolable) {
                tB.h().b(false);
            }
            return (T) tB;
        }
    }

    private FactoryPools() {
    }

    private static <T extends Poolable> e<T> a(e<T> eVar, Factory<T> factory) {
        return b(eVar, factory, c());
    }

    private static <T> e<T> b(e<T> eVar, Factory<T> factory, Resetter<T> resetter) {
        return new d(eVar, factory, resetter);
    }

    private static <T> Resetter<T> c() {
        return (Resetter<T>) f4279a;
    }

    public static <T extends Poolable> e<T> d(int i8, Factory<T> factory) {
        return a(new g(i8), factory);
    }

    public static <T> e<List<T>> e() {
        return f(20);
    }

    public static <T> e<List<T>> f(int i8) {
        return b(new g(i8), new b(), new c());
    }
}
