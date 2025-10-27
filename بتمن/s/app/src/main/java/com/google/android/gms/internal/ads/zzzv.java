package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.common.util.PlatformVersion;
import l.d;

@zzadh
/* loaded from: classes.dex */
public final class zzzv implements MediationInterstitialAdapter {

    /* renamed from: a, reason: collision with root package name */
    private Activity f10039a;

    /* renamed from: b, reason: collision with root package name */
    private MediationInterstitialListener f10040b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f10041c;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void onDestroy() {
        zzane.f("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void onPause() {
        zzane.f("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void onResume() {
        zzane.f("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        this.f10040b = mediationInterstitialListener;
        if (mediationInterstitialListener == null) {
            zzane.i("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            zzane.i("AdMobCustomTabs can only work with Activity context. Bailing out.");
            this.f10040b.d(this, 0);
            return;
        }
        if (!(PlatformVersion.c() && zzoh.g(context))) {
            zzane.i("Default browser does not support custom tabs. Bailing out.");
            this.f10040b.d(this, 0);
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            zzane.i("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            this.f10040b.d(this, 0);
        } else {
            this.f10039a = (Activity) context;
            this.f10041c = Uri.parse(string);
            this.f10040b.o(this);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() throws SecurityException {
        l.d dVarB = new d.a().b();
        dVarB.f14192a.setData(this.f10041c);
        zzakk.f8052h.post(new ml(this, new AdOverlayInfoParcel(new com.google.android.gms.ads.internal.overlay.zzc(dVarB.f14192a), null, new ll(this), null, new zzang(0, 0, false))));
        zzbv.j().u();
    }
}
