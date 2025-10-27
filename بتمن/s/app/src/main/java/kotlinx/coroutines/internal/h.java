package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k6.l;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static final int f14086a = d(Throwable.class, -1);

    /* renamed from: b, reason: collision with root package name */
    private static final ReentrantReadWriteLock f14087b = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private static final WeakHashMap<Class<? extends Throwable>, u6.l<Throwable, Throwable>> f14088c = new WeakHashMap<>();

    public static final class a extends kotlin.jvm.internal.j implements u6.l<Throwable, Throwable> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Constructor f14089g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Constructor constructor) {
            super(1);
            this.f14089g = constructor;
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object objA;
            Object objNewInstance;
            try {
                l.a aVar = k6.l.f14028g;
                objNewInstance = this.f14089g.newInstance(th.getMessage(), th);
            } catch (Throwable th2) {
                l.a aVar2 = k6.l.f14028g;
                objA = k6.l.a(k6.m.a(th2));
            }
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            }
            objA = k6.l.a((Throwable) objNewInstance);
            if (k6.l.c(objA)) {
                objA = null;
            }
            return (Throwable) objA;
        }
    }

    public static final class b extends kotlin.jvm.internal.j implements u6.l<Throwable, Throwable> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Constructor f14090g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor constructor) {
            super(1);
            this.f14090g = constructor;
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object objA;
            Object objNewInstance;
            try {
                l.a aVar = k6.l.f14028g;
                objNewInstance = this.f14090g.newInstance(th);
            } catch (Throwable th2) {
                l.a aVar2 = k6.l.f14028g;
                objA = k6.l.a(k6.m.a(th2));
            }
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            }
            objA = k6.l.a((Throwable) objNewInstance);
            if (k6.l.c(objA)) {
                objA = null;
            }
            return (Throwable) objA;
        }
    }

    public static final class c extends kotlin.jvm.internal.j implements u6.l<Throwable, Throwable> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Constructor f14091g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Constructor constructor) {
            super(1);
            this.f14091g = constructor;
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object objA;
            Object objNewInstance;
            try {
                l.a aVar = k6.l.f14028g;
                objNewInstance = this.f14091g.newInstance(th.getMessage());
            } catch (Throwable th2) {
                l.a aVar2 = k6.l.f14028g;
                objA = k6.l.a(k6.m.a(th2));
            }
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            }
            Throwable th3 = (Throwable) objNewInstance;
            th3.initCause(th);
            objA = k6.l.a(th3);
            if (k6.l.c(objA)) {
                objA = null;
            }
            return (Throwable) objA;
        }
    }

    public static final class d extends kotlin.jvm.internal.j implements u6.l<Throwable, Throwable> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Constructor f14092g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Constructor constructor) {
            super(1);
            this.f14092g = constructor;
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object objA;
            Object objNewInstance;
            try {
                l.a aVar = k6.l.f14028g;
                objNewInstance = this.f14092g.newInstance(new Object[0]);
            } catch (Throwable th2) {
                l.a aVar2 = k6.l.f14028g;
                objA = k6.l.a(k6.m.a(th2));
            }
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            }
            Throwable th3 = (Throwable) objNewInstance;
            th3.initCause(th);
            objA = k6.l.a(th3);
            if (k6.l.c(objA)) {
                objA = null;
            }
            return (Throwable) objA;
        }
    }

    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t9) {
            return m6.b.a(Integer.valueOf(((Constructor) t9).getParameterTypes().length), Integer.valueOf(((Constructor) t8).getParameterTypes().length));
        }
    }

    static final class f extends kotlin.jvm.internal.j implements u6.l {

        /* renamed from: g, reason: collision with root package name */
        public static final f f14093g = new f();

        f() {
            super(1);
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    static final class g extends kotlin.jvm.internal.j implements u6.l {

        /* renamed from: g, reason: collision with root package name */
        public static final g f14094g = new g();

        g() {
            super(1);
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    private static final u6.l<Throwable, Throwable> a(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new d(constructor);
        }
        if (length != 1) {
            if (length == 2 && kotlin.jvm.internal.i.a(parameterTypes[0], String.class) && kotlin.jvm.internal.i.a(parameterTypes[1], Throwable.class)) {
                return new a(constructor);
            }
            return null;
        }
        Class<?> cls = parameterTypes[0];
        if (kotlin.jvm.internal.i.a(cls, Throwable.class)) {
            return new b(constructor);
        }
        if (kotlin.jvm.internal.i.a(cls, String.class)) {
            return new c(constructor);
        }
        return null;
    }

    private static final int b(Class<?> cls, int i8) {
        do {
            int length = cls.getDeclaredFields().length;
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (!Modifier.isStatic(r0[i10].getModifiers())) {
                    i9++;
                }
            }
            i8 += i9;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i8;
    }

    static /* synthetic */ int c(Class cls, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        return b(cls, i8);
    }

    private static final int d(Class<?> cls, int i8) {
        Object objA;
        t6.a.b(cls);
        try {
            l.a aVar = k6.l.f14028g;
            objA = k6.l.a(Integer.valueOf(c(cls, 0, 1, null)));
        } catch (Throwable th) {
            l.a aVar2 = k6.l.f14028g;
            objA = k6.l.a(k6.m.a(th));
        }
        Integer numValueOf = Integer.valueOf(i8);
        if (k6.l.c(objA)) {
            objA = numValueOf;
        }
        return ((Number) objA).intValue();
    }

    public static final <E extends Throwable> E e(E e8) {
        Object objA;
        ReentrantReadWriteLock.ReadLock lock;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLock;
        if (e8 instanceof b7.e0) {
            try {
                l.a aVar = k6.l.f14028g;
                objA = k6.l.a(((b7.e0) e8).a());
            } catch (Throwable th) {
                l.a aVar2 = k6.l.f14028g;
                objA = k6.l.a(k6.m.a(th));
            }
            return (E) (k6.l.c(objA) ? null : objA);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f14087b;
        ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
        lock2.lock();
        try {
            u6.l<Throwable, Throwable> lVar = f14088c.get(e8.getClass());
            if (lVar != null) {
                return (E) lVar.invoke(e8);
            }
            int i8 = 0;
            if (f14086a != d(e8.getClass(), 0)) {
                lock = reentrantReadWriteLock.readLock();
                readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i9 = 0; i9 < readHoldCount; i9++) {
                    lock.unlock();
                }
                writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    f14088c.put(e8.getClass(), f.f14093g);
                    k6.r rVar = k6.r.f14034a;
                    return null;
                } finally {
                    while (i8 < readHoldCount) {
                        lock.lock();
                        i8++;
                    }
                    writeLock.unlock();
                }
            }
            Iterator it = l6.e.j(e8.getClass().getConstructors(), new e()).iterator();
            u6.l<Throwable, Throwable> lVarA = null;
            while (it.hasNext() && (lVarA = a((Constructor) it.next())) == null) {
            }
            ReentrantReadWriteLock reentrantReadWriteLock2 = f14087b;
            lock = reentrantReadWriteLock2.readLock();
            readHoldCount = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
            for (int i10 = 0; i10 < readHoldCount; i10++) {
                lock.unlock();
            }
            writeLock = reentrantReadWriteLock2.writeLock();
            writeLock.lock();
            try {
                f14088c.put(e8.getClass(), lVarA == null ? g.f14094g : lVarA);
                k6.r rVar2 = k6.r.f14034a;
                while (i8 < readHoldCount) {
                    lock.lock();
                    i8++;
                }
                writeLock.unlock();
                if (lVarA == null) {
                    return null;
                }
                return (E) lVarA.invoke(e8);
            } finally {
                while (i8 < readHoldCount) {
                    lock.lock();
                    i8++;
                }
                writeLock.unlock();
            }
        } finally {
            lock2.unlock();
        }
    }
}
