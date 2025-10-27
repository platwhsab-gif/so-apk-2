package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.v;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes.dex */
final class c<T> extends v<T> {

    /* renamed from: a, reason: collision with root package name */
    private final f f10748a;

    /* renamed from: b, reason: collision with root package name */
    private final v<T> f10749b;

    /* renamed from: c, reason: collision with root package name */
    private final Type f10750c;

    c(f fVar, v<T> vVar, Type type) {
        this.f10748a = fVar;
        this.f10749b = vVar;
        this.f10750c = type;
    }

    private Type e(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // com.google.gson.v
    public T b(j3.a aVar) throws IOException {
        return this.f10749b.b(aVar);
    }

    @Override // com.google.gson.v
    public void d(j3.c cVar, T t8) throws IOException {
        v<T> vVarK = this.f10749b;
        Type typeE = e(this.f10750c, t8);
        if (typeE != this.f10750c) {
            vVarK = this.f10748a.k(i3.a.b(typeE));
            if (vVarK instanceof ReflectiveTypeAdapterFactory.b) {
                v<T> vVar = this.f10749b;
                if (!(vVar instanceof ReflectiveTypeAdapterFactory.b)) {
                    vVarK = vVar;
                }
            }
        }
        vVarK.d(cVar, t8);
    }
}
