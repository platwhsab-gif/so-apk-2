package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.google.android.gms.common.util.PlatformVersion;

@zzadh
/* loaded from: classes.dex */
public final class zzapo extends zzaph {
    @Override // com.google.android.gms.internal.ads.zzaph
    public final zzapg a(Context context, zzapw zzapwVar, int i8, boolean z8, zznx zznxVar, zzapv zzapvVar) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (PlatformVersion.b() && (applicationInfo == null || applicationInfo.targetSdkVersion >= 11)) {
            return new zzaov(context, z8, zzapwVar.I0().f(), zzapvVar, new zzapx(context, zzapwVar.Z(), zzapwVar.y0(), zznxVar, zzapwVar.v0()));
        }
        return null;
    }
}
