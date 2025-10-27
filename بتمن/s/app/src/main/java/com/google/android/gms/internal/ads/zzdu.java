package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdu extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private static volatile Long f8938i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f8939j = new Object();

    public zzdu(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 22);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (f8938i == null) {
            synchronized (f8939j) {
                if (f8938i == null) {
                    f8938i = (Long) this.f8963f.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.f8962e) {
            this.f8962e.f8516w = f8938i;
        }
    }
}
