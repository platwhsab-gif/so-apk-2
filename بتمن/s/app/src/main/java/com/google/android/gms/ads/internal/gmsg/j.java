package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzane;
import java.util.Map;

/* loaded from: classes.dex */
final class j implements zzv<Object> {
    j() {
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        String strValueOf = String.valueOf(map.get("string"));
        zzane.h(strValueOf.length() != 0 ? "Received log message: ".concat(strValueOf) : new String("Received log message: "));
    }
}
