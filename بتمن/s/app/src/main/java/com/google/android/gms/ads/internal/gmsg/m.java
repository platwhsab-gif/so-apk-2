package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzaqw;
import java.util.Map;

/* loaded from: classes.dex */
final class m implements zzv<zzaqw> {
    m() {
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        String str = (String) map.get("action");
        if ("pause".equals(str)) {
            zzaqwVar2.s4();
        } else if ("resume".equals(str)) {
            zzaqwVar2.I3();
        }
    }
}
