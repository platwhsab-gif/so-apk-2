package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class zzalr {

    /* renamed from: a, reason: collision with root package name */
    public final String f8090a;

    /* renamed from: b, reason: collision with root package name */
    private final double f8091b;

    /* renamed from: c, reason: collision with root package name */
    private final double f8092c;

    /* renamed from: d, reason: collision with root package name */
    public final double f8093d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8094e;

    public zzalr(String str, double d8, double d9, double d10, int i8) {
        this.f8090a = str;
        this.f8092c = d8;
        this.f8091b = d9;
        this.f8093d = d10;
        this.f8094e = i8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzalr)) {
            return false;
        }
        zzalr zzalrVar = (zzalr) obj;
        return Objects.a(this.f8090a, zzalrVar.f8090a) && this.f8091b == zzalrVar.f8091b && this.f8092c == zzalrVar.f8092c && this.f8094e == zzalrVar.f8094e && Double.compare(this.f8093d, zzalrVar.f8093d) == 0;
    }

    public final int hashCode() {
        return Objects.b(this.f8090a, Double.valueOf(this.f8091b), Double.valueOf(this.f8092c), Double.valueOf(this.f8093d), Integer.valueOf(this.f8094e));
    }

    public final String toString() {
        return Objects.c(this).a("name", this.f8090a).a("minBound", Double.valueOf(this.f8092c)).a("maxBound", Double.valueOf(this.f8091b)).a("percent", Double.valueOf(this.f8093d)).a("count", Integer.valueOf(this.f8094e)).toString();
    }
}
