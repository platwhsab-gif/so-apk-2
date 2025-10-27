package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzdm extends zzei {
    public zzdm(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 49);
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        this.f8962e.R = 2;
        try {
            int i8 = 1;
            boolean zBooleanValue = ((Boolean) this.f8963f.invoke(null, this.f8959b.a())).booleanValue();
            zzba zzbaVar = this.f8962e;
            if (!zBooleanValue) {
                i8 = 0;
            }
            zzbaVar.R = Integer.valueOf(i8);
        } catch (InvocationTargetException e8) {
            if (!(e8.getTargetException() instanceof Settings.SettingNotFoundException)) {
                throw e8;
            }
        }
    }
}
