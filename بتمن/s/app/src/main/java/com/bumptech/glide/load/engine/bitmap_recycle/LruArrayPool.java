package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class LruArrayPool implements ArrayPool {

    /* renamed from: a, reason: collision with root package name */
    private final d<a, Object> f3490a;

    /* renamed from: b, reason: collision with root package name */
    private final b f3491b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f3492c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.bumptech.glide.load.engine.bitmap_recycle.a<?>> f3493d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3494e;

    /* renamed from: f, reason: collision with root package name */
    private int f3495f;

    private static final class a implements f {

        /* renamed from: a, reason: collision with root package name */
        private final b f3496a;

        /* renamed from: b, reason: collision with root package name */
        int f3497b;

        /* renamed from: c, reason: collision with root package name */
        private Class<?> f3498c;

        a(b bVar) {
            this.f3496a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.f
        public void a() {
            this.f3496a.c(this);
        }

        void b(int i8, Class<?> cls) {
            this.f3497b = i8;
            this.f3498c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3497b == aVar.f3497b && this.f3498c == aVar.f3498c;
        }

        public int hashCode() {
            int i8 = this.f3497b * 31;
            Class<?> cls = this.f3498c;
            return i8 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f3497b + "array=" + this.f3498c + '}';
        }
    }

    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i8, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i8, cls);
            return aVarB;
        }
    }

    public LruArrayPool() {
        this.f3490a = new d<>();
        this.f3491b = new b();
        this.f3492c = new HashMap();
        this.f3493d = new HashMap();
        this.f3494e = 4194304;
    }

    public LruArrayPool(int i8) {
        this.f3490a = new d<>();
        this.f3491b = new b();
        this.f3492c = new HashMap();
        this.f3493d = new HashMap();
        this.f3494e = i8;
    }

    private void f(int i8, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = (Integer) navigableMapM.get(Integer.valueOf(i8));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i8 + ", this: " + this);
        }
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(i8);
        if (iIntValue == 1) {
            navigableMapM.remove(numValueOf);
        } else {
            navigableMapM.put(numValueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    private void g() {
        h(this.f3494e);
    }

    private void h(int i8) {
        while (this.f3495f > i8) {
            Object objF = this.f3490a.f();
            Preconditions.d(objF);
            com.bumptech.glide.load.engine.bitmap_recycle.a aVarI = i(objF);
            this.f3495f -= aVarI.b(objF) * aVarI.a();
            f(aVarI.b(objF), objF.getClass());
            if (Log.isLoggable(aVarI.L(), 2)) {
                Log.v(aVarI.L(), "evicted: " + aVarI.b(objF));
            }
        }
    }

    private <T> com.bumptech.glide.load.engine.bitmap_recycle.a<T> i(T t8) {
        return j(t8.getClass());
    }

    private <T> com.bumptech.glide.load.engine.bitmap_recycle.a<T> j(Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> byteArrayAdapter = (com.bumptech.glide.load.engine.bitmap_recycle.a) this.f3493d.get(cls);
        if (byteArrayAdapter == null) {
            if (cls.equals(int[].class)) {
                byteArrayAdapter = new IntegerArrayAdapter();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                byteArrayAdapter = new ByteArrayAdapter();
            }
            this.f3493d.put(cls, byteArrayAdapter);
        }
        return byteArrayAdapter;
    }

    private <T> T k(a aVar) {
        return (T) this.f3490a.a(aVar);
    }

    private <T> T l(a aVar, Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarJ = j(cls);
        T t8 = (T) k(aVar);
        if (t8 != null) {
            this.f3495f -= aVarJ.b(t8) * aVarJ.a();
            f(aVarJ.b(t8), cls);
        }
        if (t8 != null) {
            return t8;
        }
        if (Log.isLoggable(aVarJ.L(), 2)) {
            Log.v(aVarJ.L(), "Allocated " + aVar.f3497b + " bytes");
        }
        return aVarJ.newArray(aVar.f3497b);
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f3492c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3492c.put(cls, treeMap);
        return treeMap;
    }

    private boolean n() {
        int i8 = this.f3495f;
        return i8 == 0 || this.f3494e / i8 >= 2;
    }

    private boolean o(int i8) {
        return i8 <= this.f3494e / 2;
    }

    private boolean p(int i8, Integer num) {
        return num != null && (n() || num.intValue() <= i8 * 8);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void a(int i8) {
        try {
            if (i8 >= 40) {
                b();
            } else if (i8 >= 20 || i8 == 15) {
                h(this.f3494e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void b() {
        h(0);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> T c(int i8, Class<T> cls) {
        return (T) l(this.f3491b.e(i8, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> void d(T t8) {
        Class<?> cls = t8.getClass();
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarJ = j(cls);
        int iB = aVarJ.b(t8);
        int iA = aVarJ.a() * iB;
        if (o(iA)) {
            a aVarE = this.f3491b.e(iB, cls);
            this.f3490a.d(aVarE, t8);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = (Integer) navigableMapM.get(Integer.valueOf(aVarE.f3497b));
            Integer numValueOf = Integer.valueOf(aVarE.f3497b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f3495f += iA;
            g();
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> T e(int i8, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i8));
        return (T) l(p(i8, numCeilingKey) ? this.f3491b.e(numCeilingKey.intValue(), cls) : this.f3491b.e(i8, cls), cls);
    }
}
