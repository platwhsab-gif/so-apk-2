package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class ml implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ AdOverlayInfoParcel f6919g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzzv f6920h;

    ml(zzzv zzzvVar, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f6920h = zzzvVar;
        this.f6919g = adOverlayInfoParcel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbv.d();
        com.google.android.gms.ads.internal.overlay.zzl.a(this.f6920h.f10039a, this.f6919g, true);
    }
}
