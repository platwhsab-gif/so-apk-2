package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzec extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private final zzdi f8946i;

    /* renamed from: j, reason: collision with root package name */
    private long f8947j;

    public zzec(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9, zzdi zzdiVar) {
        super(zzczVar, str, str2, zzbaVar, i8, 53);
        this.f8946i = zzdiVar;
        if (zzdiVar != null) {
            this.f8947j = zzdiVar.d();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (this.f8946i != null) {
            this.f8962e.U = (Long) this.f8963f.invoke(null, Long.valueOf(this.f8947j));
        }
    }
}
