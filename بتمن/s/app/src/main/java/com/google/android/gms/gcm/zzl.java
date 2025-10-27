package com.google.android.gms.gcm;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class zzl {

    /* renamed from: d, reason: collision with root package name */
    public static final zzl f6388d = new zzl(0, 30, 3600);

    /* renamed from: e, reason: collision with root package name */
    private static final zzl f6389e = new zzl(1, 30, 3600);

    /* renamed from: a, reason: collision with root package name */
    private final int f6390a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6391b = 30;

    /* renamed from: c, reason: collision with root package name */
    private final int f6392c = 3600;

    private zzl(int i8, int i9, int i10) {
        this.f6390a = i8;
    }

    public final Bundle a(Bundle bundle) {
        bundle.putInt("retry_policy", this.f6390a);
        bundle.putInt("initial_backoff_seconds", this.f6391b);
        bundle.putInt("maximum_backoff_seconds", this.f6392c);
        return bundle;
    }

    public final int b() {
        return this.f6390a;
    }

    public final int c() {
        return this.f6391b;
    }

    public final int d() {
        return this.f6392c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzl)) {
            return false;
        }
        zzl zzlVar = (zzl) obj;
        return zzlVar.f6390a == this.f6390a && zzlVar.f6391b == this.f6391b && zzlVar.f6392c == this.f6392c;
    }

    public final int hashCode() {
        return (((((this.f6390a + 1) ^ 1000003) * 1000003) ^ this.f6391b) * 1000003) ^ this.f6392c;
    }

    public final String toString() {
        int i8 = this.f6390a;
        int i9 = this.f6391b;
        int i10 = this.f6392c;
        StringBuilder sb = new StringBuilder(74);
        sb.append("policy=");
        sb.append(i8);
        sb.append(" initial_backoff=");
        sb.append(i9);
        sb.append(" maximum_backoff=");
        sb.append(i10);
        return sb.toString();
    }
}
