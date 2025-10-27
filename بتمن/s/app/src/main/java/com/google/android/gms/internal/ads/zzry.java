package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.formats.NativeContentAd;

@zzadh
/* loaded from: classes.dex */
public final class zzry extends zzra {

    /* renamed from: g, reason: collision with root package name */
    private final NativeContentAd.OnContentAdLoadedListener f9814g;

    public zzry(NativeContentAd.OnContentAdLoadedListener onContentAdLoadedListener) {
        this.f9814g = onContentAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzqz
    public final void A4(zzqo zzqoVar) {
        this.f9814g.d(new zzqr(zzqoVar));
    }
}
