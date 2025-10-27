package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzy implements zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final zzz f5048a;

    public zzy(zzz zzzVar) {
        this.f5048a = zzzVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) throws NumberFormatException {
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        boolean zEquals2 = "1".equals(map.get("blur"));
        float f8 = 0.0f;
        try {
            if (map.get("blurRadius") != null) {
                f8 = Float.parseFloat(map.get("blurRadius"));
            }
        } catch (NumberFormatException e8) {
            zzane.d("Fail to parse float", e8);
        }
        this.f5048a.E1(zEquals);
        this.f5048a.k4(zEquals2, f8);
    }
}
