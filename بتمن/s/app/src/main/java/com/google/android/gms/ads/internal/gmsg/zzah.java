package com.google.android.gms.ads.internal.gmsg;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaig;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzna;
import com.google.android.gms.internal.ads.zznk;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzah implements zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final zzai f5027a;

    public zzah(zzai zzaiVar) {
        this.f5027a = zzaiVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get("action");
        if ("grant".equals(str)) {
            zzaig zzaigVar = null;
            try {
                int i8 = Integer.parseInt(map.get("amount"));
                String str2 = map.get("type");
                if (!TextUtils.isEmpty(str2)) {
                    zzaigVar = new zzaig(str2, i8);
                }
            } catch (NumberFormatException e8) {
                zzane.e("Unable to parse reward amount.", e8);
            }
            this.f5027a.Q4(zzaigVar);
            return;
        }
        if ("video_start".equals(str)) {
            this.f5027a.e7();
            return;
        }
        if ("video_complete".equals(str)) {
            zzna<Boolean> zznaVar = zznk.V0;
            if (((Boolean) zzkb.g().c(zznaVar)).booleanValue() && ((Boolean) zzkb.g().c(zznaVar)).booleanValue()) {
                this.f5027a.a5();
            }
        }
    }
}
