package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzbbb {

    /* renamed from: b, reason: collision with root package name */
    private static final Class<?> f8558b = b();

    /* renamed from: c, reason: collision with root package name */
    static final zzbbb f8559c = new zzbbb(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map<ma, zzbbo.zzd<?, ?>> f8560a;

    zzbbb() {
        this.f8560a = new HashMap();
    }

    private zzbbb(boolean z8) {
        this.f8560a = Collections.emptyMap();
    }

    private static Class<?> b() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzbbb c() {
        return la.b();
    }

    public final <ContainingType extends zzbcu> zzbbo.zzd<ContainingType, ?> a(ContainingType containingtype, int i8) {
        return (zzbbo.zzd) this.f8560a.get(new ma(containingtype, i8));
    }
}
