package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.k;
import com.google.gson.s;
import com.google.gson.v;
import com.google.gson.w;

/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements w {

    /* renamed from: g, reason: collision with root package name */
    private final f3.c f10650g;

    public JsonAdapterAnnotationTypeAdapterFactory(f3.c cVar) {
        this.f10650g = cVar;
    }

    v<?> a(f3.c cVar, f fVar, i3.a<?> aVar, e3.b bVar) {
        v<?> treeTypeAdapter;
        Object objA = cVar.a(i3.a.a(bVar.value())).a();
        if (objA instanceof v) {
            treeTypeAdapter = (v) objA;
        } else if (objA instanceof w) {
            treeTypeAdapter = ((w) objA).c(fVar, aVar);
        } else {
            boolean z8 = objA instanceof s;
            if (!z8 && !(objA instanceof k)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter<>(z8 ? (s) objA : null, objA instanceof k ? (k) objA : null, fVar, aVar, null);
        }
        return (treeTypeAdapter == null || !bVar.nullSafe()) ? treeTypeAdapter : treeTypeAdapter.a();
    }

    @Override // com.google.gson.w
    public <T> v<T> c(f fVar, i3.a<T> aVar) {
        e3.b bVar = (e3.b) aVar.c().getAnnotation(e3.b.class);
        if (bVar == null) {
            return null;
        }
        return (v<T>) a(this.f10650g, fVar, aVar, bVar);
    }
}
