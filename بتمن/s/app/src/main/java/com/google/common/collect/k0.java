package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;

/* loaded from: classes.dex */
final class k0<K, V> extends r<K, V> {

    /* renamed from: n, reason: collision with root package name */
    static final r<Object, Object> f10425n = new k0(null, new Object[0], 0);

    /* renamed from: k, reason: collision with root package name */
    private final transient Object f10426k;

    /* renamed from: l, reason: collision with root package name */
    final transient Object[] f10427l;

    /* renamed from: m, reason: collision with root package name */
    private final transient int f10428m;

    static class a<K, V> extends s<Map.Entry<K, V>> {

        /* renamed from: i, reason: collision with root package name */
        private final transient r<K, V> f10429i;

        /* renamed from: j, reason: collision with root package name */
        private final transient Object[] f10430j;

        /* renamed from: k, reason: collision with root package name */
        private final transient int f10431k;

        /* renamed from: l, reason: collision with root package name */
        private final transient int f10432l;

        /* renamed from: com.google.common.collect.k0$a$a, reason: collision with other inner class name */
        class C0080a extends q<Map.Entry<K, V>> {
            C0080a() {
            }

            @Override // com.google.common.collect.o
            public boolean g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f10432l;
            }

            @Override // java.util.List
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i8) {
                s2.j.g(i8, a.this.f10432l);
                int i9 = i8 * 2;
                Object obj = a.this.f10430j[a.this.f10431k + i9];
                obj.getClass();
                Object obj2 = a.this.f10430j[i9 + (a.this.f10431k ^ 1)];
                obj2.getClass();
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
        }

        a(r<K, V> rVar, Object[] objArr, int i8, int i9) {
            this.f10429i = rVar;
            this.f10430j = objArr;
            this.f10431k = i8;
            this.f10432l = i9;
        }

        @Override // com.google.common.collect.o
        int b(Object[] objArr, int i8) {
            return a().b(objArr, i8);
        }

        @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f10429i.get(key));
        }

        @Override // com.google.common.collect.o
        boolean g() {
            return true;
        }

        @Override // com.google.common.collect.s, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: i */
        public s0<Map.Entry<K, V>> iterator() {
            return a().iterator();
        }

        @Override // com.google.common.collect.s
        q<Map.Entry<K, V>> n() {
            return new C0080a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f10432l;
        }
    }

    static final class b<K> extends s<K> {

        /* renamed from: i, reason: collision with root package name */
        private final transient r<K, ?> f10434i;

        /* renamed from: j, reason: collision with root package name */
        private final transient q<K> f10435j;

        b(r<K, ?> rVar, q<K> qVar) {
            this.f10434i = rVar;
            this.f10435j = qVar;
        }

        @Override // com.google.common.collect.s, com.google.common.collect.o
        public q<K> a() {
            return this.f10435j;
        }

        @Override // com.google.common.collect.o
        int b(Object[] objArr, int i8) {
            return a().b(objArr, i8);
        }

        @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f10434i.get(obj) != null;
        }

        @Override // com.google.common.collect.o
        boolean g() {
            return true;
        }

        @Override // com.google.common.collect.s, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: i */
        public s0<K> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f10434i.size();
        }
    }

    static final class c extends q<Object> {

        /* renamed from: i, reason: collision with root package name */
        private final transient Object[] f10436i;

        /* renamed from: j, reason: collision with root package name */
        private final transient int f10437j;

        /* renamed from: k, reason: collision with root package name */
        private final transient int f10438k;

        c(Object[] objArr, int i8, int i9) {
            this.f10436i = objArr;
            this.f10437j = i8;
            this.f10438k = i9;
        }

        @Override // com.google.common.collect.o
        boolean g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i8) {
            s2.j.g(i8, this.f10438k);
            Object obj = this.f10436i[(i8 * 2) + this.f10437j];
            obj.getClass();
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f10438k;
        }
    }

    private k0(Object obj, Object[] objArr, int i8) {
        this.f10426k = obj;
        this.f10427l = objArr;
        this.f10428m = i8;
    }

    static <K, V> k0<K, V> l(int i8, Object[] objArr) {
        if (i8 == 0) {
            return (k0) f10425n;
        }
        if (i8 != 1) {
            s2.j.k(i8, objArr.length >> 1);
            return new k0<>(m(objArr, i8, s.j(i8), 0), objArr, i8);
        }
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        h.a(obj, obj2);
        return new k0<>(null, objArr, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        r11[r5] = (byte) r1;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
    
        r11[r5] = (short) r1;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        r11[r6] = r1;
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.Object m(java.lang.Object[] r9, int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.k0.m(java.lang.Object[], int, int, int):java.lang.Object");
    }

    private static IllegalArgumentException n(Object obj, Object obj2, Object[] objArr, int i8) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i8]);
        String strValueOf4 = String.valueOf(objArr[i8 ^ 1]);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
        sb.append("Multiple entries with same key: ");
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        sb.append(" and ");
        sb.append(strValueOf3);
        sb.append("=");
        sb.append(strValueOf4);
        return new IllegalArgumentException(sb.toString());
    }

    static Object o(Object obj, Object[] objArr, int i8, int i9, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i8 == 1) {
            Object obj3 = objArr[i9];
            obj3.getClass();
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i9 ^ 1];
            obj4.getClass();
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iA = n.a(obj2.hashCode());
            while (true) {
                int i10 = iA & length;
                int i11 = bArr[i10] & 255;
                if (i11 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i11])) {
                    return objArr[i11 ^ 1];
                }
                iA = i10 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iA2 = n.a(obj2.hashCode());
            while (true) {
                int i12 = iA2 & length2;
                int i13 = sArr[i12] & 65535;
                if (i13 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iA2 = i12 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iA3 = n.a(obj2.hashCode());
            while (true) {
                int i14 = iA3 & length3;
                int i15 = iArr[i14];
                if (i15 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iA3 = i14 + 1;
            }
        }
    }

    @Override // com.google.common.collect.r
    s<Map.Entry<K, V>> d() {
        return new a(this, this.f10427l, 0, this.f10428m);
    }

    @Override // com.google.common.collect.r
    s<K> e() {
        return new b(this, new c(this.f10427l, 0, this.f10428m));
    }

    @Override // com.google.common.collect.r
    o<V> f() {
        return new c(this.f10427l, 1, this.f10428m);
    }

    @Override // com.google.common.collect.r, java.util.Map
    public V get(Object obj) {
        V v8 = (V) o(this.f10426k, this.f10427l, this.f10428m, 0, obj);
        if (v8 == null) {
            return null;
        }
        return v8;
    }

    @Override // com.google.common.collect.r
    boolean h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f10428m;
    }
}
