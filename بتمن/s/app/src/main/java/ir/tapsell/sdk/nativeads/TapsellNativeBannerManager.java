package ir.tapsell.sdk.nativeads;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import e6.h;
import e6.k;
import ir.tapsell.sdk.AdRequestCallback;
import ir.tapsell.sdk.CacheSize;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.TapsellAdRequestListener;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import ir.tapsell.sdk.models.tapsellModel.TapsellNativeBannerAdModel;
import ir.tapsell.sdk.models.wrappers.NativeBannerCreativeWrapper;
import ir.tapsell.sdk.utils.i;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TapsellNativeBannerManager implements NoProguard {

    public static class Builder implements NoProguard {
        private int appInstallationViewTemplate;
        private int contentViewTemplate;
        private ViewGroup parentView;
        private int titleId = R.id.tapsell_nativead_title;
        private int descriptionId = R.id.tapsell_nativead_description;
        private int bannerId = R.id.tapsell_nativead_banner;
        private int logoId = R.id.tapsell_nativead_logo;
        private int ctaButtonId = R.id.tapsell_nativead_cta;
        private int sponsoredId = R.id.tapsell_nativead_sponsored;
        private int rateBarId = R.id.tapsell_nativead_rating;
        private int clickableId = R.id.tapsell_nativead_cta_view;

        private a makeIds() {
            a aVar = new a();
            aVar.f13302d = this.logoId;
            aVar.f13301c = this.bannerId;
            aVar.f13299a = this.titleId;
            aVar.f13300b = this.descriptionId;
            aVar.f13303e = this.ctaButtonId;
            aVar.f13305g = this.sponsoredId;
            aVar.f13304f = this.rateBarId;
            aVar.f13306h = this.clickableId;
            return aVar;
        }

        public TapsellNativeBannerViewManager inflateTemplate(Context context) {
            if (ir.tapsell.sdk.b.f13164c) {
                return new TapsellNativeBannerViewManager(context).createAdView(LayoutInflater.from(context), this.parentView, this.contentViewTemplate, this.appInstallationViewTemplate, makeIds());
            }
            b6.b.p("Tapsell must be initialized before requesting ad");
            return null;
        }

        public Builder setAppInstallationViewTemplate(int i8) {
            this.appInstallationViewTemplate = i8;
            return this;
        }

        public Builder setBannerId(int i8) {
            this.bannerId = i8;
            return this;
        }

        public Builder setCTAButtonId(int i8) {
            this.ctaButtonId = i8;
            return this;
        }

        public Builder setClickableViewId(int i8) {
            this.clickableId = i8;
            return this;
        }

        public Builder setContentViewTemplate(int i8) {
            this.contentViewTemplate = i8;
            return this;
        }

        public Builder setDescriptionId(int i8) {
            this.descriptionId = i8;
            return this;
        }

        public Builder setLogoId(int i8) {
            this.logoId = i8;
            return this;
        }

        public Builder setParentView(ViewGroup viewGroup) {
            this.parentView = viewGroup;
            return this;
        }

        public Builder setSponsoredId(int i8) {
            this.sponsoredId = i8;
            return this;
        }

        public Builder setTitleId(int i8) {
            this.titleId = i8;
            return this;
        }
    }

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f13299a;

        /* renamed from: b, reason: collision with root package name */
        int f13300b;

        /* renamed from: c, reason: collision with root package name */
        int f13301c;

        /* renamed from: d, reason: collision with root package name */
        int f13302d;

        /* renamed from: e, reason: collision with root package name */
        int f13303e;

        /* renamed from: f, reason: collision with root package name */
        int f13304f;

        /* renamed from: g, reason: collision with root package name */
        int f13305g;

        /* renamed from: h, reason: collision with root package name */
        int f13306h;

        a() {
        }
    }

    public static void bindAd(Context context, TapsellNativeBannerViewManager tapsellNativeBannerViewManager, String str, String str2) {
        tapsellNativeBannerViewManager.bind((TapsellNativeBannerAdModel) h.a(context).c(str, str2), false);
    }

    public static void bindAd(Context context, TapsellNativeBannerViewManager tapsellNativeBannerViewManager, String str, String str2, boolean z8) {
        tapsellNativeBannerViewManager.bind((TapsellNativeBannerAdModel) h.a(context).c(str, str2), z8);
    }

    public static void click(Context context, String str, String str2) {
        clickReport(context, str, str2);
        openAd(context, str, str2);
        done(context, str, str2);
    }

    private static void clickReport(Context context, String str, String str2) {
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = (TapsellNativeBannerAdModel) h.a(context).c(str, str2);
        if (isAdWrapperInvalid(tapsellNativeBannerAdModel)) {
            return;
        }
        tapsellNativeBannerAdModel.getAdSuggestion().reportAdIsClick();
    }

    public static void createCache(Context context, String str, CacheSize cacheSize) {
        if (ir.tapsell.sdk.b.f13164c) {
            h.a(context).f(str, AdTypeEnum.NATIVE_BANNER, cacheSize);
        } else {
            b6.b.p("Tapsell must be initialized before requesting ad");
        }
    }

    private static void doing(Context context, String str, String str2) {
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = (TapsellNativeBannerAdModel) h.a(context).c(str, str2);
        if (isAdWrapperInvalid(tapsellNativeBannerAdModel)) {
            return;
        }
        tapsellNativeBannerAdModel.getAdSuggestion().reportAdIsDoing();
    }

    private static void done(Context context, String str, String str2) {
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = (TapsellNativeBannerAdModel) h.a(context).c(str, str2);
        if (isAdWrapperInvalid(tapsellNativeBannerAdModel)) {
            return;
        }
        tapsellNativeBannerAdModel.getAdSuggestion().reportAdIsDone();
    }

    @Deprecated
    public static void getAd(Context context, String str, final AdRequestCallback adRequestCallback) {
        ir.tapsell.sdk.nativeads.a.f();
        if (ir.tapsell.sdk.b.f13164c) {
            h.a(context).d(new k.a().a(new TapsellAdRequestListener() { // from class: ir.tapsell.sdk.nativeads.TapsellNativeBannerManager.1
                @Override // ir.tapsell.sdk.TapsellAdRequestListener
                public void onAdAvailable(String str2) {
                    AdRequestCallback adRequestCallback2 = adRequestCallback;
                    if (adRequestCallback2 != null) {
                        adRequestCallback2.onResponse(new String[]{str2});
                    }
                }

                @Override // ir.tapsell.sdk.TapsellAdRequestListener
                public void onError(String str2) {
                    AdRequestCallback adRequestCallback2 = adRequestCallback;
                    if (adRequestCallback2 != null) {
                        adRequestCallback2.onFailed(str2);
                    }
                }
            }).e(str).b(AdTypeEnum.NATIVE_BANNER).d(SdkPlatformEnum.TAPSELL).g());
        } else {
            b6.b.p("Tapsell must be initialized before requesting ad");
            if (adRequestCallback != null) {
                adRequestCallback.onFailed("Tapsell must be initialized before requesting ad");
            }
        }
    }

    public static void getAd(Context context, String str, TapsellAdRequestListener tapsellAdRequestListener) {
        getAd(context, str, SdkPlatformEnum.TAPSELL, null, tapsellAdRequestListener);
    }

    private static void getAd(Context context, String str, SdkPlatformEnum sdkPlatformEnum, HashMap<String, String> map, TapsellAdRequestListener tapsellAdRequestListener) {
        if (!ir.tapsell.sdk.b.f13164c) {
            b6.b.p("Tapsell must be initialized before requesting ad");
            if (tapsellAdRequestListener != null) {
                tapsellAdRequestListener.onError("Tapsell must be initialized before requesting ad");
                return;
            }
            return;
        }
        if (ir.tapsell.sdk.utils.c.a().c(map)) {
            h.a(context).d(new k.a().a(tapsellAdRequestListener).e(str).b(AdTypeEnum.NATIVE_BANNER).d(sdkPlatformEnum).f(map).g());
        } else {
            b6.b.p("ExtraParams is not valid.");
            if (tapsellAdRequestListener != null) {
                tapsellAdRequestListener.onError("ExtraParams is not valid.");
            }
        }
    }

    public static void getAd(Context context, String str, HashMap<String, String> map, TapsellAdRequestListener tapsellAdRequestListener) {
        getAd(context, str, SdkPlatformEnum.TAPSELL, map, tapsellAdRequestListener);
    }

    public static void getAdTapsellPlus(Context context, String str, TapsellAdRequestListener tapsellAdRequestListener) {
        getAd(context, str, SdkPlatformEnum.TAPSELL_PLUS, null, tapsellAdRequestListener);
    }

    public static void getAdTapsellPlus(Context context, String str, HashMap<String, String> map, TapsellAdRequestListener tapsellAdRequestListener) {
        getAd(context, str, SdkPlatformEnum.TAPSELL_PLUS, map, tapsellAdRequestListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TapsellNativeBanner getNativeBannerObject(TapsellNativeBannerAdModel tapsellNativeBannerAdModel) {
        return new TapsellNativeBanner(tapsellNativeBannerAdModel.getAdSuggestion().getSuggestionId().toString(), tapsellNativeBannerAdModel.getAdSuggestion().getTitle(), tapsellNativeBannerAdModel.getAdSuggestion().getDescription(), tapsellNativeBannerAdModel.getAdSuggestion().getIconUrl(), ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getCallToActionText(), ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getPortraitStaticImageUrl(), ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getLandscapeStaticImageUrl());
    }

    public static TapsellNativeBanner getNativeBannerObjectForTapsell(Context context, String str, String str2) {
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = (TapsellNativeBannerAdModel) h.a(context).c(str, str2);
        if (isAdWrapperInvalid(tapsellNativeBannerAdModel)) {
            return null;
        }
        doing(context, str, str2);
        return getNativeBannerObject(tapsellNativeBannerAdModel);
    }

    public static TapsellNativeBanner getNativeBannerObjectForTapsellPlus(Context context, String str, String str2) {
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = (TapsellNativeBannerAdModel) h.a(context).c(str, str2);
        if (isAdWrapperInvalid(tapsellNativeBannerAdModel)) {
            return null;
        }
        return getNativeBannerObject(tapsellNativeBannerAdModel);
    }

    private static boolean isAdWrapperInvalid(TapsellNativeBannerAdModel tapsellNativeBannerAdModel) {
        return tapsellNativeBannerAdModel == null || tapsellNativeBannerAdModel.getAdSuggestion() == null;
    }

    public static void onRestoreInstanceState(Context context, String str, Bundle bundle) {
        h.a(context).e(str, bundle);
    }

    public static void onSaveInstanceState(Context context, String str, Bundle bundle) {
        h.a(context).i(str, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void openAd(Context context, String str, String str2) {
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = (TapsellNativeBannerAdModel) h.a(context).c(str, str2);
        if (isAdWrapperInvalid(tapsellNativeBannerAdModel)) {
            return;
        }
        i.c(context, ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getCallToActionUrl());
    }

    public static void recordTapsellPlusDoing(Context context, String str, String str2) {
        doing(context, str, str2);
    }
}
