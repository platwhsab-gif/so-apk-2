package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdw extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private static volatile String f8941i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f8942j = new Object();

    public zzdw(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        this.f8962e.f8479c = "E";
        if (f8941i == null) {
            synchronized (f8942j) {
                if (f8941i == null) {
                    f8941i = (String) this.f8963f.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.f8962e) {
            this.f8962e.f8479c = f8941i;
        }
    }
}
