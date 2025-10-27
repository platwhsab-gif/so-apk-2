package com.google.android.gms.ads.internal.gmsg;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.internal.ads.zzadh;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzab implements zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5006a;

    public zzab(Context context) {
        this.f5006a = context;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        if (zzbv.C().v(this.f5006a)) {
            zzbv.C().d(this.f5006a, map.get("eventName"), map.get("eventId"));
        }
    }
}
