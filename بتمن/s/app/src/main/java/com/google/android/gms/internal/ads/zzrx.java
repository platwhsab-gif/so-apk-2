package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.formats.NativeAppInstallAd;

@zzadh
/* loaded from: classes.dex */
public final class zzrx extends zzqx {

    /* renamed from: g, reason: collision with root package name */
    private final NativeAppInstallAd.OnAppInstallAdLoadedListener f9813g;

    public zzrx(NativeAppInstallAd.OnAppInstallAdLoadedListener onAppInstallAdLoadedListener) {
        this.f9813g = onAppInstallAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzqw
    public final void R1(zzqk zzqkVar) {
        this.f9813g.a(new zzqn(zzqkVar));
    }
}
