package x2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
final class s extends i {

    /* renamed from: a, reason: collision with root package name */
    private final Set<Class<?>> f18727a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<Class<?>> f18728b;

    /* renamed from: c, reason: collision with root package name */
    private final Set<Class<?>> f18729c;

    /* renamed from: d, reason: collision with root package name */
    private final b f18730d;

    static class a implements y2.c {

        /* renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f18731a;

        /* renamed from: b, reason: collision with root package name */
        private final y2.c f18732b;

        public a(Set<Class<?>> set, y2.c cVar) {
            this.f18731a = set;
            this.f18732b = cVar;
        }
    }

    s(x2.a<?> aVar, b bVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (e eVar : aVar.f()) {
            boolean zD = eVar.d();
            Class<?> clsB = eVar.b();
            if (zD) {
                hashSet.add(clsB);
            } else {
                hashSet2.add(clsB);
            }
        }
        if (!aVar.h().isEmpty()) {
            hashSet.add(y2.c.class);
        }
        this.f18727a = Collections.unmodifiableSet(hashSet);
        this.f18728b = Collections.unmodifiableSet(hashSet2);
        this.f18729c = aVar.h();
        this.f18730d = bVar;
    }

    @Override // x2.i, x2.b
    public final <T> T a(Class<T> cls) {
        if (!this.f18727a.contains(cls)) {
            throw new IllegalArgumentException(String.format("Requesting %s is not allowed.", cls));
        }
        T t8 = (T) this.f18730d.a(cls);
        return !cls.equals(y2.c.class) ? t8 : (T) new a(this.f18729c, (y2.c) t8);
    }

    @Override // x2.b
    public final <T> b3.a<T> b(Class<T> cls) {
        if (this.f18728b.contains(cls)) {
            return this.f18730d.b(cls);
        }
        throw new IllegalArgumentException(String.format("Requesting Provider<%s> is not allowed.", cls));
    }
}
