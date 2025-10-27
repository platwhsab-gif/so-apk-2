package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.PlatformVersion;

@zzadh
/* loaded from: classes.dex */
public final class zzabl {
    public static zzalc a(Context context, com.google.android.gms.ads.internal.zza zzaVar, zzaji zzajiVar, zzci zzciVar, zzaqw zzaqwVar, zzxn zzxnVar, zzabm zzabmVar, zznx zznxVar) {
        zzalc zzabtVar;
        zzaej zzaejVar = zzajiVar.f7957b;
        if (zzaejVar.f7645o) {
            zzabtVar = new zzabr(context, zzajiVar, zzxnVar, zzabmVar, zznxVar, zzaqwVar);
        } else {
            boolean z8 = zzaejVar.A;
            if (z8 || (zzaVar instanceof com.google.android.gms.ads.internal.zzbc)) {
                zzabtVar = (z8 && (zzaVar instanceof com.google.android.gms.ads.internal.zzbc)) ? new zzabt(context, (com.google.android.gms.ads.internal.zzbc) zzaVar, zzajiVar, zzciVar, zzabmVar, zznxVar) : new zzabo(zzajiVar, zzabmVar);
            } else {
                zzabtVar = (((Boolean) zzkb.g().c(zznk.D0)).booleanValue() && PlatformVersion.g() && !PlatformVersion.i() && zzaqwVar != null && zzaqwVar.I0().f()) ? new zzabq(context, zzajiVar, zzaqwVar, zzabmVar) : new zzabn(context, zzajiVar, zzaqwVar, zzabmVar);
            }
        }
        String name = zzabtVar.getClass().getName();
        zzane.f(name.length() != 0 ? "AdRenderer: ".concat(name) : new String("AdRenderer: "));
        zzabtVar.d();
        return zzabtVar;
    }
}
