package com.google.ads.mediation;

import com.google.android.gms.ads.reward.zza;

/* loaded from: classes.dex */
final class h extends zza {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ AbstractAdViewAdapter f4426a;

    h(AbstractAdViewAdapter abstractAdViewAdapter) {
        this.f4426a = abstractAdViewAdapter;
    }

    @Override // com.google.android.gms.ads.reward.zza
    public final void a() {
        if (this.f4426a.zzha == null || this.f4426a.zzhb == null) {
            return;
        }
        this.f4426a.zzhb.J(this.f4426a.zzha.i());
    }
}
