package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class lb {

    /* renamed from: a, reason: collision with root package name */
    private static final jb f6865a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final jb f6866b = new kb();

    static jb a() {
        return f6865a;
    }

    static jb b() {
        return f6866b;
    }

    private static jb c() {
        try {
            return (jb) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
