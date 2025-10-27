package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SqlDateTypeAdapter;
import com.google.gson.internal.bind.TimeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: v, reason: collision with root package name */
    private static final i3.a<?> f10585v = i3.a.a(Object.class);

    /* renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Map<i3.a<?>, C0084f<?>>> f10586a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<i3.a<?>, v<?>> f10587b;

    /* renamed from: c, reason: collision with root package name */
    private final f3.c f10588c;

    /* renamed from: d, reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f10589d;

    /* renamed from: e, reason: collision with root package name */
    final List<w> f10590e;

    /* renamed from: f, reason: collision with root package name */
    final Excluder f10591f;

    /* renamed from: g, reason: collision with root package name */
    final com.google.gson.e f10592g;

    /* renamed from: h, reason: collision with root package name */
    final Map<Type, h<?>> f10593h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f10594i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f10595j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f10596k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f10597l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f10598m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f10599n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f10600o;

    /* renamed from: p, reason: collision with root package name */
    final String f10601p;

    /* renamed from: q, reason: collision with root package name */
    final int f10602q;

    /* renamed from: r, reason: collision with root package name */
    final int f10603r;

    /* renamed from: s, reason: collision with root package name */
    final u f10604s;

    /* renamed from: t, reason: collision with root package name */
    final List<w> f10605t;

    /* renamed from: u, reason: collision with root package name */
    final List<w> f10606u;

    class a extends v<Number> {
        a() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return Double.valueOf(aVar.L());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.F();
            } else {
                f.d(number.doubleValue());
                cVar.b0(number);
            }
        }
    }

    class b extends v<Number> {
        b() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return Float.valueOf((float) aVar.L());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.F();
            } else {
                f.d(number.floatValue());
                cVar.b0(number);
            }
        }
    }

    class c extends v<Number> {
        c() {
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return Long.valueOf(aVar.N());
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.F();
            } else {
                cVar.c0(number.toString());
            }
        }
    }

    class d extends v<AtomicLong> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f10609a;

        d(v vVar) {
            this.f10609a = vVar;
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(j3.a aVar) throws IOException {
            return new AtomicLong(((Number) this.f10609a.b(aVar)).longValue());
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, AtomicLong atomicLong) throws IOException {
            this.f10609a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    class e extends v<AtomicLongArray> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f10610a;

        e(v vVar) {
            this.f10610a = vVar;
        }

        @Override // com.google.gson.v
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(j3.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.u()) {
                arrayList.add(Long.valueOf(((Number) this.f10610a.b(aVar)).longValue()));
            }
            aVar.l();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i8 = 0; i8 < size; i8++) {
                atomicLongArray.set(i8, ((Long) arrayList.get(i8)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.v
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j3.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.e();
            int length = atomicLongArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                this.f10610a.d(cVar, Long.valueOf(atomicLongArray.get(i8)));
            }
            cVar.l();
        }
    }

    /* renamed from: com.google.gson.f$f, reason: collision with other inner class name */
    static class C0084f<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        private v<T> f10611a;

        C0084f() {
        }

        @Override // com.google.gson.v
        public T b(j3.a aVar) throws IOException {
            v<T> vVar = this.f10611a;
            if (vVar != null) {
                return vVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.v
        public void d(j3.c cVar, T t8) throws IOException {
            v<T> vVar = this.f10611a;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            vVar.d(cVar, t8);
        }

        public void e(v<T> vVar) {
            if (this.f10611a != null) {
                throw new AssertionError();
            }
            this.f10611a = vVar;
        }
    }

    public f() {
        this(Excluder.f10629m, com.google.gson.d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, u.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    f(Excluder excluder, com.google.gson.e eVar, Map<Type, h<?>> map, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, u uVar, String str, int i8, int i9, List<w> list, List<w> list2, List<w> list3) {
        this.f10586a = new ThreadLocal<>();
        this.f10587b = new ConcurrentHashMap();
        this.f10591f = excluder;
        this.f10592g = eVar;
        this.f10593h = map;
        f3.c cVar = new f3.c(map);
        this.f10588c = cVar;
        this.f10594i = z8;
        this.f10595j = z9;
        this.f10596k = z10;
        this.f10597l = z11;
        this.f10598m = z12;
        this.f10599n = z13;
        this.f10600o = z14;
        this.f10604s = uVar;
        this.f10601p = str;
        this.f10602q = i8;
        this.f10603r = i9;
        this.f10605t = list;
        this.f10606u = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.Y);
        arrayList.add(ObjectTypeAdapter.f10657b);
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.D);
        arrayList.add(TypeAdapters.f10706m);
        arrayList.add(TypeAdapters.f10700g);
        arrayList.add(TypeAdapters.f10702i);
        arrayList.add(TypeAdapters.f10704k);
        v<Number> vVarN = n(uVar);
        arrayList.add(TypeAdapters.b(Long.TYPE, Long.class, vVarN));
        arrayList.add(TypeAdapters.b(Double.TYPE, Double.class, e(z14)));
        arrayList.add(TypeAdapters.b(Float.TYPE, Float.class, f(z14)));
        arrayList.add(TypeAdapters.f10717x);
        arrayList.add(TypeAdapters.f10708o);
        arrayList.add(TypeAdapters.f10710q);
        arrayList.add(TypeAdapters.a(AtomicLong.class, b(vVarN)));
        arrayList.add(TypeAdapters.a(AtomicLongArray.class, c(vVarN)));
        arrayList.add(TypeAdapters.f10712s);
        arrayList.add(TypeAdapters.f10719z);
        arrayList.add(TypeAdapters.F);
        arrayList.add(TypeAdapters.H);
        arrayList.add(TypeAdapters.a(BigDecimal.class, TypeAdapters.B));
        arrayList.add(TypeAdapters.a(BigInteger.class, TypeAdapters.C));
        arrayList.add(TypeAdapters.J);
        arrayList.add(TypeAdapters.L);
        arrayList.add(TypeAdapters.P);
        arrayList.add(TypeAdapters.R);
        arrayList.add(TypeAdapters.W);
        arrayList.add(TypeAdapters.N);
        arrayList.add(TypeAdapters.f10697d);
        arrayList.add(DateTypeAdapter.f10648b);
        arrayList.add(TypeAdapters.U);
        arrayList.add(TimeTypeAdapter.f10679b);
        arrayList.add(SqlDateTypeAdapter.f10677b);
        arrayList.add(TypeAdapters.S);
        arrayList.add(ArrayTypeAdapter.f10642c);
        arrayList.add(TypeAdapters.f10695b);
        arrayList.add(new CollectionTypeAdapterFactory(cVar));
        arrayList.add(new MapTypeAdapterFactory(cVar, z9));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(cVar);
        this.f10589d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.Z);
        arrayList.add(new ReflectiveTypeAdapterFactory(cVar, eVar, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.f10590e = Collections.unmodifiableList(arrayList);
    }

    private static void a(Object obj, j3.a aVar) {
        if (obj != null) {
            try {
                if (aVar.a0() == j3.b.END_DOCUMENT) {
                } else {
                    throw new m("JSON document was not fully consumed.");
                }
            } catch (j3.d e8) {
                throw new t(e8);
            } catch (IOException e9) {
                throw new m(e9);
            }
        }
    }

    private static v<AtomicLong> b(v<Number> vVar) {
        return new d(vVar).a();
    }

    private static v<AtomicLongArray> c(v<Number> vVar) {
        return new e(vVar).a();
    }

    static void d(double d8) {
        if (Double.isNaN(d8) || Double.isInfinite(d8)) {
            throw new IllegalArgumentException(d8 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private v<Number> e(boolean z8) {
        return z8 ? TypeAdapters.f10715v : new a();
    }

    private v<Number> f(boolean z8) {
        return z8 ? TypeAdapters.f10714u : new b();
    }

    private static v<Number> n(u uVar) {
        return uVar == u.DEFAULT ? TypeAdapters.f10713t : new c();
    }

    public <T> T g(j3.a aVar, Type type) throws t, m {
        boolean zY = aVar.y();
        boolean z8 = true;
        aVar.f0(true);
        try {
            try {
                try {
                    aVar.a0();
                    z8 = false;
                    T tB = k(i3.a.b(type)).b(aVar);
                    aVar.f0(zY);
                    return tB;
                } catch (EOFException e8) {
                    if (!z8) {
                        throw new t(e8);
                    }
                    aVar.f0(zY);
                    return null;
                } catch (IOException e9) {
                    throw new t(e9);
                }
            } catch (AssertionError e10) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e10.getMessage());
                assertionError.initCause(e10);
                throw assertionError;
            } catch (IllegalStateException e11) {
                throw new t(e11);
            }
        } catch (Throwable th) {
            aVar.f0(zY);
            throw th;
        }
    }

    public <T> T h(Reader reader, Type type) throws t, m {
        j3.a aVarO = o(reader);
        T t8 = (T) g(aVarO, type);
        a(t8, aVarO);
        return t8;
    }

    public <T> T i(String str, Class<T> cls) throws t {
        return (T) f3.j.b(cls).cast(j(str, cls));
    }

    public <T> T j(String str, Type type) throws t {
        if (str == null) {
            return null;
        }
        return (T) h(new StringReader(str), type);
    }

    public <T> v<T> k(i3.a<T> aVar) {
        v<T> vVar = (v) this.f10587b.get(aVar == null ? f10585v : aVar);
        if (vVar != null) {
            return vVar;
        }
        Map<i3.a<?>, C0084f<?>> map = this.f10586a.get();
        boolean z8 = false;
        if (map == null) {
            map = new HashMap<>();
            this.f10586a.set(map);
            z8 = true;
        }
        C0084f<?> c0084f = map.get(aVar);
        if (c0084f != null) {
            return c0084f;
        }
        try {
            C0084f<?> c0084f2 = new C0084f<>();
            map.put(aVar, c0084f2);
            Iterator<w> it = this.f10590e.iterator();
            while (it.hasNext()) {
                v<T> vVarC = it.next().c(this, aVar);
                if (vVarC != null) {
                    c0084f2.e(vVarC);
                    this.f10587b.put(aVar, vVarC);
                    return vVarC;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z8) {
                this.f10586a.remove();
            }
        }
    }

    public <T> v<T> l(Class<T> cls) {
        return k(i3.a.a(cls));
    }

    public <T> v<T> m(w wVar, i3.a<T> aVar) {
        if (!this.f10590e.contains(wVar)) {
            wVar = this.f10589d;
        }
        boolean z8 = false;
        for (w wVar2 : this.f10590e) {
            if (z8) {
                v<T> vVarC = wVar2.c(this, aVar);
                if (vVarC != null) {
                    return vVarC;
                }
            } else if (wVar2 == wVar) {
                z8 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public j3.a o(Reader reader) {
        j3.a aVar = new j3.a(reader);
        aVar.f0(this.f10599n);
        return aVar;
    }

    public j3.c p(Writer writer) throws IOException {
        if (this.f10596k) {
            writer.write(")]}'\n");
        }
        j3.c cVar = new j3.c(writer);
        if (this.f10598m) {
            cVar.V("  ");
        }
        cVar.X(this.f10594i);
        return cVar;
    }

    public String q(l lVar) throws m {
        StringWriter stringWriter = new StringWriter();
        u(lVar, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        return obj == null ? q(n.f10751a) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) throws m {
        StringWriter stringWriter = new StringWriter();
        w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(l lVar, j3.c cVar) throws m {
        boolean zU = cVar.u();
        cVar.W(true);
        boolean zT = cVar.t();
        cVar.U(this.f10597l);
        boolean zR = cVar.r();
        cVar.X(this.f10594i);
        try {
            try {
                f3.k.b(lVar, cVar);
            } catch (IOException e8) {
                throw new m(e8);
            } catch (AssertionError e9) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e9.getMessage());
                assertionError.initCause(e9);
                throw assertionError;
            }
        } finally {
            cVar.W(zU);
            cVar.U(zT);
            cVar.X(zR);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f10594i + ",factories:" + this.f10590e + ",instanceCreators:" + this.f10588c + "}";
    }

    public void u(l lVar, Appendable appendable) throws m {
        try {
            t(lVar, p(f3.k.c(appendable)));
        } catch (IOException e8) {
            throw new m(e8);
        }
    }

    public void v(Object obj, Type type, j3.c cVar) throws m {
        v vVarK = k(i3.a.b(type));
        boolean zU = cVar.u();
        cVar.W(true);
        boolean zT = cVar.t();
        cVar.U(this.f10597l);
        boolean zR = cVar.r();
        cVar.X(this.f10594i);
        try {
            try {
                vVarK.d(cVar, obj);
            } catch (IOException e8) {
                throw new m(e8);
            } catch (AssertionError e9) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e9.getMessage());
                assertionError.initCause(e9);
                throw assertionError;
            }
        } finally {
            cVar.W(zU);
            cVar.U(zT);
            cVar.X(zR);
        }
    }

    public void w(Object obj, Type type, Appendable appendable) throws m {
        try {
            v(obj, type, p(f3.k.c(appendable)));
        } catch (IOException e8) {
            throw new m(e8);
        }
    }
}
