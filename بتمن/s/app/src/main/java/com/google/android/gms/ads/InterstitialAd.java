package com.google.android.gms.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.ads.reward.zza;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzma;

/* loaded from: classes.dex */
public final class InterstitialAd {

    /* renamed from: a, reason: collision with root package name */
    private final zzma f4902a;

    public InterstitialAd(Context context) {
        this.f4902a = new zzma(context);
        Preconditions.l(context, "Context cannot be null");
    }

    public final void a(AdRequest adRequest) {
        this.f4902a.h(adRequest.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(AdListener adListener) {
        this.f4902a.a(adListener);
        if (adListener != 0 && (adListener instanceof zzjd)) {
            this.f4902a.g((zzjd) adListener);
        } else if (adListener == 0) {
            this.f4902a.g(null);
        }
    }

    public final void c(String str) {
        this.f4902a.b(str);
    }

    public final void d(boolean z8) {
        this.f4902a.c(z8);
    }

    public final void e(RewardedVideoAdListener rewardedVideoAdListener) {
        this.f4902a.d(rewardedVideoAdListener);
    }

    public final void f() {
        this.f4902a.e();
    }

    public final void g(zza zzaVar) {
        this.f4902a.f(zzaVar);
    }

    public final void h(boolean z8) {
        this.f4902a.i(true);
    }

    public final Bundle i() {
        return this.f4902a.k();
    }
}
