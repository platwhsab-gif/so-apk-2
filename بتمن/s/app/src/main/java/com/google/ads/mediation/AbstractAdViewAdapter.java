package com.google.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.NativeAdView;
import com.google.android.gms.ads.formats.NativeAdViewHolder;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAdView;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.NativeAppInstallAdMapper;
import com.google.android.gms.ads.mediation.NativeContentAdMapper;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.zza;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdListener;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzatm;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzlo;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@zzadh
/* loaded from: classes.dex */
public abstract class AbstractAdViewAdapter implements com.google.android.gms.ads.mediation.MediationBannerAdapter, MediationNativeAdapter, OnImmersiveModeUpdatedListener, zza, MediationRewardedVideoAdAdapter, zzatm {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private AdView zzgw;
    private InterstitialAd zzgx;
    private AdLoader zzgy;
    private Context zzgz;
    private InterstitialAd zzha;
    private MediationRewardedVideoAdListener zzhb;

    @VisibleForTesting
    private final RewardedVideoAdListener zzhc = new g(this);

    static class a extends NativeAppInstallAdMapper {

        /* renamed from: p, reason: collision with root package name */
        private final NativeAppInstallAd f4403p;

        public a(NativeAppInstallAd nativeAppInstallAd) {
            this.f4403p = nativeAppInstallAd;
            z(nativeAppInstallAd.d().toString());
            B(nativeAppInstallAd.f());
            x(nativeAppInstallAd.b().toString());
            A(nativeAppInstallAd.e());
            y(nativeAppInstallAd.c().toString());
            if (nativeAppInstallAd.h() != null) {
                D(nativeAppInstallAd.h().doubleValue());
            }
            if (nativeAppInstallAd.i() != null) {
                E(nativeAppInstallAd.i().toString());
            }
            if (nativeAppInstallAd.g() != null) {
                C(nativeAppInstallAd.g().toString());
            }
            j(true);
            i(true);
            n(nativeAppInstallAd.j());
        }

        @Override // com.google.android.gms.ads.mediation.NativeAdMapper
        public final void k(View view) {
            if (view instanceof NativeAdView) {
                ((NativeAdView) view).setNativeAd(this.f4403p);
            }
            NativeAdViewHolder nativeAdViewHolder = NativeAdViewHolder.f4928c.get(view);
            if (nativeAdViewHolder != null) {
                nativeAdViewHolder.a(this.f4403p);
            }
        }
    }

    static class b extends NativeContentAdMapper {

        /* renamed from: n, reason: collision with root package name */
        private final NativeContentAd f4404n;

        public b(NativeContentAd nativeContentAd) {
            this.f4404n = nativeContentAd;
            y(nativeContentAd.e().toString());
            z(nativeContentAd.f());
            w(nativeContentAd.c().toString());
            if (nativeContentAd.g() != null) {
                A(nativeContentAd.g());
            }
            x(nativeContentAd.d().toString());
            v(nativeContentAd.b().toString());
            j(true);
            i(true);
            n(nativeContentAd.h());
        }

        @Override // com.google.android.gms.ads.mediation.NativeAdMapper
        public final void k(View view) {
            if (view instanceof NativeAdView) {
                ((NativeAdView) view).setNativeAd(this.f4404n);
            }
            NativeAdViewHolder nativeAdViewHolder = NativeAdViewHolder.f4928c.get(view);
            if (nativeAdViewHolder != null) {
                nativeAdViewHolder.a(this.f4404n);
            }
        }
    }

    static class c extends UnifiedNativeAdMapper {

        /* renamed from: r, reason: collision with root package name */
        private final UnifiedNativeAd f4405r;

        public c(UnifiedNativeAd unifiedNativeAd) {
            this.f4405r = unifiedNativeAd;
            u(unifiedNativeAd.d());
            w(unifiedNativeAd.f());
            s(unifiedNativeAd.b());
            v(unifiedNativeAd.e());
            t(unifiedNativeAd.c());
            r(unifiedNativeAd.a());
            A(unifiedNativeAd.h());
            B(unifiedNativeAd.i());
            z(unifiedNativeAd.g());
            G(unifiedNativeAd.l());
            y(true);
            x(true);
            E(unifiedNativeAd.j());
        }

        @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
        public final void C(View view, Map<String, View> map, Map<String, View> map2) {
            if (view instanceof UnifiedNativeAdView) {
                ((UnifiedNativeAdView) view).setNativeAd(this.f4405r);
                return;
            }
            NativeAdViewHolder nativeAdViewHolder = NativeAdViewHolder.f4928c.get(view);
            if (nativeAdViewHolder != null) {
                nativeAdViewHolder.b(this.f4405r);
            }
        }
    }

    @VisibleForTesting
    static final class d extends AdListener implements AppEventListener, zzjd {

        /* renamed from: g, reason: collision with root package name */
        @VisibleForTesting
        private final AbstractAdViewAdapter f4406g;

        /* renamed from: h, reason: collision with root package name */
        @VisibleForTesting
        private final MediationBannerListener f4407h;

