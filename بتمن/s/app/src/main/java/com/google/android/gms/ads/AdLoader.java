package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzjf;
import com.google.android.gms.internal.ads.zzjm;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzkk;
import com.google.android.gms.internal.ads.zzkn;
import com.google.android.gms.internal.ads.zzlw;
import com.google.android.gms.internal.ads.zzpl;
import com.google.android.gms.internal.ads.zzrx;
import com.google.android.gms.internal.ads.zzry;
import com.google.android.gms.internal.ads.zzrz;
import com.google.android.gms.internal.ads.zzsa;
import com.google.android.gms.internal.ads.zzsd;
import com.google.android.gms.internal.ads.zzxm;

/* loaded from: classes.dex */
public class AdLoader {

    /* renamed from: a, reason: collision with root package name */
    private final zzjm f4881a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f4882b;

    /* renamed from: c, reason: collision with root package name */
    private final zzkk f4883c;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final Context f4884a;

        /* renamed from: b, reason: collision with root package name */
        private final zzkn f4885b;

        private Builder(Context context, zzkn zzknVar) {
            this.f4884a = context;
            this.f4885b = zzknVar;
        }

        public Builder(Context context, String str) {
            this((Context) Preconditions.l(context, "context cannot be null"), zzkb.c().g(context, str, new zzxm()));
        }

        public AdLoader a() {
            try {
                return new AdLoader(this.f4884a, this.f4885b.C1());
            } catch (RemoteException e8) {
                zzane.d("Failed to build AdLoader.", e8);
                return null;
            }
        }

        public Builder b(NativeAppInstallAd.OnAppInstallAdLoadedListener onAppInstallAdLoadedListener) {
            try {
                this.f4885b.C5(new zzrx(onAppInstallAdLoadedListener));
            } catch (RemoteException e8) {
                zzane.e("Failed to add app install ad listener", e8);
            }
            return this;
        }

        public Builder c(NativeContentAd.OnContentAdLoadedListener onContentAdLoadedListener) {
            try {
                this.f4885b.q6(new zzry(onContentAdLoadedListener));
            } catch (RemoteException e8) {
                zzane.e("Failed to add content ad listener", e8);
            }
            return this;
        }

        public Builder d(String str, NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener onCustomTemplateAdLoadedListener, NativeCustomTemplateAd.OnCustomClickListener onCustomClickListener) {
            try {
                this.f4885b.C3(str, new zzsa(onCustomTemplateAdLoadedListener), onCustomClickListener == null ? null : new zzrz(onCustomClickListener));
            } catch (RemoteException e8) {
                zzane.e("Failed to add custom template ad listener", e8);
            }
            return this;
        }

        public Builder e(UnifiedNativeAd.OnUnifiedNativeAdLoadedListener onUnifiedNativeAdLoadedListener) {
            try {
                this.f4885b.s6(new zzsd(onUnifiedNativeAdLoadedListener));
            } catch (RemoteException e8) {
                zzane.e("Failed to add google native ad listener", e8);
            }
            return this;
        }

        public Builder f(AdListener adListener) {
            try {
                this.f4885b.e1(new zzjf(adListener));
            } catch (RemoteException e8) {
                zzane.e("Failed to set AdListener.", e8);
            }
            return this;
        }

        public Builder g(NativeAdOptions nativeAdOptions) {
            try {
                this.f4885b.e5(new zzpl(nativeAdOptions));
            } catch (RemoteException e8) {
                zzane.e("Failed to specify native ad options", e8);
            }
            return this;
        }
    }

    AdLoader(Context context, zzkk zzkkVar) {
        this(context, zzkkVar, zzjm.f9314a);
    }

    private AdLoader(Context context, zzkk zzkkVar, zzjm zzjmVar) {
        this.f4882b = context;
        this.f4883c = zzkkVar;
        this.f4881a = zzjmVar;
    }

    private final void b(zzlw zzlwVar) {
        try {
            this.f4883c.o6(zzjm.a(this.f4882b, zzlwVar));
        } catch (RemoteException e8) {
            zzane.d("Failed to load ad.", e8);
        }
    }

    public void a(AdRequest adRequest) {
        b(adRequest.a());
    }
}
