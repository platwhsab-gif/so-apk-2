package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes.dex */
final class g<F, T> extends h0<F> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    final s2.f<F, ? extends T> f10413g;

    /* renamed from: h, reason: collision with root package name */
    final h0<T> f10414h;

    g(s2.f<F, ? extends T> fVar, h0<T> h0Var) {
        this.f10413g = (s2.f) s2.j.i(fVar);
        this.f10414h = (h0) s2.j.i(h0Var);
    }

    @Override // com.google.common.collect.h0, java.util.Comparator
    public int compare(F f8, F f9) {
        return this.f10414h.compare(this.f10413g.apply(f8), this.f10413g.apply(f9));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f10413g.equals(gVar.f10413g) && this.f10414h.equals(gVar.f10414h);
    }

    public int hashCode() {
        return s2.i.b(this.f10413g, this.f10414h);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f10414h);
        String strValueOf2 = String.valueOf(this.f10413g);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append(".onResultOf(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
