package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzgy {

    /* renamed from: a, reason: collision with root package name */
    final long f9100a;

    /* renamed from: b, reason: collision with root package name */
    final String f9101b;

    /* renamed from: c, reason: collision with root package name */
    final int f9102c;

    zzgy(long j8, String str, int i8) {
        this.f9100a = j8;
        this.f9101b = str;
        this.f9102c = i8;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzgy)) {
            zzgy zzgyVar = (zzgy) obj;
            if (zzgyVar.f9100a == this.f9100a && zzgyVar.f9102c == this.f9102c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.f9100a;
    }
}
