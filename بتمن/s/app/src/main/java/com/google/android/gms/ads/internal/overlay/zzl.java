package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzjd;

@zzadh
/* loaded from: classes.dex */
public final class zzl {
    public static void a(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z8) {
        if (adOverlayInfoParcel.f5089q == 4 && adOverlayInfoParcel.f5081i == null) {
            zzjd zzjdVar = adOverlayInfoParcel.f5080h;
            if (zzjdVar != null) {
                zzjdVar.i();
            }
            zzbv.c();
            zza.b(context, adOverlayInfoParcel.f5079g, adOverlayInfoParcel.f5087o);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.f5091s.f8155j);
        intent.putExtra("shouldCallOnOverlayOpened", z8);
        AdOverlayInfoParcel.r(intent, adOverlayInfoParcel);
        if (!PlatformVersion.i()) {
            intent.addFlags(524288);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        zzbv.f();
        zzakk.j(context, intent);
    }
}
