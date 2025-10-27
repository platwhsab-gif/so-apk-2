package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.ads.internal.zzx;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.internal.ads.zzaab;
import com.google.android.gms.internal.ads.zzaad;
import com.google.android.gms.internal.ads.zzaae;
import com.google.android.gms.internal.ads.zzaam;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zzzy;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzac implements zzv<zzaqw> {

    /* renamed from: d, reason: collision with root package name */
    private static final Map<String, Integer> f5007d = CollectionUtils.c(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});

    /* renamed from: a, reason: collision with root package name */
    private final zzx f5008a;

    /* renamed from: b, reason: collision with root package name */
    private final zzaab f5009b;

    /* renamed from: c, reason: collision with root package name */
    private final zzaam f5010c;

    public zzac(zzx zzxVar, zzaab zzaabVar, zzaam zzaamVar) {
        this.f5008a = zzxVar;
        this.f5009b = zzaabVar;
        this.f5010c = zzaamVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzx zzxVar;
        zzaqw zzaqwVar2 = zzaqwVar;
        int iIntValue = f5007d.get((String) map.get("a")).intValue();
        if (iIntValue != 5 && iIntValue != 7 && (zzxVar = this.f5008a) != null && !zzxVar.c()) {
            this.f5008a.d(null);
            return;
        }
        if (iIntValue == 1) {
            this.f5009b.j(map);
            return;
        }
        if (iIntValue == 3) {
            new zzaae(zzaqwVar2, map).g();
            return;
        }
        if (iIntValue == 4) {
            new zzzy(zzaqwVar2, map).h();
            return;
        }
        if (iIntValue == 5) {
            new zzaad(zzaqwVar2, map).a();
            return;
        }
        if (iIntValue == 6) {
            this.f5009b.k(true);
        } else if (iIntValue != 7) {
            zzane.h("Unknown MRAID command called.");
        } else if (((Boolean) zzkb.g().c(zznk.f9479g0)).booleanValue()) {
            this.f5010c.W4();
        }
    }
}
