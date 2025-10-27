package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class pa {

    /* renamed from: a, reason: collision with root package name */
    private static final na<?> f6995a = new oa();

    /* renamed from: b, reason: collision with root package name */
    private static final na<?> f6996b = a();

    private static na<?> a() {
        try {
            return (na) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static na<?> b() {
        return f6995a;
    }

    static na<?> c() {
        na<?> naVar = f6996b;
        if (naVar != null) {
            return naVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
