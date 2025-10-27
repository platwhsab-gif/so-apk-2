package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzaad {

    /* renamed from: a, reason: collision with root package name */
    private final zzaqw f7436a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7437b;

    /* renamed from: c, reason: collision with root package name */
    private final String f7438c;

    public zzaad(zzaqw zzaqwVar, Map<String, String> map) {
        this.f7436a = zzaqwVar;
        this.f7438c = map.get("forceOrientation");
        this.f7437b = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean(map.get("allowOrientationChange")) : true;
    }

    public final void a() {
        if (this.f7436a == null) {
            zzane.i("AdWebView is null");
        } else {
            this.f7436a.setRequestedOrientation("portrait".equalsIgnoreCase(this.f7438c) ? zzbv.h().r() : "landscape".equalsIgnoreCase(this.f7438c) ? zzbv.h().q() : this.f7437b ? -1 : zzbv.h().s());
        }
    }
}
