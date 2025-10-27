package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzea extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private final StackTraceElement[] f8945i;

    public zzea(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9, StackTraceElement[] stackTraceElementArr) {
        super(zzczVar, str, str2, zzbaVar, i8, 45);
        this.f8945i = stackTraceElementArr;
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        StackTraceElement[] stackTraceElementArr = this.f8945i;
        if (stackTraceElementArr != null) {
            zzcx zzcxVar = new zzcx((String) this.f8963f.invoke(null, stackTraceElementArr));
            synchronized (this.f8962e) {
                this.f8962e.N = zzcxVar.f8866b;
                if (zzcxVar.f8867c.booleanValue()) {
                    this.f8962e.X = Integer.valueOf(zzcxVar.f8868d.booleanValue() ? 0 : 1);
                }
            }
        }
    }
}
