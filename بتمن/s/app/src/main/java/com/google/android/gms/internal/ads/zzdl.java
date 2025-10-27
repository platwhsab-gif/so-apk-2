package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdl extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private final Activity f8926i;

    /* renamed from: j, reason: collision with root package name */
    private final View f8927j;

    public zzdl(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9, View view, Activity activity) {
        super(zzczVar, str, str2, zzbaVar, i8, 62);
        this.f8927j = view;
        this.f8926i = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (this.f8927j == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) zzkb.g().c(zznk.f9553s2)).booleanValue();
        Object[] objArr = (Object[]) this.f8963f.invoke(null, this.f8927j, this.f8926i, Boolean.valueOf(zBooleanValue));
        synchronized (this.f8962e) {
            this.f8962e.f8486f0 = Long.valueOf(((Long) objArr[0]).longValue());
            this.f8962e.f8488g0 = Long.valueOf(((Long) objArr[1]).longValue());
            if (zBooleanValue) {
                this.f8962e.f8490h0 = (String) objArr[2];
            }
        }
    }
}
