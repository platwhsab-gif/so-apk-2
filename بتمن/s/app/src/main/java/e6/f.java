package e6;

import android.content.Context;
import android.os.Build;
import e6.k;
import ir.tapsell.sdk.CacheSize;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import ir.tapsell.sdk.models.suggestions.NativeBannerAdSuggestion;
import ir.tapsell.sdk.models.tapsellModel.TapsellNativeBannerAdModel;
import ir.tapsell.sdk.models.wrappers.NativeBannerCreativeWrapper;

/* loaded from: classes.dex */
public class f extends j<TapsellNativeBannerAdModel, NativeBannerAdSuggestion> implements e {

    class a implements i<NativeBannerAdSuggestion> {
        a() {
        }

        @Override // e6.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(NativeBannerAdSuggestion nativeBannerAdSuggestion) {
            f.this.s(nativeBannerAdSuggestion);
        }

        @Override // e6.i
        public void onFailed(String str) {
            f.this.o(str);
        }
    }

    public f(Context context, String str, CacheSize cacheSize) {
        super(context, str, cacheSize);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String q(TapsellNativeBannerAdModel tapsellNativeBannerAdModel) {
        String landscapeStaticImageUrl = ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getLandscapeStaticImageUrl();
        b6.b.l(true, this.f11377j, "use landscape image");
        if (landscapeStaticImageUrl != null) {
            return landscapeStaticImageUrl;
        }
        String portraitStaticImageUrl = ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getPortraitStaticImageUrl();
        b6.b.l(true, this.f11377j, "use portrait image");
        return portraitStaticImageUrl;
    }

    private String r(TapsellNativeBannerAdModel tapsellNativeBannerAdModel, boolean z8) {
        return z8 ? t(tapsellNativeBannerAdModel) : q(tapsellNativeBannerAdModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String t(TapsellNativeBannerAdModel tapsellNativeBannerAdModel) {
        String portraitStaticImageUrl = ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getPortraitStaticImageUrl();
        b6.b.l(true, this.f11377j, "use portrait image");
        if (portraitStaticImageUrl != null) {
            return portraitStaticImageUrl;
        }
        String landscapeStaticImageUrl = ((NativeBannerCreativeWrapper) tapsellNativeBannerAdModel.getAdSuggestion().getCreative()).getLandscapeStaticImageUrl();
        b6.b.l(true, this.f11377j, "use landscape image");
        return landscapeStaticImageUrl;
    }

    @Override // e6.e
    public void a() {
        n();
        j();
    }

    @Override // e6.j
    public void l(k kVar) {
        b6.b.t(false, this.f11377j, "request ad ...");
        if (kVar == null) {
            kVar = new k.a().e(this.f11369b).b(AdTypeEnum.NATIVE_BANNER).d(SdkPlatformEnum.TAPSELL).g();
        }
        e6.a.c(this.f11376i, kVar, new a());
    }

    public void s(NativeBannerAdSuggestion nativeBannerAdSuggestion) {
        b6.b.s(false, "successful ad request");
        this.f11375h.release();
        TapsellNativeBannerAdModel tapsellNativeBannerAdModel = new TapsellNativeBannerAdModel();
        tapsellNativeBannerAdModel.setAdSuggestion(nativeBannerAdSuggestion);
        h(tapsellNativeBannerAdModel);
        if (Build.VERSION.SDK_INT > 23) {
            a();
        } else {
            ir.tapsell.sdk.nativeads.a.b(this.f11376i, tapsellNativeBannerAdModel.getAdSuggestion().getIconUrl(), this);
            ir.tapsell.sdk.nativeads.a.b(this.f11376i, r(tapsellNativeBannerAdModel, false), this);
        }
    }
}
