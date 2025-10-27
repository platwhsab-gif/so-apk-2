package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzee extends zzei {
    public zzee(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 48);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        zzba zzbaVar;
        int i8;
        this.f8962e.Q = 2;
        boolean zBooleanValue = ((Boolean) this.f8963f.invoke(null, this.f8959b.a())).booleanValue();
        synchronized (this.f8962e) {
            if (zBooleanValue) {
                zzbaVar = this.f8962e;
                i8 = 1;
            } else {
                zzbaVar = this.f8962e;
                i8 = 0;
            }
            zzbaVar.Q = i8;
        }
    }
}
