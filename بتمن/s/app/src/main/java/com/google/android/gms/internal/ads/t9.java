package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class t9 {

    /* renamed from: a, reason: collision with root package name */
    private static final Class<?> f7158a = c("libcore.io.Memory");

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f7159b;

    static {
        f7159b = c("org.robolectric.Robolectric") != null;
    }

    static boolean a() {
        return (f7158a == null || f7159b) ? false : true;
    }

    static Class<?> b() {
        return f7158a;
    }

    private static <T> Class<T> c(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
