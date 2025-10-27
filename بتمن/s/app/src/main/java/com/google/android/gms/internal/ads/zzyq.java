package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.e;
import com.google.ads.mediation.f;

@zzadh
/* loaded from: classes.dex */
public final class zzyq<NETWORK_EXTRAS extends com.google.ads.mediation.f, SERVER_PARAMETERS extends com.google.ads.mediation.e> implements com.google.ads.mediation.c, com.google.ads.mediation.d {

    /* renamed from: a, reason: collision with root package name */
    private final zzxt f10033a;

    public zzyq(zzxt zzxtVar) {
        this.f10033a = zzxtVar;
    }

    @Override // com.google.ads.mediation.d
    public final void a(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter, t0.a aVar) {
        String strValueOf = String.valueOf(aVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
        sb.append("Adapter called onFailedToReceiveAd with error ");
        sb.append(strValueOf);
        sb.append(".");
        zzane.f(sb.toString());
        zzkb.b();
        if (!zzamu.y()) {
            zzane.g("#008 Must be called on the main UI thread.", null);
            zzamu.f8138a.post(new gl(this, aVar));
        } else {
            try {
                this.f10033a.D0(zzzc.a(aVar));
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    @Override // com.google.ads.mediation.c
    public final void b(MediationBannerAdapter<?, ?> mediationBannerAdapter, t0.a aVar) {
        String strValueOf = String.valueOf(aVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
        sb.append("Adapter called onFailedToReceiveAd with error. ");
        sb.append(strValueOf);
        zzane.f(sb.toString());
        zzkb.b();
        if (!zzamu.y()) {
            zzane.g("#008 Must be called on the main UI thread.", null);
            zzamu.f8138a.post(new fl(this, aVar));
        } else {
            try {
                this.f10033a.D0(zzzc.a(aVar));
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }
}
