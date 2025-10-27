package com.google.ads.mediation.customevent;

import android.app.Activity;
import android.view.View;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.d;
import com.google.android.gms.ads.mediation.customevent.CustomEventExtras;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzane;
import u0.c;

@KeepName
/* loaded from: classes.dex */
public final class CustomEventAdapter implements MediationBannerAdapter<CustomEventExtras, c>, MediationInterstitialAdapter<CustomEventExtras, c> {

    /* renamed from: a, reason: collision with root package name */
    private View f4417a;

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    private CustomEventBanner f4418b;

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private CustomEventInterstitial f4419c;

    @VisibleForTesting
    static final class a implements u0.a {

        /* renamed from: a, reason: collision with root package name */
        private final CustomEventAdapter f4420a;

        /* renamed from: b, reason: collision with root package name */
        private final com.google.ads.mediation.c f4421b;

        public a(CustomEventAdapter customEventAdapter, com.google.ads.mediation.c cVar) {
            this.f4420a = customEventAdapter;
            this.f4421b = cVar;
        }
    }

    @VisibleForTesting
    class b implements u0.b {

        /* renamed from: a, reason: collision with root package name */
        private final CustomEventAdapter f4422a;

        /* renamed from: b, reason: collision with root package name */
        private final d f4423b;

        public b(CustomEventAdapter customEventAdapter, d dVar) {
            this.f4422a = customEventAdapter;
            this.f4423b = dVar;
        }
    }

    private static <T> T a(String str) {
        try {
            return (T) Class.forName(str).newInstance();
        } catch (Throwable th) {
            String message = th.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(message).length());
            sb.append("Could not instantiate custom event adapter: ");
            sb.append(str);
            sb.append(". ");
            sb.append(message);
            zzane.i(sb.toString());
            return null;
        }
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter, com.google.ads.mediation.b
    public final void destroy() {
        CustomEventBanner customEventBanner = this.f4418b;
        if (customEventBanner != null) {
            customEventBanner.destroy();
        }
        CustomEventInterstitial customEventInterstitial = this.f4419c;
        if (customEventInterstitial != null) {
            customEventInterstitial.destroy();
        }
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter, com.google.ads.mediation.b
    public final Class<CustomEventExtras> getAdditionalParametersType() {
        return CustomEventExtras.class;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter
    public final View getBannerView() {
        return this.f4417a;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter, com.google.ads.mediation.b
    public final Class<c> getServerParametersType() {
        return c.class;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter
    public final void requestBannerAd(com.google.ads.mediation.c cVar, Activity activity, c cVar2, t0.c cVar3, com.google.ads.mediation.a aVar, CustomEventExtras customEventExtras) {
        CustomEventBanner customEventBanner = (CustomEventBanner) a(cVar2.f16712b);
        this.f4418b = customEventBanner;
        if (customEventBanner == null) {
            cVar.b(this, t0.a.INTERNAL_ERROR);
        } else {
            this.f4418b.requestBannerAd(new a(this, cVar), activity, cVar2.f16711a, cVar2.f16713c, cVar3, aVar, customEventExtras == null ? null : customEventExtras.a(cVar2.f16711a));
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(d dVar, Activity activity, c cVar, com.google.ads.mediation.a aVar, CustomEventExtras customEventExtras) {
        CustomEventInterstitial customEventInterstitial = (CustomEventInterstitial) a(cVar.f16712b);
        this.f4419c = customEventInterstitial;
        if (customEventInterstitial == null) {
            dVar.a(this, t0.a.INTERNAL_ERROR);
        } else {
            this.f4419c.requestInterstitialAd(new b(this, dVar), activity, cVar.f16711a, cVar.f16713c, aVar, customEventExtras == null ? null : customEventExtras.a(cVar.f16711a));
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        this.f4419c.showInterstitial();
    }
}
