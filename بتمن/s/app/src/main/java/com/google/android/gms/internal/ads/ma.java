package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class ma {

    /* renamed from: a, reason: collision with root package name */
    private final Object f6905a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6906b;

    ma(Object obj, int i8) {
        this.f6905a = obj;
        this.f6906b = i8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ma)) {
            return false;
        }
        ma maVar = (ma) obj;
        return this.f6905a == maVar.f6905a && this.f6906b == maVar.f6906b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6905a) * 65535) + this.f6906b;
    }
}
