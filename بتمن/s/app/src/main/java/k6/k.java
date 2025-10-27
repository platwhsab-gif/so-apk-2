package k6;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class k<A, B> implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    private final A f14026g;

    /* renamed from: h, reason: collision with root package name */
    private final B f14027h;

    public k(A a9, B b8) {
        this.f14026g = a9;
        this.f14027h = b8;
    }

    public final A a() {
        return this.f14026g;
    }

    public final B b() {
        return this.f14027h;
    }

    public final A c() {
        return this.f14026g;
    }

    public final B d() {
        return this.f14027h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.f14026g, kVar.f14026g) && kotlin.jvm.internal.i.a(this.f14027h, kVar.f14027h);
    }

    public int hashCode() {
        A a9 = this.f14026g;
        int iHashCode = (a9 == null ? 0 : a9.hashCode()) * 31;
        B b8 = this.f14027h;
        return iHashCode + (b8 != null ? b8.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f14026g + ", " + this.f14027h + ')';
    }
}
