package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzds extends zzei {
    public zzds(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9) {
        super(zzczVar, str, str2, zzbaVar, i8, 24);
    }

    private final void c() {
        AdvertisingIdClient advertisingIdClientW = this.f8959b.w();
        if (advertisingIdClientW == null) {
            return;
        }
        try {
            AdvertisingIdClient.Info infoC = advertisingIdClientW.c();
            String strF = zzdg.f(infoC.a());
            if (strF != null) {
                synchronized (this.f8962e) {
                    zzba zzbaVar = this.f8962e;
                    zzbaVar.f8502n0 = strF;
                    zzbaVar.f8506p0 = Boolean.valueOf(infoC.b());
                    this.f8962e.f8504o0 = 5;
                }
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (this.f8959b.p()) {
            c();
            return;
        }
        synchronized (this.f8962e) {
            this.f8962e.f8502n0 = (String) this.f8963f.invoke(null, this.f8959b.a());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzei
    /* renamed from: b */
    public final Void call() throws Exception {
        if (this.f8959b.b()) {
            return super.call();
        }
        if (!this.f8959b.p()) {
            return null;
        }
        c();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzei, java.util.concurrent.Callable
    public final /* synthetic */ Object call() throws Exception {
        return call();
    }
}
