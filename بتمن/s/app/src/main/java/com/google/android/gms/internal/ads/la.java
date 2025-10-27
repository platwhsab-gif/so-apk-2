package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class la {

    /* renamed from: a, reason: collision with root package name */
    private static final Class<?> f6864a = a();

    private static Class<?> a() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzbbb b() {
        Class<?> cls = f6864a;
        if (cls != null) {
            try {
                return (zzbbb) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
        }
        return zzbbb.f8559c;
    }
}
