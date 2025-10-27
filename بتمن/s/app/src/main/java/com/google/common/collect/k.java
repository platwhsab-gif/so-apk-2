package com.google.common.collect;

import java.util.Comparator;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final k f10421a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final k f10422b = new b(-1);

    /* renamed from: c, reason: collision with root package name */
    private static final k f10423c = new b(1);

    class a extends k {
        a() {
            super(null);
        }

        @Override // com.google.common.collect.k
        public k d(int i8, int i9) {
            return k(u2.d.e(i8, i9));
        }

        @Override // com.google.common.collect.k
        public k e(long j8, long j9) {
            return k(u2.f.a(j8, j9));
        }

        @Override // com.google.common.collect.k
        public <T> k f(T t8, T t9, Comparator<T> comparator) {
            return k(comparator.compare(t8, t9));
        }

        @Override // com.google.common.collect.k
        public k g(boolean z8, boolean z9) {
            return k(u2.a.a(z8, z9));
        }

        @Override // com.google.common.collect.k
        public k h(boolean z8, boolean z9) {
            return k(u2.a.a(z9, z8));
        }

        @Override // com.google.common.collect.k
        public int i() {
            return 0;
        }

        k k(int i8) {
            return i8 < 0 ? k.f10422b : i8 > 0 ? k.f10423c : k.f10421a;
        }
    }

    private static final class b extends k {

        /* renamed from: d, reason: collision with root package name */
        final int f10424d;

        b(int i8) {
            super(null);
            this.f10424d = i8;
        }

        @Override // com.google.common.collect.k
        public k d(int i8, int i9) {
            return this;
        }

        @Override // com.google.common.collect.k
        public k e(long j8, long j9) {
            return this;
        }

        @Override // com.google.common.collect.k
        public <T> k f(T t8, T t9, Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.k
        public k g(boolean z8, boolean z9) {
            return this;
        }

        @Override // com.google.common.collect.k
        public k h(boolean z8, boolean z9) {
            return this;
        }

        @Override // com.google.common.collect.k
        public int i() {
            return this.f10424d;
        }
    }

    private k() {
    }

    /* synthetic */ k(a aVar) {
        this();
    }

    public static k j() {
        return f10421a;
    }

    public abstract k d(int i8, int i9);

    public abstract k e(long j8, long j9);

    public abstract <T> k f(T t8, T t9, Comparator<T> comparator);

    public abstract k g(boolean z8, boolean z9);

    public abstract k h(boolean z8, boolean z9);

    public abstract int i();
}
