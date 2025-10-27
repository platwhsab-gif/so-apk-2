package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzaqw;
import java.util.Map;

/* loaded from: classes.dex */
final class n implements zzv<zzaqw> {
    n() {
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        if (map.keySet().contains("start")) {
            zzaqwVar2.y4().s();
        } else if (map.keySet().contains("stop")) {
            zzaqwVar2.y4().k();
        } else if (map.keySet().contains("cancel")) {
            zzaqwVar2.y4().f();
        }
    }
}
