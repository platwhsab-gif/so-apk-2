package com.google.android.gms.internal.ads;

import android.util.Log;

@zzadh
/* loaded from: classes.dex */
public final class zzakb extends zzane {
    public static void l(String str) {
        if (m()) {
            Log.v("Ads", str);
        }
    }

    public static boolean m() {
        if (zzane.b(2)) {
            return ((Boolean) zzkb.g().c(zznk.R1)).booleanValue();
        }
        return false;
    }
}
