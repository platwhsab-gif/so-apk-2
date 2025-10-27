package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, C0059a> f3574a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final b f3575b = new b();

    /* renamed from: com.bumptech.glide.load.engine.cache.a$a, reason: collision with other inner class name */
    private static class C0059a {

        /* renamed from: a, reason: collision with root package name */
        final Lock f3576a = new ReentrantLock();

        /* renamed from: b, reason: collision with root package name */
        int f3577b;

        C0059a() {
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Queue<C0059a> f3578a = new ArrayDeque();

        b() {
        }

        C0059a a() {
            C0059a c0059aPoll;
            synchronized (this.f3578a) {
                c0059aPoll = this.f3578a.poll();
            }
            return c0059aPoll == null ? new C0059a() : c0059aPoll;
        }

        void b(C0059a c0059a) {
            synchronized (this.f3578a) {
                if (this.f3578a.size() < 10) {
                    this.f3578a.offer(c0059a);
                }
            }
        }
    }

    a() {
    }

    void a(String str) {
        C0059a c0059aA;
        synchronized (this) {
            c0059aA = this.f3574a.get(str);
            if (c0059aA == null) {
                c0059aA = this.f3575b.a();
                this.f3574a.put(str, c0059aA);
            }
            c0059aA.f3577b++;
        }
        c0059aA.f3576a.lock();
    }

    void b(String str) {
        C0059a c0059a;
        synchronized (this) {
            c0059a = (C0059a) Preconditions.d(this.f3574a.get(str));
            int i8 = c0059a.f3577b;
            if (i8 < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c0059a.f3577b);
            }
            int i9 = i8 - 1;
            c0059a.f3577b = i9;
            if (i9 == 0) {
                C0059a c0059aRemove = this.f3574a.remove(str);
                if (!c0059aRemove.equals(c0059a)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c0059a + ", but actually removed: " + c0059aRemove + ", safeKey: " + str);
                }
                this.f3575b.b(c0059aRemove);
            }
        }
        c0059a.f3576a.unlock();
    }
}
