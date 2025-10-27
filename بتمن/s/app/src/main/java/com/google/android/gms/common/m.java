package com.google.android.gms.common;

/* loaded from: classes.dex */
class m {

    /* renamed from: d, reason: collision with root package name */
    private static final m f6148d = new m(true, null, null);

    /* renamed from: a, reason: collision with root package name */
    final boolean f6149a;

    /* renamed from: b, reason: collision with root package name */
    final String f6150b;

    /* renamed from: c, reason: collision with root package name */
    final Throwable f6151c;

    m(boolean z8, String str, Throwable th) {
        this.f6149a = z8;
        this.f6150b = str;
        this.f6151c = th;
    }

    static m a() {
        return f6148d;
    }

    static m b(String str, Throwable th) {
        return new m(false, str, th);
    }
}
