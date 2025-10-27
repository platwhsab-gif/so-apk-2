package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzeb extends zzei {
    public zzeb(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 51);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.f8962e) {
            zzcy zzcyVar = new zzcy((String) this.f8963f.invoke(null, new Object[0]));
            zzba zzbaVar = this.f8962e;
            zzbaVar.S = zzcyVar.f8869b;
            zzbaVar.T = zzcyVar.f8870c;
        }
    }
}
