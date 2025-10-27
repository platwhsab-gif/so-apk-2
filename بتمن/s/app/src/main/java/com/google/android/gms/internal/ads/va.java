package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
final class va implements nb {

    /* renamed from: a, reason: collision with root package name */
    private static final va f7230a = new va();

    private va() {
    }

    public static va c() {
        return f7230a;
    }

    @Override // com.google.android.gms.internal.ads.nb
    public final boolean a(Class<?> cls) {
        return zzbbo.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.ads.nb
    public final mb b(Class<?> cls) {
        if (!zzbbo.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (mb) zzbbo.v(cls.asSubclass(zzbbo.class)).n(zzbbo.zze.f8567c, null, null);
        } catch (Exception e8) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e8);
        }
    }
}
