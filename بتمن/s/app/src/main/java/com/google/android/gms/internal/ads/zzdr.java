package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdr extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private long f8935i;

    public zzdr(zzcz zzczVar, String str, String str2, zzba zzbaVar, long j8, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 25);
        this.f8935i = j8;
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.f8963f.invoke(null, new Object[0])).longValue();
        synchronized (this.f8962e) {
            this.f8962e.f8510r0 = Long.valueOf(jLongValue);
            long j8 = this.f8935i;
            if (j8 != 0) {
                this.f8962e.f8511s = Long.valueOf(jLongValue - j8);
                this.f8962e.f8517x = Long.valueOf(this.f8935i);
            }
        }
    }
}
