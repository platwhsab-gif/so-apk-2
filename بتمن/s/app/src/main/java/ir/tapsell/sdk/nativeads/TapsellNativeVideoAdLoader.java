package ir.tapsell.sdk.nativeads;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;
import ir.tapsell.sdk.models.tapsellModel.TapsellNativeVideoAdModel;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TapsellNativeVideoAdLoader implements NoProguard {
    private static final String TAG = "TapsellNativeVideoAdLoader";
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private final int appInstallationViewTemplate;
    private final int contentViewTemplate;
    private final Context context;
    private final TapsellNativeVideoIconSet iconSet;
    private final LayoutInflater inflater;
    private final TapsellNativeVideoAd videoAd;
    private final b viewIds;

    public static class Builder implements NoProguard {
        private int appInstallationViewTemplate;
        private TapsellNativeVideoAdConfig config;
        private int contentViewTemplate;
        private TapsellNativeVideoIconSet iconSet;
        private int titleId = R.id.tapsell_nativead_title;
        private int descriptionId = R.id.tapsell_nativead_description;
        private int videoId = R.id.tapsell_nativead_video;
        private int logoId = R.id.tapsell_nativead_logo;
        private int ctaId = R.id.tapsell_nativead_cta;
        private int sponsoredId = R.id.tapsell_nativead_sponsored;
        private int ratingId = R.id.tapsell_nativead_rating;
        private int clickableId = 0;
        private boolean autoStartVideo = true;
        private boolean fullscreenBtnEnabled = true;
        private boolean muteVideoBtnEnabled = true;
        private boolean muteVideo = false;

        /* JADX INFO: Access modifiers changed from: private */
        public void fillAd(Context context, TapsellNativeVideoAdModel tapsellNativeVideoAdModel, TapsellNativeVideoAdLoadListener tapsellNativeVideoAdLoadListener) {
            create(context, tapsellNativeVideoAdModel).loadAd(tapsellNativeVideoAdLoadListener);
        }

        public TapsellNativeVideoAdLoader create(Context context, TapsellNativeVideoAdModel tapsellNativeVideoAdModel) {
            b bVar = new b();
            bVar.f13337d = this.logoId;
            bVar.f13336c = this.videoId;
            bVar.f13334a = this.titleId;
            bVar.f13335b = this.descriptionId;
            bVar.f13338e = this.ctaId;
            bVar.f13340g = this.sponsoredId;
            bVar.f13339f = this.ratingId;
            bVar.f13341h = this.clickableId;
            if (this.config == null) {
                TapsellNativeVideoAdConfig tapsellNativeVideoAdConfig = new TapsellNativeVideoAdConfig();
                this.config = tapsellNativeVideoAdConfig;
                tapsellNativeVideoAdConfig.setAutoStartVideo(this.autoStartVideo);
                this.config.setFullscreenBtnEnabled(this.fullscreenBtnEnabled);
                this.config.setMuteVideoBtnEnabled(this.muteVideoBtnEnabled);
                this.config.setMuteVideo(this.muteVideo);
            }
            tapsellNativeVideoAdModel.setAutoStartVideo(this.config.isAutoStartVideo());
            tapsellNativeVideoAdModel.setFullScreenBtnEnabled(this.config.isFullscreenBtnEnabled());
            tapsellNativeVideoAdModel.setMuteVideoBtnEnabled(this.config.isMuteVideoBtnEnabled());
            tapsellNativeVideoAdModel.setMuteVideo(this.config.isMuteVideo());
            return new TapsellNativeVideoAdLoader(context, tapsellNativeVideoAdModel, this.contentViewTemplate, this.appInstallationViewTemplate, bVar, this.iconSet);
        }

        public void loadAd(Context context, String str, TapsellNativeVideoAdLoadListener tapsellNativeVideoAdLoadListener) {
            ir.tapsell.sdk.nativeads.a.f();
            loadAd(context, str, null, tapsellNativeVideoAdLoadListener);
        }

        public void loadAd(final Context context, String str, HashMap<String, String> map, final TapsellNativeVideoAdLoadListener tapsellNativeVideoAdLoadListener) {
            if (this.config == null) {
                TapsellNativeVideoAdConfig tapsellNativeVideoAdConfig = new TapsellNativeVideoAdConfig();
                this.config = tapsellNativeVideoAdConfig;
                tapsellNativeVideoAdConfig.setAutoStartVideo(this.autoStartVideo);
                this.config.setFullscreenBtnEnabled(this.fullscreenBtnEnabled);
                this.config.setMuteVideoBtnEnabled(this.muteVideoBtnEnabled);
                this.config.setMuteVideo(this.muteVideo);
            }
            if (ir.tapsell.sdk.b.f13164c) {
                TapsellNativeManager.getNativeVideoAd(context, str, map, new TapsellNativeVideoAdRequestListener() { // from class: ir.tapsell.sdk.nativeads.TapsellNativeVideoAdLoader.Builder.1

                    /* renamed from: ir.tapsell.sdk.nativeads.TapsellNativeVideoAdLoader$Builder$1$a */
                    class a implements Runnable {

                        /* renamed from: g, reason: collision with root package name */
                        final /* synthetic */ String f13328g;

                        a(String str) {
                            this.f13328g = str;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            tapsellNativeVideoAdLoadListener.onError(this.f13328g);
                        }
                    }

                    /* renamed from: ir.tapsell.sdk.nativeads.TapsellNativeVideoAdLoader$Builder$1$b */
                    class b implements Runnable {
                        b() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            tapsellNativeVideoAdLoadListener.onNoAdAvailable();
                        }
                    }

                    /* renamed from: ir.tapsell.sdk.nativeads.TapsellNativeVideoAdLoader$Builder$1$c */
                    class c implements Runnable {
                        c() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            tapsellNativeVideoAdLoadListener.onNoNetwork();
                        }
                    }

                    @Override // ir.tapsell.sdk.nativeads.TapsellNativeVideoAdRequestListener
                    public void onAdAvailable(NativeVideoAdSuggestion nativeVideoAdSuggestion) {
                        TapsellNativeVideoAdModel tapsellNativeVideoAdModel = new TapsellNativeVideoAdModel();
                        tapsellNativeVideoAdModel.setAdSuggestion(nativeVideoAdSuggestion);
                        Builder.this.fillAd(context, tapsellNativeVideoAdModel, tapsellNativeVideoAdLoadListener);
                    }

                    @Override // ir.tapsell.sdk.nativeads.TapsellNativeVideoAdRequestListener
                    public void onError(String str2) {
                        x5.c.b(new a(str2));
                    }

                    @Override // ir.tapsell.sdk.nativeads.TapsellNativeVideoAdRequestListener
                    public void onNoAdAvailable() {
                        x5.c.b(new b());
                    }

                    @Override // ir.tapsell.sdk.nativeads.TapsellNativeVideoAdRequestListener
                    public void onNoNetwork() {
                        x5.c.b(new c());
                    }
                });
                return;
            }
            b6.b.p("Tapsell must be initialized before requesting ad");
            if (tapsellNativeVideoAdLoadListener != null) {
                tapsellNativeVideoAdLoadListener.onError("Tapsell must be initialized before requesting ad");
            }
        }

        public Builder setAppInstallationViewTemplate(int i8) {
            this.appInstallationViewTemplate = i8;
            return this;
        }

        public Builder setAutoStartVideoOnScreenEnabled(boolean z8) {
            this.autoStartVideo = z8;
            return this;
        }

        public Builder setCTAButtonId(int i8) {
            this.ctaId = i8;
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

        public Builder setFullscreenBtnEnabled(boolean z8) {
            this.fullscreenBtnEnabled = z8;
            return this;
        }

        public Builder setIconSet(TapsellNativeVideoIconSet tapsellNativeVideoIconSet) {
            this.iconSet = tapsellNativeVideoIconSet;
            return this;
        }

        public Builder setLogoId(Integer num) {
            this.logoId = num.intValue();
            return this;
        }

        public Builder setMuteVideo(boolean z8) {
            this.muteVideo = z8;
            return this;
        }

        public Builder setMuteVideoBtnEnabled(boolean z8) {
            this.muteVideoBtnEnabled = z8;
            return this;
        }

        public Builder setNativeVideoAdConfig(TapsellNativeVideoAdConfig tapsellNativeVideoAdConfig) {
            this.config = tapsellNativeVideoAdConfig;
            return this;
        }

        public Builder setRatingId(int i8) {
            this.ratingId = i8;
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

        public Builder setVideoId(int i8) {
            this.videoId = i8;
            return this;
        }

        public Builder setVideoViewConfig(TapsellNativeVideoAdConfig tapsellNativeVideoAdConfig) {
            this.config = tapsellNativeVideoAdConfig;
            return this;
        }
    }

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ TapsellNativeVideoAdLoadListener f13332g;

        a(TapsellNativeVideoAdLoadListener tapsellNativeVideoAdLoadListener) {
            this.f13332g = tapsellNativeVideoAdLoadListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            TapsellNativeVideoAdLoader.this.videoAd.createView(TapsellNativeVideoAdLoader.this.inflater, TapsellNativeVideoAdLoader.this.contentViewTemplate, TapsellNativeVideoAdLoader.this.appInstallationViewTemplate);
            TapsellNativeVideoAdLoadListener tapsellNativeVideoAdLoadListener = this.f13332g;
            if (tapsellNativeVideoAdLoadListener != null) {
                tapsellNativeVideoAdLoadListener.onRequestFilled(TapsellNativeVideoAdLoader.this.videoAd);
            }
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        int f13334a;

        /* renamed from: b, reason: collision with root package name */
        int f13335b;

        /* renamed from: c, reason: collision with root package name */
        int f13336c;

        /* renamed from: d, reason: collision with root package name */
        int f13337d;

        /* renamed from: e, reason: collision with root package name */
        int f13338e;

        /* renamed from: f, reason: collision with root package name */
        int f13339f;

        /* renamed from: g, reason: collision with root package name */
        int f13340g;

        /* renamed from: h, reason: collision with root package name */
        int f13341h;

        b() {
        }

        static b b(Bundle bundle) {
            b bVar = new b();
            bVar.f13334a = bundle.getInt("titleId", 0);
            bVar.f13335b = bundle.getInt("descriptionId", 0);
            bVar.f13336c = bundle.getInt("bannerId", 0);
            bVar.f13337d = bundle.getInt("logoId", 0);
            bVar.f13338e = bundle.getInt("ctaButtonId", 0);
            bVar.f13339f = bundle.getInt("rateBarId", 0);
            bVar.f13340g = bundle.getInt("sponsoredId", 0);
            bVar.f13341h = bundle.getInt("clickableId", 0);
            return bVar;
        }

        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putInt("titleId", this.f13334a);
            bundle.putInt("descriptionId", this.f13335b);
            bundle.putInt("videoId", this.f13336c);
            bundle.putInt("logoId", this.f13337d);
            bundle.putInt("ctaId", this.f13338e);
            bundle.putInt("ratingId", this.f13339f);
            bundle.putInt("sponsoredId", this.f13340g);
            bundle.putInt("clickableId", this.f13341h);
            return bundle;
        }
    }

    public TapsellNativeVideoAdLoader(Context context, TapsellNativeVideoAdModel tapsellNativeVideoAdModel, int i8, int i9, b bVar, TapsellNativeVideoIconSet tapsellNativeVideoIconSet) {
        if (bVar == null) {
            throw new IllegalArgumentException("Null ids passed for native video ad.");
        }
        if (bVar.f13334a == 0) {
            throw new IllegalArgumentException("Invalid id was passed for title in native video ad.");
        }
        if (bVar.f13340g == 0) {
            throw new IllegalArgumentException("Invalid id was passed for sponsored label in native video ad.");
        }
        this.iconSet = tapsellNativeVideoIconSet;
        this.videoAd = new TapsellNativeVideoAd(context, tapsellNativeVideoAdModel, bVar, tapsellNativeVideoIconSet);
        this.context = context;
        this.viewIds = bVar;
        this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.contentViewTemplate = i8;
        this.appInstallationViewTemplate = i9;
    }

    public void loadAd(TapsellNativeVideoAdLoadListener tapsellNativeVideoAdLoadListener) {
        TapsellNativeVideoAd tapsellNativeVideoAd = this.videoAd;
        if (tapsellNativeVideoAd != null && tapsellNativeVideoAd.getAdWrapper() != null && this.videoAd.getAdWrapper().getAdSuggestion() != null) {
            this.videoAd.getAdWrapper().getAdSuggestion().reportAdIsFilled();
        }
        if (this.contentViewTemplate == 0) {
            throw new IllegalArgumentException("Invalid template passed for loading native banner ad.");
        }
        TapsellNativeVideoAd tapsellNativeVideoAd2 = this.videoAd;
        if (tapsellNativeVideoAd2 == null || tapsellNativeVideoAd2.getAdWrapper() == null || this.videoAd.getAdWrapper().getAdSuggestion() == null) {
            throw new IllegalArgumentException("Null ad passed to show as native banner.");
        }
        handler.post(new a(tapsellNativeVideoAdLoadListener));
    }
}
