package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

@zzadh
/* loaded from: classes.dex */
public final class zzaje implements zzajg {
    @Override // com.google.android.gms.internal.ads.zzajg
    public final zzanz<String> a(String str, PackageInfo packageInfo) {
        return zzano.m(str);
    }

    @Override // com.google.android.gms.internal.ads.zzajg
    public final zzanz<AdvertisingIdClient.Info> b(Context context) {
        zzaoj zzaojVar = new zzaoj();
        zzkb.b();
        if (zzamu.q(context)) {
            zzaki.b(new g2(this, context, zzaojVar));
        }
        return zzaojVar;
    }
}
