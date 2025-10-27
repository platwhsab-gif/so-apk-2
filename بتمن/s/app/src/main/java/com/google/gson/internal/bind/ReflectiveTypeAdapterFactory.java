package com.google.gson.internal.bind;

import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.internal.Excluder;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import f3.h;
import f3.j;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements w {

    /* renamed from: g, reason: collision with root package name */
    private final f3.c f10660g;

    /* renamed from: h, reason: collision with root package name */
    private final e f10661h;

    /* renamed from: i, reason: collision with root package name */
    private final Excluder f10662i;

    /* renamed from: j, reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f10663j;

    /* renamed from: k, reason: collision with root package name */
    private final h3.b f10664k = h3.b.a();

    class a extends c {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Field f10665d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f10666e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ v f10667f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f10668g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ i3.a f10669h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f10670i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z8, boolean z9, Field field, boolean z10, v vVar, f fVar, i3.a aVar, boolean z11) {
            super(str, z8, z9);
            this.f10665d = field;
            this.f10666e = z10;
            this.f10667f = vVar;
            this.f10668g = fVar;
            this.f10669h = aVar;
            this.f10670i = z11;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        void a(j3.a aVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            Object objB = this.f10667f.b(aVar);
            if (objB == null && this.f10670i) {
                return;
            }
            this.f10665d.set(obj, objB);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        void b(j3.c cVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            (this.f10666e ? this.f10667f : new com.google.gson.internal.bind.c(this.f10668g, this.f10667f, this.f10669h.e())).d(cVar, this.f10665d.get(obj));
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        public boolean c(Object obj) throws IllegalAccessException, IOException {
            return this.f10675b && this.f10665d.get(obj) != obj;
        }
    }

    public static final class b<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        private final h<T> f10672a;

        /* renamed from: b, reason: collision with root package name */
        private final Map<String, c> f10673b;

        b(h<T> hVar, Map<String, c> map) {
            this.f10672a = hVar;
            this.f10673b = map;
        }

        @Override // com.google.gson.v
        public T b(j3.a aVar) throws IOException {
            if (aVar.a0() == j3.b.NULL) {
                aVar.W();
                return null;
            }
            T tA = this.f10672a.a();
            try {
                aVar.b();
                while (aVar.u()) {
                    c cVar = this.f10673b.get(aVar.U());
                    if (cVar == null || !cVar.f10676c) {
                        aVar.k0();
                    } else {
                        cVar.a(aVar, tA);
                    }
                }
                aVar.o();
                return tA;
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            } catch (IllegalStateException e9) {
                throw new t(e9);
            }
        }

        @Override // com.google.gson.v
        public void d(j3.c cVar, T t8) throws IOException {
            if (t8 == null) {
                cVar.F();
                return;
            }
            cVar.f();
            try {
                for (c cVar2 : this.f10673b.values()) {
                    if (cVar2.c(t8)) {
                        cVar.y(cVar2.f10674a);
                        cVar2.b(cVar, t8);
                    }
                }
                cVar.o();
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            }
        }
    }

    static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final String f10674a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f10675b;

        /* renamed from: c, reason: collision with root package name */
        final boolean f10676c;

        protected c(String str, boolean z8, boolean z9) {
            this.f10674a = str;
            this.f10675b = z8;
            this.f10676c = z9;
        }

        abstract void a(j3.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void b(j3.c cVar, Object obj) throws IllegalAccessException, IOException;

        abstract boolean c(Object obj) throws IllegalAccessException, IOException;
    }

    public ReflectiveTypeAdapterFactory(f3.c cVar, e eVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.f10660g = cVar;
        this.f10661h = eVar;
        this.f10662i = excluder;
        this.f10663j = jsonAdapterAnnotationTypeAdapterFactory;
    }

    private c a(f fVar, Field field, String str, i3.a<?> aVar, boolean z8, boolean z9) {
        boolean zA = j.a(aVar.c());
        e3.b bVar = (e3.b) field.getAnnotation(e3.b.class);
        v<?> vVarA = bVar != null ? this.f10663j.a(this.f10660g, fVar, aVar, bVar) : null;
        boolean z10 = vVarA != null;
        if (vVarA == null) {
            vVarA = fVar.k(aVar);
        }
        return new a(str, z8, z9, field, z10, vVarA, fVar, aVar, zA);
    }

    static boolean d(Field field, boolean z8, Excluder excluder) {
        return (excluder.f(field.getType(), z8) || excluder.i(field, z8)) ? false : true;
    }

    private Map<String, c> e(f fVar, i3.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeE = aVar.e();
        i3.a<?> aVarB = aVar;
        Class<?> clsC = cls;
        while (clsC != Object.class) {
            Field[] declaredFields = clsC.getDeclaredFields();
            int length = declaredFields.length;
            boolean z8 = false;
            int i8 = 0;
            while (i8 < length) {
                Field field = declaredFields[i8];
                boolean zB = b(field, true);
                boolean zB2 = b(field, z8);
                if (zB || zB2) {
                    this.f10664k.b(field);
                    Type typeP = f3.b.p(aVarB.e(), clsC, field.getGenericType());
                    List<String> listF = f(field);
                    int size = listF.size();
                    c cVar = null;
                    int i9 = 0;
                    while (i9 < size) {
                        String str = listF.get(i9);
                        boolean z9 = i9 != 0 ? false : zB;
                        int i10 = i9;
                        c cVar2 = cVar;
                        int i11 = size;
                        List<String> list = listF;
                        Field field2 = field;
                        cVar = cVar2 == null ? (c) linkedHashMap.put(str, a(fVar, field, str, i3.a.b(typeP), z9, zB2)) : cVar2;
                        i9 = i10 + 1;
                        zB = z9;
                        listF = list;
                        size = i11;
                        field = field2;
                    }
                    c cVar3 = cVar;
                    if (cVar3 != null) {
                        throw new IllegalArgumentException(typeE + " declares multiple JSON fields named " + cVar3.f10674a);
                    }
                }
                i8++;
                z8 = false;
            }
            aVarB = i3.a.b(f3.b.p(aVarB.e(), clsC, clsC.getGenericSuperclass()));
            clsC = aVarB.c();
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        e3.c cVar = (e3.c) field.getAnnotation(e3.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f10661h.translateName(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public boolean b(Field field, boolean z8) {
        return d(field, z8, this.f10662i);
    }

    @Override // com.google.gson.w
    public <T> v<T> c(f fVar, i3.a<T> aVar) {
        Class<? super T> clsC = aVar.c();
        if (Object.class.isAssignableFrom(clsC)) {
            return new b(this.f10660g.a(aVar), e(fVar, aVar, clsC));
        }
        return null;
    }
}