        public d(AbstractAdViewAdapter abstractAdViewAdapter, MediationBannerListener mediationBannerListener) {
            this.f4406g = abstractAdViewAdapter;
            this.f4407h = mediationBannerListener;
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void f() {
            this.f4407h.a(this.f4406g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void g(int i8) {
            this.f4407h.w(this.f4406g, i8);
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.internal.ads.zzjd
        public final void i() {
            this.f4407h.e(this.f4406g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void j() {
            this.f4407h.n(this.f4406g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void k() {
            this.f4407h.g(this.f4406g);
        }

        @Override // com.google.android.gms.ads.doubleclick.AppEventListener
        public final void l(String str, String str2) {
            this.f4407h.k(this.f4406g, str, str2);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void m() {
            this.f4407h.p(this.f4406g);
        }
    }

    @VisibleForTesting
    static final class e extends AdListener implements zzjd {

        /* renamed from: g, reason: collision with root package name */
        @VisibleForTesting
        private final AbstractAdViewAdapter f4408g;

        /* renamed from: h, reason: collision with root package name */
        @VisibleForTesting
        private final MediationInterstitialListener f4409h;

        public e(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
            this.f4408g = abstractAdViewAdapter;
            this.f4409h = mediationInterstitialListener;
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void f() {
            this.f4409h.q(this.f4408g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void g(int i8) {
            this.f4409h.d(this.f4408g, i8);
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.internal.ads.zzjd
        public final void i() {
            this.f4409h.l(this.f4408g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void j() {
            this.f4409h.c(this.f4408g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void k() {
            this.f4409h.o(this.f4408g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void m() {
            this.f4409h.v(this.f4408g);
        }
    }

    @VisibleForTesting
    static final class f extends AdListener implements NativeAppInstallAd.OnAppInstallAdLoadedListener, NativeContentAd.OnContentAdLoadedListener, NativeCustomTemplateAd.OnCustomClickListener, NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener, UnifiedNativeAd.OnUnifiedNativeAdLoadedListener {

        /* renamed from: g, reason: collision with root package name */
        @VisibleForTesting
        private final AbstractAdViewAdapter f4410g;

        /* renamed from: h, reason: collision with root package name */
        @VisibleForTesting
        private final MediationNativeListener f4411h;

        public f(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
            this.f4410g = abstractAdViewAdapter;
            this.f4411h = mediationNativeListener;
        }

        @Override // com.google.android.gms.ads.formats.NativeAppInstallAd.OnAppInstallAdLoadedListener
        public final void a(NativeAppInstallAd nativeAppInstallAd) {
            this.f4411h.r(this.f4410g, new a(nativeAppInstallAd));
        }

        @Override // com.google.android.gms.ads.formats.UnifiedNativeAd.OnUnifiedNativeAdLoadedListener
        public final void b(UnifiedNativeAd unifiedNativeAd) {
            this.f4411h.s(this.f4410g, new c(unifiedNativeAd));
        }

        @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener
        public final void c(NativeCustomTemplateAd nativeCustomTemplateAd) {
            this.f4411h.j(this.f4410g, nativeCustomTemplateAd);
        }

        @Override // com.google.android.gms.ads.formats.NativeContentAd.OnContentAdLoadedListener
        public final void d(NativeContentAd nativeContentAd) {
            this.f4411h.r(this.f4410g, new b(nativeContentAd));
        }

        @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd.OnCustomClickListener
        public final void e(NativeCustomTemplateAd nativeCustomTemplateAd, String str) {
            this.f4411h.t(this.f4410g, nativeCustomTemplateAd, str);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void f() {
            this.f4411h.f(this.f4410g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void g(int i8) {
            this.f4411h.h(this.f4410g, i8);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void h() {
            this.f4411h.u(this.f4410g);
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.internal.ads.zzjd
        public final void i() {
            this.f4411h.i(this.f4410g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void j() {
            this.f4411h.m(this.f4410g);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void k() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void m() {
            this.f4411h.b(this.f4410g);
        }
    }

    private final AdRequest zza(Context context, MediationAdRequest mediationAdRequest, Bundle bundle, Bundle bundle2) {
        AdRequest.Builder builder = new AdRequest.Builder();
        Date dateF = mediationAdRequest.f();
        if (dateF != null) {
            builder.e(dateF);
        }
        int iM = mediationAdRequest.m();
        if (iM != 0) {
            builder.f(iM);
        }
        Set<String> setH = mediationAdRequest.h();
        if (setH != null) {
            Iterator<String> it = setH.iterator();
            while (it.hasNext()) {
                builder.a(it.next());
            }
        }
        Location locationK = mediationAdRequest.k();
        if (locationK != null) {
            builder.h(locationK);
        }
        if (mediationAdRequest.g()) {
            zzkb.b();
            builder.c(zzamu.l(context));
        }
        if (mediationAdRequest.a() != -1) {
            builder.i(mediationAdRequest.a() == 1);
        }
        builder.g(mediationAdRequest.c());
        builder.b(AdMobAdapter.class, zza(bundle, bundle2));
        return builder.d();
    }

    static /* synthetic */ InterstitialAd zza(AbstractAdViewAdapter abstractAdViewAdapter, InterstitialAd interstitialAd) {
        abstractAdViewAdapter.zzha = null;
        return null;
    }

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.zzgw;
    }

    @Override // com.google.android.gms.internal.ads.zzatm
    public Bundle getInterstitialAdapterInfo() {
        return new MediationAdapter.zza().a(1).b();
    }

    @Override // com.google.android.gms.ads.mediation.zza
    public zzlo getVideoController() {
        VideoController videoController;
        AdView adView = this.zzgw;
        if (adView == null || (videoController = adView.getVideoController()) == null) {
            return null;
        }
        return videoController.c();
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public void initialize(Context context, MediationAdRequest mediationAdRequest, String str, MediationRewardedVideoAdListener mediationRewardedVideoAdListener, Bundle bundle, Bundle bundle2) {
        this.zzgz = context.getApplicationContext();
        this.zzhb = mediationRewardedVideoAdListener;
        mediationRewardedVideoAdListener.R(this);
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public boolean isInitialized() {
        return this.zzhb != null;
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public void loadAd(MediationAdRequest mediationAdRequest, Bundle bundle, Bundle bundle2) {
        Context context = this.zzgz;
        if (context == null || this.zzhb == null) {
            zzane.a("AdMobAdapter.loadAd called before initialize.");
            return;
        }
        InterstitialAd interstitialAd = new InterstitialAd(context);
        this.zzha = interstitialAd;
        interstitialAd.h(true);
        this.zzha.c(getAdUnitId(bundle));
        this.zzha.e(this.zzhc);
        this.zzha.g(new h(this));
        this.zzha.a(zza(this.zzgz, mediationAdRequest, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter, com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter, com.google.android.gms.internal.ads.zzatm, com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void onDestroy() {
        AdView adView = this.zzgw;
        if (adView != null) {
            adView.a();
            this.zzgw = null;
        }
        if (this.zzgx != null) {
            this.zzgx = null;
        }
        if (this.zzgy != null) {
            this.zzgy = null;
        }
        if (this.zzha != null) {
            this.zzha = null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener
    public void onImmersiveModeUpdated(boolean z8) {
        InterstitialAd interstitialAd = this.zzgx;
        if (interstitialAd != null) {
            interstitialAd.d(z8);
        }
        InterstitialAd interstitialAd2 = this.zzha;
        if (interstitialAd2 != null) {
            interstitialAd2.d(z8);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter, com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter, com.google.android.gms.internal.ads.zzatm, com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void onPause() {
        AdView adView = this.zzgw;
        if (adView != null) {
            adView.c();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter, com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter, com.google.android.gms.internal.ads.zzatm, com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void onResume() {
        AdView adView = this.zzgw;
        if (adView != null) {
            adView.d();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, MediationBannerListener mediationBannerListener, Bundle bundle, AdSize adSize, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        AdView adView = new AdView(context);
        this.zzgw = adView;
        adView.setAdSize(new AdSize(adSize.c(), adSize.a()));
        this.zzgw.setAdUnitId(getAdUnitId(bundle));
        this.zzgw.setAdListener(new d(this, mediationBannerListener));
        this.zzgw.b(zza(context, mediationAdRequest, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        InterstitialAd interstitialAd = new InterstitialAd(context);
        this.zzgx = interstitialAd;
        interstitialAd.c(getAdUnitId(bundle));
        this.zzgx.b(new e(this, mediationInterstitialListener));
        this.zzgx.a(zza(context, mediationAdRequest, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, MediationNativeListener mediationNativeListener, Bundle bundle, NativeMediationAdRequest nativeMediationAdRequest, Bundle bundle2) {
        f fVar = new f(this, mediationNativeListener);
        AdLoader.Builder builderF = new AdLoader.Builder(context, bundle.getString(AD_UNIT_ID_PARAMETER)).f(fVar);
        NativeAdOptions nativeAdOptionsJ = nativeMediationAdRequest.j();
        if (nativeAdOptionsJ != null) {
            builderF.g(nativeAdOptionsJ);
        }
        if (nativeMediationAdRequest.b()) {
            builderF.e(fVar);
        }
        if (nativeMediationAdRequest.e()) {
            builderF.b(fVar);
        }
        if (nativeMediationAdRequest.l()) {
            builderF.c(fVar);
        }
        if (nativeMediationAdRequest.i()) {
            for (String str : nativeMediationAdRequest.d().keySet()) {
                builderF.d(str, fVar, nativeMediationAdRequest.d().get(str).booleanValue() ? fVar : null);
            }
        }
        AdLoader adLoaderA = builderF.a();
        this.zzgy = adLoaderA;
        adLoaderA.a(zza(context, nativeMediationAdRequest, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        this.zzgx.f();
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public void showVideo() {
        this.zzha.f();
    }

    protected abstract Bundle zza(Bundle bundle, Bundle bundle2);
}
