package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class oe {

    /* renamed from: a, reason: collision with root package name */
    static zzauf f6965a;

    static boolean a(zzcz zzczVar) throws IllegalAccessException, GeneralSecurityException, InvocationTargetException {
        Method methodE;
        zzauf zzaufVarA;
        if (f6965a != null) {
            return true;
        }
        String str = (String) zzkb.g().c(zznk.f9583x2);
        if (str == null || str.length() == 0) {
            str = null;
            if (zzczVar != null && (methodE = zzczVar.e("4o7tecxtkw7XaNt5hPj+0H1LvOi0SgxCIJTY9VcbazM/HSl/sFlxBFwnc8glnvoB", "RgSY6YxU2k1vLXOV3vapBnQwJDzYDlmX50wbm2tDcnw=")) != null) {
                str = (String) methodE.invoke(null, new Object[0]);
            }
            if (str == null) {
                return false;
            }
        }
        try {
            zzauh zzauhVarA = zzaul.a(zzbi.b(str, true));
            for (zzaxp zzaxpVar : zzavc.f8404a.z()) {
                if (zzaxpVar.G().isEmpty()) {
                    throw new GeneralSecurityException("Missing type_url.");
                }
                if (zzaxpVar.H().isEmpty()) {
                    throw new GeneralSecurityException("Missing primitive_name.");
                }
                if (zzaxpVar.K().isEmpty()) {
                    throw new GeneralSecurityException("Missing catalogue_name.");
                }
                zzauo.h(zzaxpVar.G(), zzauo.k(zzaxpVar.K()).a(zzaxpVar.G(), zzaxpVar.H(), zzaxpVar.I()), zzaxpVar.J());
            }
            zzaufVarA = zzavf.a(zzauhVarA);
            f6965a = zzaufVarA;
        } catch (IllegalArgumentException | GeneralSecurityException unused) {
        }
        return zzaufVarA != null;
    }
}
