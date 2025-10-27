package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes.dex */
public final class zzdy extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private List<Long> f8943i;

    public zzdy(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 31);
        this.f8943i = null;
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        this.f8962e.A = -1L;
        this.f8962e.B = -1L;
        if (this.f8943i == null) {
            this.f8943i = (List) this.f8963f.invoke(null, this.f8959b.a());
        }
        List<Long> list = this.f8943i;
        if (list == null || list.size() != 2) {
            return;
        }
        synchronized (this.f8962e) {
            this.f8962e.A = Long.valueOf(this.f8943i.get(0).longValue());
            this.f8962e.B = Long.valueOf(this.f8943i.get(1).longValue());
        }
    }
}
