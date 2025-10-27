package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdn extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private static volatile String f8928i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f8929j = new Object();

    public zzdn(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 29);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        this.f8962e.f8519z = "E";
        if (f8928i == null) {
            synchronized (f8929j) {
                if (f8928i == null) {
                    f8928i = (String) this.f8963f.invoke(null, this.f8959b.a());
                }
            }
        }
        synchronized (this.f8962e) {
            this.f8962e.f8519z = zzbi.a(f8928i.getBytes(), true);
        }
    }
}
