package e6;

import android.content.Context;
import ir.tapsell.sdk.models.CacheTypeEnum;
import ir.tapsell.sdk.models.suggestionList.SuggestionListDirectResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeBannerResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListResponseModel;
import ir.tapsell.sdk.models.suggestions.BaseAdSuggestion;
import ir.tapsell.sdk.models.suggestions.DirectAdSuggestion;
import ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper;

/* loaded from: classes.dex */
public class a {

    /* renamed from: e6.a$a, reason: collision with other inner class name */
    class C0107a implements e6.b<SuggestionListDirectResponseModel> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11354a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f11355b;

        C0107a(Context context, i iVar) {
            this.f11354a = context;
            this.f11355b = iVar;
        }

        @Override // e6.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SuggestionListDirectResponseModel suggestionListDirectResponseModel) {
            a.d(this.f11354a, suggestionListDirectResponseModel, true, this.f11355b);
        }

        @Override // e6.b
        public void onFailed(String str) {
            this.f11355b.onFailed(str);
        }
    }

    class b implements e6.b<SuggestionListNativeBannerResponseModel> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11356a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f11357b;

        b(Context context, i iVar) {
            this.f11356a = context;
            this.f11357b = iVar;
        }

        @Override // e6.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SuggestionListNativeBannerResponseModel suggestionListNativeBannerResponseModel) {
            a.d(this.f11356a, suggestionListNativeBannerResponseModel, false, this.f11357b);
        }

        @Override // e6.b
        public void onFailed(String str) {
            this.f11357b.onFailed(str);
        }
    }

    public static void a(Context context, k kVar, i iVar) {
        b6.b.t(false, "AdManager", "request direct ad ...");
        g.b(kVar, new C0107a(context, iVar));
    }

    protected static void c(Context context, k kVar, i iVar) {
        b6.b.t(false, "AdManager", "request native banner ad ...");
        g.d(kVar, new b(context, iVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Context context, SuggestionListResponseModel suggestionListResponseModel, boolean z8, i iVar) {
        String str;
        if (suggestionListResponseModel != null) {
            if (suggestionListResponseModel.getTapsellUserId() != null) {
                ir.tapsell.sdk.c.G().y(suggestionListResponseModel.getTapsellUserId().toString(), context);
            }
            BaseAdSuggestion baseAdSuggestionA = ir.tapsell.sdk.utils.a.a(context, suggestionListResponseModel);
            if (z8) {
                if (suggestionListResponseModel.getServerSuggestedCacheType() == null || suggestionListResponseModel.getServerSuggestedCacheType() == CacheTypeEnum.UNKNOWN) {
                    str = "This ad is not supported";
                } else if (suggestionListResponseModel.getServerSuggestedCacheType() == CacheTypeEnum.CACHED) {
                    g6.f.b(context).p(((DirectCreativeWrapper) ((DirectAdSuggestion) baseAdSuggestionA).getCreative()).getCtaUrl());
                }
            }
            if (suggestionListResponseModel.getSelectDirectAdRandomly() != null && suggestionListResponseModel.getSelectDirectAdRandomly().booleanValue()) {
                ir.tapsell.sdk.utils.a.b(suggestionListResponseModel);
            }
            if (baseAdSuggestionA == null) {
                iVar.onFailed("Ad UnAvailable");
                return;
            } else {
                baseAdSuggestionA.reportAdIsFilled();
                iVar.a(baseAdSuggestionA);
                return;
            }
        }
        str = "No AD";
        iVar.onFailed(str);
    }
}
