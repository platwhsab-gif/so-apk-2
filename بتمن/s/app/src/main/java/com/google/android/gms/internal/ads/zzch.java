package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzch extends zzcg {
    private zzch(Context context, String str, boolean z8) {
        super(context, str, z8);
    }

    public static zzch q(String str, Context context, boolean z8) {
        zzcg.n(context, z8);
        return new zzch(context, str, z8);
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    protected final List<Callable<Void>> m(zzcz zzczVar, zzba zzbaVar, zzax zzaxVar) {
        if (zzczVar.l() == null || !this.A) {
            return super.m(zzczVar, zzbaVar, zzaxVar);
        }
        int iC = zzczVar.C();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.m(zzczVar, zzbaVar, zzaxVar));
        arrayList.add(new zzds(zzczVar, "1QeH3Cf7T53ayw17Ebbo9YTdhU+IFx0X5nCtC5gZQym4uicOVPXxYWmMK9k58i8n", "bHJRpFJ+2R5LAbYQUBDMyfYpLd1oiGixlpIqMJOBQPY=", zzbaVar, iC, 24));
        return arrayList;
    }
}
