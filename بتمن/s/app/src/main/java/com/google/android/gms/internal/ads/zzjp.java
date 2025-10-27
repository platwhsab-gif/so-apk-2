package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.doubleclick.AppEventListener;

@zzadh
/* loaded from: classes.dex */
public final class zzjp extends zzlb {

    /* renamed from: g, reason: collision with root package name */
    private final AppEventListener f9325g;

    public zzjp(AppEventListener appEventListener) {
        this.f9325g = appEventListener;
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void l(String str, String str2) {
        this.f9325g.l(str, str2);
    }

    public final AppEventListener n7() {
        return this.f9325g;
    }
}
