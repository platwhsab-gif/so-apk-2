package com.google.ads.mediation;

import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.reward.RewardItem;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;

/* loaded from: classes.dex */
final class g implements RewardedVideoAdListener {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ AbstractAdViewAdapter f4425a;

    g(AbstractAdViewAdapter abstractAdViewAdapter) {
        this.f4425a = abstractAdViewAdapter;
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void B() {
        this.f4425a.zzhb.K(this.f4425a);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void E() {
        this.f4425a.zzhb.Q(this.f4425a);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void Q0() {
        this.f4425a.zzhb.O(this.f4425a);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void R0(RewardItem rewardItem) {
        this.f4425a.zzhb.P(this.f4425a, rewardItem);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void U() {
        this.f4425a.zzhb.S(this.f4425a);
        AbstractAdViewAdapter.zza(this.f4425a, (InterstitialAd) null);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void X() {
        this.f4425a.zzhb.M(this.f4425a);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void e0(int i8) {
        this.f4425a.zzhb.L(this.f4425a, i8);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public final void z() {
        this.f4425a.zzhb.N(this.f4425a);
    }
}
