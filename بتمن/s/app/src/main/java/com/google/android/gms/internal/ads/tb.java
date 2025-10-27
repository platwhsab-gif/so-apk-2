package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class tb {

    /* renamed from: a, reason: collision with root package name */
    private static final rb f7160a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final rb f7161b = new sb();

    static rb a() {
        return f7160a;
    }

    static rb b() {
        return f7161b;
    }

    private static rb c() {
        try {
            return (rb) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
