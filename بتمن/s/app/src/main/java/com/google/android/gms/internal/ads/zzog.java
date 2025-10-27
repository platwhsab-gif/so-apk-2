package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.doubleclick.OnCustomRenderedAdLoadedListener;

@zzadh
/* loaded from: classes.dex */
public final class zzog extends zzoe {

    /* renamed from: g, reason: collision with root package name */
    private final OnCustomRenderedAdLoadedListener f9629g;

    public zzog(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.f9629g = onCustomRenderedAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzod
    public final void J6(zzoa zzoaVar) {
        this.f9629g.a(new zznz(zzoaVar));
    }
}
