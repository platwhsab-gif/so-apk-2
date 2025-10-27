package com.bumptech.glide.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LruCache<T, Y> {

    /* renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f4264a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b, reason: collision with root package name */
    private final long f4265b;

    /* renamed from: c, reason: collision with root package name */
    private long f4266c;

    /* renamed from: d, reason: collision with root package name */
    private long f4267d;

    static final class a<Y> {

        /* renamed from: a, reason: collision with root package name */
        final Y f4268a;

        /* renamed from: b, reason: collision with root package name */
        final int f4269b;

        a(Y y8, int i8) {
            this.f4268a = y8;
            this.f4269b = i8;
        }
    }

    public LruCache(long j8) {
        this.f4265b = j8;
        this.f4266c = j8;
    }

    private void f() {
        m(this.f4266c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t8) {
        a<Y> aVar;
        aVar = this.f4264a.get(t8);
        return aVar != null ? aVar.f4268a : null;
    }

    public synchronized long h() {
        return this.f4266c;
    }

    protected int i(Y y8) {
        return 1;
    }

    protected void j(T t8, Y y8) {
    }

    public synchronized Y k(T t8, Y y8) {
        int i8 = i(y8);
        long j8 = i8;
        if (j8 >= this.f4266c) {
            j(t8, y8);
            return null;
        }
        if (y8 != null) {
            this.f4267d += j8;
        }
        a<Y> aVarPut = this.f4264a.put(t8, y8 == null ? null : new a<>(y8, i8));
        if (aVarPut != null) {
            this.f4267d -= aVarPut.f4269b;
            if (!aVarPut.f4268a.equals(y8)) {
                j(t8, aVarPut.f4268a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f4268a : null;
    }

    public synchronized Y l(T t8) {
        a<Y> aVarRemove = this.f4264a.remove(t8);
        if (aVarRemove == null) {
            return null;
        }
        this.f4267d -= aVarRemove.f4269b;
        return aVarRemove.f4268a;
    }

    protected synchronized void m(long j8) {
        while (this.f4267d > j8) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f4264a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f4267d -= value.f4269b;
            T key = next.getKey();
            it.remove();
            j(key, value.f4268a);
        }
    }
}
