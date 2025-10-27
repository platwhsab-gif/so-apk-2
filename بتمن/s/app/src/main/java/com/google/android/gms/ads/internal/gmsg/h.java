package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import java.util.Map;

/* loaded from: classes.dex */
final class h implements zzv<zzaqw> {
    h() {
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = zzaqwVar2.k1();
        if (zzdVarK1 != null) {
            zzdVarK1.n7();
            return;
        }
        com.google.android.gms.ads.internal.overlay.zzd zzdVarG6 = zzaqwVar2.G6();
        if (zzdVarG6 != null) {
            zzdVarG6.n7();
        } else {
            zzane.i("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
