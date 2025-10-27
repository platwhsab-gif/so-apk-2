package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdz extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private final boolean f8944i;

    public zzdz(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 61);
        this.f8944i = zzczVar.r();
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.f8963f.invoke(null, this.f8959b.a(), Boolean.valueOf(this.f8944i))).longValue();
        synchronized (this.f8962e) {
            this.f8962e.f8484e0 = Long.valueOf(jLongValue);
        }
    }
}
