package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzaqd implements com.google.android.gms.ads.internal.gmsg.zzv<zzapw> {
    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzapw zzapwVar, Map map) {
        zzapw zzapwVar2 = zzapwVar;
        if (((Boolean) zzkb.g().c(zznk.f9469e2)).booleanValue()) {
            zzarl zzarlVarR0 = zzapwVar2.r0();
            if (zzarlVarR0 == null) {
                try {
                    zzarl zzarlVar = new zzarl(zzapwVar2, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                    zzapwVar2.t0(zzarlVar);
                    zzarlVarR0 = zzarlVar;
                } catch (NullPointerException e8) {
                    e = e8;
                    zzane.d("Unable to parse videoMeta message.", e);
                    zzbv.j().g(e, "VideoMetaGmsgHandler.onGmsg");
                    return;
                } catch (NumberFormatException e9) {
                    e = e9;
                    zzane.d("Unable to parse videoMeta message.", e);
                    zzbv.j().g(e, "VideoMetaGmsgHandler.onGmsg");
                    return;
                }
            }
            boolean zEquals = "1".equals(map.get("muted"));
            float f8 = Float.parseFloat((String) map.get("currentTime"));
            int i8 = Integer.parseInt((String) map.get("playbackState"));
            if (i8 < 0 || 3 < i8) {
                i8 = 0;
            }
            String str = (String) map.get("aspectRatio");
            float f9 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
            if (zzane.b(3)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 79);
                sb.append("Video Meta GMSG: isMuted : ");
                sb.append(zEquals);
                sb.append(" , playbackState : ");
                sb.append(i8);
                sb.append(" , aspectRatio : ");
                sb.append(str);
                zzane.f(sb.toString());
            }
            zzarlVarR0.n7(f8, i8, zEquals, f9);
        }
    }
}
