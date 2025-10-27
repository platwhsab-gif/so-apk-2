package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class b0<K0, V0> {

    class a extends d<K0> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f10371a;

        a(Comparator comparator) {
            this.f10371a = comparator;
        }

        @Override // com.google.common.collect.b0.d
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.f10371a);
        }
    }

    private static final class b<V> implements s2.o<List<V>>, Serializable {

        /* renamed from: g, reason: collision with root package name */
        private final int f10372g;

        b(int i8) {
            this.f10372g = h.b(i8, "expectedValuesPerKey");
        }

        @Override // s2.o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f10372g);
        }
    }

    public static abstract class c<K0, V0> extends b0<K0, V0> {
        c() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> v<K, V> c();
    }

    public static abstract class d<K0> {

        class a extends c<K0, Object> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f10373a;

            a(int i8) {
                this.f10373a = i8;
            }

            @Override // com.google.common.collect.b0.c
            public <K extends K0, V> v<K, V> c() {
                return c0.b(d.this.c(), new b(this.f10373a));
            }
        }

        d() {
        }

        public c<K0, Object> a() {
            return b(2);
        }

        public c<K0, Object> b(int i8) {
            h.b(i8, "expectedValuesPerKey");
            return new a(i8);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    private b0() {
    }

    /* synthetic */ b0(a0 a0Var) {
        this();
    }

    public static d<Comparable> a() {
        return b(h0.b());
    }

    public static <K0> d<K0> b(Comparator<K0> comparator) {
        s2.j.i(comparator);
        return new a(comparator);
    }
}
