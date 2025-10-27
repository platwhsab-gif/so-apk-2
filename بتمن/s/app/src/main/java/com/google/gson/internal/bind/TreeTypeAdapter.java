package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.p;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends v<T> {

    /* renamed from: a, reason: collision with root package name */
    private final s<T> f10681a;

    /* renamed from: b, reason: collision with root package name */
    private final k<T> f10682b;

    /* renamed from: c, reason: collision with root package name */
    final f f10683c;

    /* renamed from: d, reason: collision with root package name */
    private final i3.a<T> f10684d;

    /* renamed from: e, reason: collision with root package name */
    private final w f10685e;

    /* renamed from: f, reason: collision with root package name */
    private final TreeTypeAdapter<T>.b f10686f = new b();

    /* renamed from: g, reason: collision with root package name */
    private v<T> f10687g;

    private static final class SingleTypeFactory implements w {

        /* renamed from: g, reason: collision with root package name */
        private final i3.a<?> f10688g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f10689h;

        /* renamed from: i, reason: collision with root package name */
        private final Class<?> f10690i;

        /* renamed from: j, reason: collision with root package name */
        private final s<?> f10691j;

        /* renamed from: k, reason: collision with root package name */
        private final k<?> f10692k;

        SingleTypeFactory(Object obj, i3.a<?> aVar, boolean z8, Class<?> cls) {
            s<?> sVar = obj instanceof s ? (s) obj : null;
            this.f10691j = sVar;
            k<?> kVar = obj instanceof k ? (k) obj : null;
            this.f10692k = kVar;
            f3.a.a((sVar == null && kVar == null) ? false : true);
            this.f10688g = aVar;
            this.f10689h = z8;
            this.f10690i = cls;
        }

        @Override // com.google.gson.w
        public <T> v<T> c(f fVar, i3.a<T> aVar) {
            i3.a<?> aVar2 = this.f10688g;
            if (aVar2 != null ? aVar2.equals(aVar) || (this.f10689h && this.f10688g.e() == aVar.c()) : this.f10690i.isAssignableFrom(aVar.c())) {
                return new TreeTypeAdapter(this.f10691j, this.f10692k, fVar, aVar, this);
            }
            return null;
        }
    }

    private final class b implements r, j {
        private b() {
        }
    }

    public TreeTypeAdapter(s<T> sVar, k<T> kVar, f fVar, i3.a<T> aVar, w wVar) {
        this.f10681a = sVar;
        this.f10682b = kVar;
        this.f10683c = fVar;
        this.f10684d = aVar;
        this.f10685e = wVar;
    }

    private v<T> e() {
        v<T> vVar = this.f10687g;
        if (vVar != null) {
            return vVar;
        }
        v<T> vVarM = this.f10683c.m(this.f10685e, this.f10684d);
        this.f10687g = vVarM;
        return vVarM;
    }

    public static w f(Class<?> cls, Object obj) {
        return new SingleTypeFactory(obj, null, false, cls);
    }

    @Override // com.google.gson.v
    public T b(j3.a aVar) throws IOException, p {
        if (this.f10682b == null) {
            return e().b(aVar);
        }
        l lVarA = f3.k.a(aVar);
        if (lVarA.g()) {
            return null;
        }
        return this.f10682b.deserialize(lVarA, this.f10684d.e(), this.f10686f);
    }

    @Override // com.google.gson.v
    public void d(j3.c cVar, T t8) throws IOException {
        s<T> sVar = this.f10681a;
        if (sVar == null) {
            e().d(cVar, t8);
        } else if (t8 == null) {
            cVar.F();
        } else {
            f3.k.b(sVar.serialize(t8, this.f10684d.e(), this.f10686f), cVar);
        }
    }
}
