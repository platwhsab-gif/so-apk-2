package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.formats.NativeCustomTemplateAd;

@zzadh
/* loaded from: classes.dex */
public final class zzsa extends zzrg {

    /* renamed from: g, reason: collision with root package name */
    private final NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener f9816g;

    public zzsa(NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener onCustomTemplateAdLoadedListener) {
        this.f9816g = onCustomTemplateAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    public final void O3(zzqs zzqsVar) {
        this.f9816g.c(zzqv.a(zzqsVar));
    }
}
