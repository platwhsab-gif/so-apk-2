package com.google.gson;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class v<T> {

    class a extends v<T> {
        a() {
        }

        @Override // com.google.gson.v
        public T b(j3.a aVar) throws IOException {
            if (aVar.a0() != j3.b.NULL) {
                return (T) v.this.b(aVar);
            }
            aVar.W();
            return null;
        }

        @Override // com.google.gson.v
        public void d(j3.c cVar, T t8) throws IOException {
            if (t8 == null) {
                cVar.F();
            } else {
                v.this.d(cVar, t8);
            }
        }
    }

    public final v<T> a() {
        return new a();
    }

    public abstract T b(j3.a aVar) throws IOException;

    public final l c(T t8) {
        try {
            com.google.gson.internal.bind.b bVar = new com.google.gson.internal.bind.b();
            d(bVar, t8);
            return bVar.f0();
        } catch (IOException e8) {
            throw new m(e8);
        }
    }

    public abstract void d(j3.c cVar, T t8) throws IOException;
}
