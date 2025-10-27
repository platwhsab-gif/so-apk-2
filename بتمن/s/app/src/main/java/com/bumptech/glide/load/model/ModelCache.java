package com.bumptech.glide.load.model;

import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* loaded from: classes.dex */
public class ModelCache<A, B> {

    /* renamed from: a, reason: collision with root package name */
    private final LruCache<b<A>, B> f3781a;

    class a extends LruCache<b<A>, B> {
        a(long j8) {
            super(j8);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.util.LruCache
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b<A> bVar, B b8) {
            bVar.c();
        }
    }

    static final class b<A> {

        /* renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f3783d = Util.f(0);

        /* renamed from: a, reason: collision with root package name */
        private int f3784a;

        /* renamed from: b, reason: collision with root package name */
        private int f3785b;

        /* renamed from: c, reason: collision with root package name */
        private A f3786c;

        private b() {
        }

        static <A> b<A> a(A a9, int i8, int i9) {
            b<A> bVar;
            Queue<b<?>> queue = f3783d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a9, i8, i9);
            return bVar;
        }

        private void b(A a9, int i8, int i9) {
            this.f3786c = a9;
            this.f3785b = i8;
            this.f3784a = i9;
        }

        public void c() {
            Queue<b<?>> queue = f3783d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3785b == bVar.f3785b && this.f3784a == bVar.f3784a && this.f3786c.equals(bVar.f3786c);
        }

        public int hashCode() {
            return (((this.f3784a * 31) + this.f3785b) * 31) + this.f3786c.hashCode();
        }
    }

    public ModelCache() {
        this(250L);
    }

    public ModelCache(long j8) {
        this.f3781a = new a(j8);
    }

    public B a(A a9, int i8, int i9) {
        b<A> bVarA = b.a(a9, i8, i9);
        B bG = this.f3781a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a9, int i8, int i9, B b8) {
        this.f3781a.k(b.a(a9, i8, i9), b8);
    }
}
