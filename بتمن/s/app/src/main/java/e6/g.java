package e6;

import ir.tapsell.sdk.models.responseModels.DefaultErrorModel;
import ir.tapsell.sdk.models.responseModels.LocationEuropean;
import ir.tapsell.sdk.models.suggestionList.SuggestionListDirectResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeBannerResponseModel;

/* loaded from: classes.dex */
public class g {

    class a extends c6.b<SuggestionListNativeBannerResponseModel, DefaultErrorModel> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e6.b f11362b;

        a(e6.b bVar) {
            this.f11362b = bVar;
        }

        @Override // c6.b
        public void d(x7.b<SuggestionListNativeBannerResponseModel> bVar, Throwable th) {
            this.f11362b.onFailed(th.getMessage());
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<SuggestionListNativeBannerResponseModel> bVar, DefaultErrorModel defaultErrorModel) {
            this.f11362b.onFailed(defaultErrorModel.getMessage());
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<SuggestionListNativeBannerResponseModel> bVar, SuggestionListNativeBannerResponseModel suggestionListNativeBannerResponseModel) {
            this.f11362b.a(suggestionListNativeBannerResponseModel);
        }
    }

    class b extends c6.b<SuggestionListDirectResponseModel, DefaultErrorModel> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e6.b f11363b;

        b(e6.b bVar) {
            this.f11363b = bVar;
        }

        @Override // c6.b
        public void d(x7.b<SuggestionListDirectResponseModel> bVar, Throwable th) {
            this.f11363b.onFailed(th.getMessage());
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<SuggestionListDirectResponseModel> bVar, DefaultErrorModel defaultErrorModel) {
            this.f11363b.onFailed(defaultErrorModel.getMessage());
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<SuggestionListDirectResponseModel> bVar, SuggestionListDirectResponseModel suggestionListDirectResponseModel) {
            this.f11363b.a(suggestionListDirectResponseModel);
        }
    }

    class c extends c6.b<LocationEuropean, DefaultErrorModel> {
        c() {
        }

        @Override // c6.b
        public void d(x7.b<LocationEuropean> bVar, Throwable th) {
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<LocationEuropean> bVar, DefaultErrorModel defaultErrorModel) {
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<LocationEuropean> bVar, LocationEuropean locationEuropean) {
            g.e(locationEuropean);
        }
    }

    public static void a() {
        d6.b.b(new c());
    }

    public static void b(k kVar, e6.b bVar) {
        d6.b.h(kVar.f(), kVar.c(), kVar.e(), kVar.d(), new b(bVar));
    }

    public static void d(k kVar, e6.b bVar) {
        d6.b.i(kVar.f(), kVar.e(), kVar.d(), new a(bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(LocationEuropean locationEuropean) {
        ir.tapsell.sdk.c cVarG;
        String str;
        if (locationEuropean.result) {
            cVarG = ir.tapsell.sdk.c.G();
            str = "GDPR_EU";
        } else {
            cVarG = ir.tapsell.sdk.c.G();
            str = "GDPR_OUTSIDE_EU";
        }
        cVarG.x(str);
        y5.b.I().k();
    }
}
