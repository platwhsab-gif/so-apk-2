package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class zzdo extends zzei {

    /* renamed from: j, reason: collision with root package name */
    private static volatile zzbj f8930j;

    /* renamed from: k, reason: collision with root package name */
    private static final Object f8931k = new Object();

    /* renamed from: i, reason: collision with root package name */
    private zzax f8932i;

    public zzdo(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9, zzax zzaxVar) {
        super(zzczVar, str, str2, zzbaVar, i8, 27);
        this.f8932i = null;
        this.f8932i = zzaxVar;
    }

    private final String c() {
        try {
            if (this.f8959b.t() != null) {
                this.f8959b.t().get();
            }
            zzba zzbaVarS = this.f8959b.s();
            if (zzbaVarS == null) {
                return null;
            }
            String str = zzbaVarS.f8518y;
            if (str != null) {
                return str;
            }
            return null;
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        char c8;
        if (f8930j == null || zzdg.g(f8930j.f8712b) || f8930j.f8712b.equals("E") || f8930j.f8712b.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
            synchronized (f8931k) {
                if (zzdg.g(null)) {
                    zzdg.g(null);
                    c8 = 2;
                } else {
                    c8 = 4;
                }
                Method method = this.f8963f;
                Object[] objArr = new Object[3];
                objArr[0] = this.f8959b.a();
                objArr[1] = Boolean.valueOf(c8 == 2);
                objArr[2] = zzkb.g().c(zznk.f9571v2);
                zzbj zzbjVar = new zzbj((String) method.invoke(null, objArr));
                f8930j = zzbjVar;
                if (zzdg.g(zzbjVar.f8712b) || f8930j.f8712b.equals("E")) {
                    if (c8 == 3) {
                        String strC = c();
                        if (!zzdg.g(strC)) {
                            f8930j.f8712b = strC;
                        }
                    } else if (c8 == 4) {
                        throw null;
                    }
                }
            }
        }
        synchronized (this.f8962e) {
            if (f8930j != null) {
                this.f8962e.f8518y = f8930j.f8712b;
                this.f8962e.E = Long.valueOf(f8930j.f8713c);
                this.f8962e.D = f8930j.f8714d;
                this.f8962e.O = f8930j.f8715e;
                this.f8962e.P = f8930j.f8716f;
            }
        }
    }
}
