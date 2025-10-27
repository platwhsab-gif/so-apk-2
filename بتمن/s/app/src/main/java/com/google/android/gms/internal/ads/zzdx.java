package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdx extends zzei {
    public zzdx(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.f8962e) {
            zzcm zzcmVar = new zzcm((String) this.f8963f.invoke(null, this.f8959b.a()));
            synchronized (this.f8962e) {
                this.f8962e.f8483e = Long.valueOf(zzcmVar.f8864b);
                this.f8962e.f8482d0 = Long.valueOf(zzcmVar.f8865c);
            }
        }
    }
}
