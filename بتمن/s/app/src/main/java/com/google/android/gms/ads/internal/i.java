package com.google.android.gms.ads.internal;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzl;

/* loaded from: classes.dex */
final class i implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ AdOverlayInfoParcel f5052g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ h f5053h;

    i(h hVar, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f5053h = hVar;
        this.f5052g = adOverlayInfoParcel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbv.d();
        zzl.a(this.f5053h.f5050e.f5192l.f5313i, this.f5052g, true);
    }
}
