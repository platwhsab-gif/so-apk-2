package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzed extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private static volatile Long f8948i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f8949j = new Object();

    public zzed(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 33);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (f8948i == null) {
            synchronized (f8949j) {
                if (f8948i == null) {
                    f8948i = (Long) this.f8963f.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.f8962e) {
            this.f8962e.C = f8948i;
        }
    }
}
