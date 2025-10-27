package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzc implements zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final zzd f5028a;

    public zzc(zzd zzdVar) {
        this.f5028a = zzdVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get("name");
        if (str == null) {
            zzane.i("App event with no name parameter.");
        } else {
            this.f5028a.l(str, map.get("info"));
        }
    }
}
