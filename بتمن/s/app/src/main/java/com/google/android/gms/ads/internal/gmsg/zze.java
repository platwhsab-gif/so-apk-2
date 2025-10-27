package com.google.android.gms.ads.internal.gmsg;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zznx;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zze implements zzv<zzaqw> {
    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        String str = (String) map.get("action");
        if ("tick".equals(str)) {
            String str2 = (String) map.get("label");
            String str3 = (String) map.get("start_label");
            String str4 = (String) map.get("timestamp");
            if (TextUtils.isEmpty(str2)) {
                zzane.i("No label given for CSI tick.");
                return;
            }
            if (TextUtils.isEmpty(str4)) {
                zzane.i("No timestamp given for CSI tick.");
                return;
            }
            try {
                long jA = zzbv.m().a() + (Long.parseLong(str4) - zzbv.m().b());
                if (TextUtils.isEmpty(str3)) {
                    str3 = "native:view_load";
                }
                zzaqwVar2.c0().b(str2, str3, jA);
                return;
            } catch (NumberFormatException e8) {
                zzane.e("Malformed timestamp for CSI tick.", e8);
                return;
            }
        }
        if ("experiment".equals(str)) {
            String str5 = (String) map.get("value");
            if (TextUtils.isEmpty(str5)) {
                zzane.i("No value given for CSI experiment.");
                return;
            }
            zznx zznxVarC = zzaqwVar2.c0().c();
            if (zznxVarC == null) {
                zzane.i("No ticker for WebView, dropping experiment ID.");
                return;
            } else {
                zznxVarC.f("e", str5);
                return;
            }
        }
        if ("extra".equals(str)) {
            String str6 = (String) map.get("name");
            String str7 = (String) map.get("value");
            if (TextUtils.isEmpty(str7)) {
                zzane.i("No value given for CSI extra.");
                return;
            }
            if (TextUtils.isEmpty(str6)) {
                zzane.i("No name given for CSI extra.");
                return;
            }
            zznx zznxVarC2 = zzaqwVar2.c0().c();
            if (zznxVarC2 == null) {
                zzane.i("No ticker for WebView, dropping extra parameter.");
            } else {
                zznxVarC2.f(str6, str7);
            }
        }
    }
}
