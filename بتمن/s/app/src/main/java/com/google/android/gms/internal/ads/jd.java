package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
final class jd {

    /* renamed from: a, reason: collision with root package name */
    final int f6781a;

    /* renamed from: b, reason: collision with root package name */
    final byte[] f6782b;

    jd(int i8, byte[] bArr) {
        this.f6781a = i8;
        this.f6782b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jd)) {
            return false;
        }
        jd jdVar = (jd) obj;
        return this.f6781a == jdVar.f6781a && Arrays.equals(this.f6782b, jdVar.f6782b);
    }

    public final int hashCode() {
        return ((this.f6781a + 527) * 31) + Arrays.hashCode(this.f6782b);
    }
}
