package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdp extends zzei {
    public zzdp(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 5);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        this.f8962e.f8487g = -1L;
        this.f8962e.f8489h = -1L;
        int[] iArr = (int[]) this.f8963f.invoke(null, this.f8959b.a());
        synchronized (this.f8962e) {
            this.f8962e.f8487g = Long.valueOf(iArr[0]);
            this.f8962e.f8489h = Long.valueOf(iArr[1]);
            if (iArr[2] != Integer.MIN_VALUE) {
                this.f8962e.f8480c0 = Long.valueOf(iArr[2]);
            }
        }
    }
}
