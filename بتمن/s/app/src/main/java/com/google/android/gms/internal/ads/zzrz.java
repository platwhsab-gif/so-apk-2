package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.formats.NativeCustomTemplateAd;

@zzadh
/* loaded from: classes.dex */
public final class zzrz extends zzrd {

    /* renamed from: g, reason: collision with root package name */
    private final NativeCustomTemplateAd.OnCustomClickListener f9815g;

    public zzrz(NativeCustomTemplateAd.OnCustomClickListener onCustomClickListener) {
        this.f9815g = onCustomClickListener;
    }

    @Override // com.google.android.gms.internal.ads.zzrc
    public final void p0(zzqs zzqsVar, String str) {
        this.f9815g.e(zzqv.a(zzqsVar), str);
    }
}
