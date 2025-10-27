package com.google.gson.internal;

import com.google.gson.b;
import com.google.gson.f;
import com.google.gson.v;
import com.google.gson.w;
import e3.d;
import e3.e;
import j3.c;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Excluder implements w, Cloneable {

    /* renamed from: m, reason: collision with root package name */
    public static final Excluder f10629m = new Excluder();

    /* renamed from: j, reason: collision with root package name */
    private boolean f10633j;

    /* renamed from: g, reason: collision with root package name */
    private double f10630g = -1.0d;

    /* renamed from: h, reason: collision with root package name */
    private int f10631h = 136;

    /* renamed from: i, reason: collision with root package name */
    private boolean f10632i = true;

    /* renamed from: k, reason: collision with root package name */
    private List<b> f10634k = Collections.emptyList();

    /* renamed from: l, reason: collision with root package name */
    private List<b> f10635l = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        private v<T> f10636a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f10637b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f10638c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f10639d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ i3.a f10640e;

        a(boolean z8, boolean z9, f fVar, i3.a aVar) {
            this.f10637b = z8;
            this.f10638c = z9;
            this.f10639d = fVar;
            this.f10640e = aVar;
        }

        private v<T> e() {
            v<T> vVar = this.f10636a;
            if (vVar != null) {
                return vVar;
            }
            v<T> vVarM = this.f10639d.m(Excluder.this, this.f10640e);
            this.f10636a = vVarM;
            return vVarM;
        }

        @Override // com.google.gson.v
        public T b(j3.a aVar) throws IOException {
            if (!this.f10637b) {
                return e().b(aVar);
            }
            aVar.k0();
            return null;
        }

        @Override // com.google.gson.v
        public void d(c cVar, T t8) throws IOException {
            if (this.f10638c) {
                cVar.F();
            } else {
                e().d(cVar, t8);
            }
        }
    }

    private boolean g(Class<?> cls) {
        if (this.f10630g == -1.0d || q((d) cls.getAnnotation(d.class), (e) cls.getAnnotation(e.class))) {
            return (!this.f10632i && k(cls)) || j(cls);
        }
        return true;
    }

    private boolean h(Class<?> cls, boolean z8) {
        Iterator<b> it = (z8 ? this.f10634k : this.f10635l).iterator();
        while (it.hasNext()) {
            if (it.next().b(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean j(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean k(Class<?> cls) {
        return cls.isMemberClass() && !m(cls);
    }

    private boolean m(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean n(d dVar) {
        return dVar == null || dVar.value() <= this.f10630g;
    }

    private boolean p(e eVar) {
        return eVar == null || eVar.value() > this.f10630g;
    }

    private boolean q(d dVar, e eVar) {
        return n(dVar) && p(eVar);
    }

    @Override // com.google.gson.w
    public <T> v<T> c(f fVar, i3.a<T> aVar) {
        Class<? super T> clsC = aVar.c();
        boolean zG = g(clsC);
        boolean z8 = zG || h(clsC, true);
        boolean z9 = zG || h(clsC, false);
        if (z8 || z9) {
            return new a(z9, z8, fVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    public boolean f(Class<?> cls, boolean z8) {
        return g(cls) || h(cls, z8);
    }

    public boolean i(Field field, boolean z8) {
        e3.a aVar;
        if ((this.f10631h & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f10630g != -1.0d && !q((d) field.getAnnotation(d.class), (e) field.getAnnotation(e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f10633j && ((aVar = (e3.a) field.getAnnotation(e3.a.class)) == null || (!z8 ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.f10632i && k(field.getType())) || j(field.getType())) {
            return true;
        }
        List<b> list = z8 ? this.f10634k : this.f10635l;
        if (list.isEmpty()) {
            return false;
        }
        com.google.gson.c cVar = new com.google.gson.c(field);
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a(cVar)) {
                return true;
            }
        }
        return false;
    }
}
