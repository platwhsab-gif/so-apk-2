package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;

@zzadh
/* loaded from: classes.dex */
public final class zzamm {
    public static boolean a(zzjj zzjjVar) {
        Bundle bundle = zzjjVar.f9291s;
        if (bundle == null) {
            bundle = new Bundle();
        }
        return (bundle.getBundle(AdMobAdapter.class.getName()) != null ? bundle.getBundle(AdMobAdapter.class.getName()) : new Bundle()).getBoolean("render_test_label", false);
    }
}
