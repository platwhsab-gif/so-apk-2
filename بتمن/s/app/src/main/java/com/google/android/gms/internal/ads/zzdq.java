package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdq extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private static volatile Long f8933i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f8934j = new Object();

    public zzdq(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 44);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (f8933i == null) {
            synchronized (f8934j) {
                if (f8933i == null) {
                    f8933i = (Long) this.f8963f.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.f8962e) {
            this.f8962e.M = f8933i;
        }
    }
}
