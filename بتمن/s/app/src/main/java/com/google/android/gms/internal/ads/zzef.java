package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class zzef extends zzei {

    /* renamed from: i, reason: collision with root package name */
    private final View f8950i;

    public zzef(zzcz zzczVar, String str, String str2, zzba zzbaVar, int i8, int i9, View view) {
        super(zzczVar, str, str2, zzbaVar, i8, 57);
        this.f8950i = view;
    }

    @Override // com.google.android.gms.internal.ads.zzei
    protected final void a() throws IllegalAccessException, InvocationTargetException {
        if (this.f8950i != null) {
            zzdh zzdhVar = new zzdh((String) this.f8963f.invoke(null, this.f8950i, this.f8959b.a().getResources().getDisplayMetrics()));
            zzbc zzbcVar = new zzbc();
            zzbcVar.f8587e = zzdhVar.f8910b;
            zzbcVar.f8588f = zzdhVar.f8911c;
            zzbcVar.f8589g = zzdhVar.f8912d;
            this.f8962e.f8477a0 = zzbcVar;
        }
    }
}
