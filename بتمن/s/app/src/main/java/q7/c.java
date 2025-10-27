package q7;

import okhttp3.r;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final v7.f f16163d = v7.f.m(":");

    /* renamed from: e, reason: collision with root package name */
    public static final v7.f f16164e = v7.f.m(":status");

    /* renamed from: f, reason: collision with root package name */
    public static final v7.f f16165f = v7.f.m(":method");

    /* renamed from: g, reason: collision with root package name */
    public static final v7.f f16166g = v7.f.m(":path");

    /* renamed from: h, reason: collision with root package name */
    public static final v7.f f16167h = v7.f.m(":scheme");

    /* renamed from: i, reason: collision with root package name */
    public static final v7.f f16168i = v7.f.m(":authority");

    /* renamed from: a, reason: collision with root package name */
    public final v7.f f16169a;

    /* renamed from: b, reason: collision with root package name */
    public final v7.f f16170b;

    /* renamed from: c, reason: collision with root package name */
    final int f16171c;

    interface a {
        void a(r rVar);
    }

    public c(String str, String str2) {
        this(v7.f.m(str), v7.f.m(str2));
    }

    public c(v7.f fVar, String str) {
        this(fVar, v7.f.m(str));
    }

    public c(v7.f fVar, v7.f fVar2) {
        this.f16169a = fVar;
        this.f16170b = fVar2;
        this.f16171c = fVar.u() + 32 + fVar2.u();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f16169a.equals(cVar.f16169a) && this.f16170b.equals(cVar.f16170b);
    }

    public int hashCode() {
        return ((527 + this.f16169a.hashCode()) * 31) + this.f16170b.hashCode();
    }

    public String toString() {
        return l7.c.q("%s: %s", this.f16169a.z(), this.f16170b.z());
    }
}
