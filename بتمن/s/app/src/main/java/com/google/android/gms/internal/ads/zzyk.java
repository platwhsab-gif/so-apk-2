package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.NativeAppInstallAdMapper;
import com.google.android.gms.ads.mediation.NativeContentAdMapper;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.reward.mediation.InitializableMediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzyk extends zzxr {

    /* renamed from: g, reason: collision with root package name */
    private final MediationAdapter f10013g;

    /* renamed from: h, reason: collision with root package name */
    private zzyl f10014h;

    public zzyk(MediationAdapter mediationAdapter) {
        this.f10013g = mediationAdapter;
    }

    private final Bundle m7(String str, zzjj zzjjVar, String str2) throws RemoteException {
        String strValueOf = String.valueOf(str);
        zzane.i(strValueOf.length() != 0 ? "Server parameters: ".concat(strValueOf) : new String("Server parameters: "));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.f10013g instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (zzjjVar != null) {
                    bundle.putInt("tagForChildDirectedTreatment", zzjjVar.f9285m);
                }
            }
            return bundle;
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    private static boolean n7(zzjj zzjjVar) {
        if (zzjjVar.f9284l) {
            return true;
        }
        zzkb.b();
        return zzamu.x();
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void A() throws RemoteException {
        try {
            this.f10013g.onResume();
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void F5(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, String str2, zzxt zzxtVar) throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("Not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Requesting interstitial ad from adapter.");
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) this.f10013g;
            zzyj zzyjVar = new zzyj(zzjjVar.f9280h == -1 ? null : new Date(zzjjVar.f9280h), zzjjVar.f9282j, zzjjVar.f9283k != null ? new HashSet(zzjjVar.f9283k) : null, zzjjVar.f9289q, n7(zzjjVar), zzjjVar.f9285m, zzjjVar.f9296x);
            Bundle bundle = zzjjVar.f9291s;
            mediationInterstitialAdapter.requestInterstitialAd((Context) ObjectWrapper.T(iObjectWrapper), new zzyl(zzxtVar), m7(str, zzjjVar, str2), zzyjVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzxz H4() {
        NativeAdMapper nativeAdMapperY = this.f10014h.y();
        if (nativeAdMapperY instanceof NativeAppInstallAdMapper) {
            return new zzym((NativeAppInstallAdMapper) nativeAdMapperY);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void I(boolean z8) throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof OnImmersiveModeUpdatedListener)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.h(strValueOf.length() != 0 ? "Not an OnImmersiveModeUpdatedListener: ".concat(strValueOf) : new String("Not an OnImmersiveModeUpdatedListener: "));
        } else {
            try {
                ((OnImmersiveModeUpdatedListener) mediationAdapter).onImmersiveModeUpdated(z8);
            } catch (Throwable th) {
                zzane.d("", th);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void J4(IObjectWrapper iObjectWrapper, zzaic zzaicVar, List<String> list) throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof InitializableMediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not an InitializableMediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("Not an InitializableMediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Initialize rewarded video adapter.");
        try {
            InitializableMediationRewardedVideoAdAdapter initializableMediationRewardedVideoAdAdapter = (InitializableMediationRewardedVideoAdAdapter) this.f10013g;
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m7(it.next(), null, null));
            }
            initializableMediationRewardedVideoAdAdapter.initialize((Context) ObjectWrapper.T(iObjectWrapper), new zzaif(zzaicVar), arrayList);
        } catch (Throwable th) {
            zzane.e("Could not initialize rewarded video adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void L2(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, zzxt zzxtVar) throws RemoteException {
        F5(iObjectWrapper, zzjjVar, str, null, zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void O1(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, zzaic zzaicVar, String str2) throws RemoteException {
        zzyj zzyjVar;
        Bundle bundle;
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("Not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Initialize rewarded video adapter.");
        try {
            MediationRewardedVideoAdAdapter mediationRewardedVideoAdAdapter = (MediationRewardedVideoAdAdapter) this.f10013g;
            Bundle bundleM7 = m7(str2, zzjjVar, null);
            if (zzjjVar != null) {
                zzyj zzyjVar2 = new zzyj(zzjjVar.f9280h == -1 ? null : new Date(zzjjVar.f9280h), zzjjVar.f9282j, zzjjVar.f9283k != null ? new HashSet(zzjjVar.f9283k) : null, zzjjVar.f9289q, n7(zzjjVar), zzjjVar.f9285m, zzjjVar.f9296x);
                Bundle bundle2 = zzjjVar.f9291s;
                bundle = bundle2 != null ? bundle2.getBundle(mediationRewardedVideoAdAdapter.getClass().getName()) : null;
                zzyjVar = zzyjVar2;
            } else {
                zzyjVar = null;
                bundle = null;
            }
            mediationRewardedVideoAdAdapter.initialize((Context) ObjectWrapper.T(iObjectWrapper), zzyjVar, str, new zzaif(zzaicVar), bundleM7, bundle);
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void R6(zzjj zzjjVar, String str, String str2) throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("Not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Requesting rewarded video ad from adapter.");
        try {
            MediationRewardedVideoAdAdapter mediationRewardedVideoAdAdapter = (MediationRewardedVideoAdAdapter) this.f10013g;
            zzyj zzyjVar = new zzyj(zzjjVar.f9280h == -1 ? null : new Date(zzjjVar.f9280h), zzjjVar.f9282j, zzjjVar.f9283k != null ? new HashSet(zzjjVar.f9283k) : null, zzjjVar.f9289q, n7(zzjjVar), zzjjVar.f9285m, zzjjVar.f9296x);
            Bundle bundle = zzjjVar.f9291s;
            mediationRewardedVideoAdAdapter.loadAd(zzyjVar, m7(str, zzjjVar, str2), bundle != null ? bundle.getBundle(mediationRewardedVideoAdAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final Bundle S3() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void U5(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, String str2, zzxt zzxtVar, zzpl zzplVar, List<String> list) throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationNativeAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationNativeAdapter: ".concat(strValueOf) : new String("Not a MediationNativeAdapter: "));
            throw new RemoteException();
        }
        try {
            MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) mediationAdapter;
            zzyo zzyoVar = new zzyo(zzjjVar.f9280h == -1 ? null : new Date(zzjjVar.f9280h), zzjjVar.f9282j, zzjjVar.f9283k != null ? new HashSet(zzjjVar.f9283k) : null, zzjjVar.f9289q, n7(zzjjVar), zzjjVar.f9285m, zzplVar, list, zzjjVar.f9296x);
            Bundle bundle = zzjjVar.f9291s;
            Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
            this.f10014h = new zzyl(zzxtVar);
            mediationNativeAdapter.requestNativeAd((Context) ObjectWrapper.T(iObjectWrapper), this.f10014h, m7(str, zzjjVar, str2), zzyoVar, bundle2);
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void destroy() throws RemoteException {
        try {
            this.f10013g.onDestroy();
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final Bundle getInterstitialAdapterInfo() {
        MediationAdapter mediationAdapter = this.f10013g;
        if (mediationAdapter instanceof zzatm) {
            return ((zzatm) mediationAdapter).getInterstitialAdapterInfo();
        }
        String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
        zzane.i(strValueOf.length() != 0 ? "Not a v2 MediationInterstitialAdapter: ".concat(strValueOf) : new String("Not a v2 MediationInterstitialAdapter: "));
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzlo getVideoController() {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof com.google.android.gms.ads.mediation.zza)) {
            return null;
        }
        try {
            return ((com.google.android.gms.ads.mediation.zza) mediationAdapter).getVideoController();
        } catch (Throwable th) {
            zzane.d("", th);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final IObjectWrapper getView() throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationBannerAdapter: ".concat(strValueOf) : new String("Not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        try {
            return ObjectWrapper.Z(((MediationBannerAdapter) mediationAdapter).getBannerView());
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final boolean isInitialized() throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("Not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Check if adapter is initialized.");
        try {
            return ((MediationRewardedVideoAdAdapter) this.f10013g).isInitialized();
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzyf n6() {
        UnifiedNativeAdMapper unifiedNativeAdMapperZ = this.f10014h.z();
        if (unifiedNativeAdMapperZ != null) {
            return new zzze(unifiedNativeAdMapperZ);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void pause() throws RemoteException {
        try {
            this.f10013g.onPause();
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final boolean q1() {
        return this.f10013g instanceof InitializableMediationRewardedVideoAdAdapter;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void showInterstitial() throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("Not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.f10013g).showInterstitial();
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void showVideo() throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("Not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Show rewarded video ad from adapter.");
        try {
            ((MediationRewardedVideoAdAdapter) this.f10013g).showVideo();
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void t2(zzjj zzjjVar, String str) throws RemoteException {
        R6(zzjjVar, str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzqs u2() {
        NativeCustomTemplateAd nativeCustomTemplateAdA = this.f10014h.A();
        if (nativeCustomTemplateAdA instanceof zzqv) {
            return ((zzqv) nativeCustomTemplateAdA).b();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final zzyc u5() {
        NativeAdMapper nativeAdMapperY = this.f10014h.y();
        if (nativeAdMapperY instanceof NativeContentAdMapper) {
            return new zzyn((NativeContentAdMapper) nativeAdMapperY);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void u6(IObjectWrapper iObjectWrapper, zzjn zzjnVar, zzjj zzjjVar, String str, String str2, zzxt zzxtVar) throws RemoteException {
        MediationAdapter mediationAdapter = this.f10013g;
        if (!(mediationAdapter instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzane.i(strValueOf.length() != 0 ? "Not a MediationBannerAdapter: ".concat(strValueOf) : new String("Not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        zzane.f("Requesting banner ad from adapter.");
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) this.f10013g;
            zzyj zzyjVar = new zzyj(zzjjVar.f9280h == -1 ? null : new Date(zzjjVar.f9280h), zzjjVar.f9282j, zzjjVar.f9283k != null ? new HashSet(zzjjVar.f9283k) : null, zzjjVar.f9289q, n7(zzjjVar), zzjjVar.f9285m, zzjjVar.f9296x);
            Bundle bundle = zzjjVar.f9291s;
            mediationBannerAdapter.requestBannerAd((Context) ObjectWrapper.T(iObjectWrapper), new zzyl(zzxtVar), m7(str, zzjjVar, str2), com.google.android.gms.ads.zzb.a(zzjnVar.f9319k, zzjnVar.f9316h, zzjnVar.f9315g), zzyjVar, bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzane.d("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void v4(IObjectWrapper iObjectWrapper, zzjn zzjnVar, zzjj zzjjVar, String str, zzxt zzxtVar) throws RemoteException {
        u6(iObjectWrapper, zzjnVar, zzjjVar, str, null, zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void v5(IObjectWrapper iObjectWrapper) throws RemoteException {
        try {
            ((OnContextChangedListener) this.f10013g).a((Context) ObjectWrapper.T(iObjectWrapper));
        } catch (Throwable th) {
            zzane.e("Failed", th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final Bundle zzmq() {
        MediationAdapter mediationAdapter = this.f10013g;
        if (mediationAdapter instanceof zzatl) {
            return ((zzatl) mediationAdapter).zzmq();
        }
        String strValueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
        zzane.i(strValueOf.length() != 0 ? "Not a v2 MediationBannerAdapter: ".concat(strValueOf) : new String("Not a v2 MediationBannerAdapter: "));
        return new Bundle();
    }
}
