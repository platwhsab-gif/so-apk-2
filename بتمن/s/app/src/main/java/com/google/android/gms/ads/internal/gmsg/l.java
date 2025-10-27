package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.Map;

/* loaded from: classes.dex */
final class l implements zzv<zzaqw> {
    l() {
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        if (((Boolean) zzkb.g().c(zznk.f9463d2)).booleanValue()) {
            zzaqwVar2.Z2(!Boolean.parseBoolean((String) map.get("disabled")));
        }
    }
}
