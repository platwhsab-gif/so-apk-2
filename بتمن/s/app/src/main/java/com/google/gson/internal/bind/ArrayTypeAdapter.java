package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends v<Object> {

    /* renamed from: c, reason: collision with root package name */
    public static final w f10642c = new w() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.w
        public <T> v<T> c(f fVar, i3.a<T> aVar) {
            Type typeE = aVar.e();
            if (!(typeE instanceof GenericArrayType) && (!(typeE instanceof Class) || !((Class) typeE).isArray())) {
                return null;
            }
            Type typeG = f3.b.g(typeE);
            return new ArrayTypeAdapter(fVar, fVar.k(i3.a.b(typeG)), f3.b.k(typeG));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final Class<E> f10643a;

    /* renamed from: b, reason: collision with root package name */
    private final v<E> f10644b;

    public ArrayTypeAdapter(f fVar, v<E> vVar, Class<E> cls) {
        this.f10644b = new c(fVar, vVar, cls);
        this.f10643a = cls;
    }

    @Override // com.google.gson.v
    public Object b(j3.a aVar) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (aVar.a0() == j3.b.NULL) {
            aVar.W();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.u()) {
            arrayList.add(this.f10644b.b(aVar));
        }
        aVar.l();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f10643a, size);
        for (int i8 = 0; i8 < size; i8++) {
            Array.set(objNewInstance, i8, arrayList.get(i8));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.v
    public void d(j3.c cVar, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            cVar.F();
            return;
        }
        cVar.e();
        int length = Array.getLength(obj);
        for (int i8 = 0; i8 < length; i8++) {
            this.f10644b.d(cVar, Array.get(obj, i8));
        }
        cVar.l();
    }
}
