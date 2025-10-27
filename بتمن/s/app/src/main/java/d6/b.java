package d6;

import android.content.Context;
import c6.c;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.CacheTypeEnum;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import ir.tapsell.sdk.models.StateEnum;
import ir.tapsell.sdk.models.requestModels.ApplicationsState;
import ir.tapsell.sdk.models.requestModels.IabInventoryModel;
import ir.tapsell.sdk.models.requestModels.RequestAdSuggestionJsonParams;
import ir.tapsell.sdk.models.requestModels.UpdateSuggestionJsonParams;
import ir.tapsell.sdk.models.responseModels.DefaultErrorModel;
import ir.tapsell.sdk.models.responseModels.LocationEuropean;
import ir.tapsell.sdk.models.responseModels.SdkConfigurationResponseModel;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorTypeEnum;
import ir.tapsell.sdk.models.suggestionList.SuggestionListDirectResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeBannerResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeVideoResponseModel;
import ir.tapsell.sdk.sentry.model.SentryEventPayload;
import ir.tapsell.sdk.utils.f;
import java.util.HashMap;
import java.util.UUID;
import y5.d;
import y5.i;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static c6.b<Void, DefaultErrorModel> f11189a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static c6.b<Void, DefaultErrorModel> f11190b = new C0100b();

    class a extends c6.b<Void, DefaultErrorModel> {
        a() {
        }

        @Override // c6.b
        public void d(x7.b<Void> bVar, Throwable th) {
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<Void> bVar, DefaultErrorModel defaultErrorModel) {
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<Void> bVar, Void r22) {
        }
    }

    /* renamed from: d6.b$b, reason: collision with other inner class name */
    class C0100b extends c6.b<Void, DefaultErrorModel> {
        C0100b() {
        }

        @Override // c6.b
        public void d(x7.b<Void> bVar, Throwable th) {
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<Void> bVar, DefaultErrorModel defaultErrorModel) {
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<Void> bVar, Void r22) {
        }
    }

    public static void a(Context context, String str, SdkErrorTypeEnum sdkErrorTypeEnum) {
        b6.b.t(false, "WebServices", "sendSdkErrorLog " + str);
        ((c6.a) c.a(c6.a.class)).g(i.a(context, str, sdkErrorTypeEnum)).r(f11189a);
    }

    public static void b(c6.b<LocationEuropean, DefaultErrorModel> bVar) {
        b6.b.t(false, "WebServices", "getSdkConfigurations");
        ((c6.a) c.a(c6.a.class)).a().r(bVar);
    }

    public static void c(ApplicationsState applicationsState, c6.b<Void, DefaultErrorModel> bVar) {
        b6.b.t(false, "WebServices", "sendAppList");
        ((c6.a) c.a(c6.a.class)).i(d.b(), applicationsState).r(bVar);
    }

    public static void d(IabInventoryModel iabInventoryModel, c6.b<Void, DefaultErrorModel> bVar) {
        ((c6.a) c.a(c6.a.class)).d(d.b(), iabInventoryModel).r(bVar);
    }

    public static void e(SentryEventPayload sentryEventPayload, String str, String str2) {
        b6.b.t(false, "WebServices", "sendSentryMessage");
        ((c6.a) c.a(c6.a.class)).e(str, str2, sentryEventPayload).r(f11189a);
    }

    public static void f(String str) {
        b6.b.t(false, "WebServices", "callUrl");
        ((c6.a) c.a(c6.a.class)).j(str).r(f11189a);
    }

    public static void g(String str, c6.b<SdkConfigurationResponseModel, DefaultErrorModel> bVar) {
        b6.b.t(false, "WebServices", "getSdkConfigurations");
        ((c6.a) c.a(c6.a.class)).b(str).r(bVar);
    }

    public static void h(String str, CacheTypeEnum cacheTypeEnum, SdkPlatformEnum sdkPlatformEnum, HashMap<String, String> map, c6.b<SuggestionListDirectResponseModel, DefaultErrorModel> bVar) {
        b6.b.t(false, "WebServices", "getAllSuggestions");
        ((c6.a) c.a(c6.a.class)).f(d.b(), sdkPlatformEnum.name(), new RequestAdSuggestionJsonParams(str, cacheTypeEnum, f.a().f(), map)).r(bVar);
    }

    public static void i(String str, SdkPlatformEnum sdkPlatformEnum, HashMap<String, String> map, c6.b<SuggestionListNativeBannerResponseModel, DefaultErrorModel> bVar) {
        b6.b.t(false, "WebServices", "getNativeBannerSuggestions");
        ((c6.a) c.a(c6.a.class)).c(d.b(), sdkPlatformEnum.name(), new RequestAdSuggestionJsonParams(str, CacheTypeEnum.STREAMED, f.a().f(), map)).r(bVar);
    }

    public static void j(String str, HashMap<String, String> map, c6.b<SuggestionListNativeVideoResponseModel, DefaultErrorModel> bVar) {
        b6.b.t(false, "WebServices", "getNativeVideoSuggestions");
        ((c6.a) c.a(c6.a.class)).l(d.b(), new RequestAdSuggestionJsonParams(str, CacheTypeEnum.STREAMED, f.a().f(), map)).r(bVar);
    }

    public static void k(UUID uuid, StateEnum stateEnum, AdTypeEnum adTypeEnum) {
        b6.b.t(false, "WebServices", "updateSuggestionState");
        ((c6.a) c.a(c6.a.class)).k(uuid.toString(), d.b(), new UpdateSuggestionJsonParams(uuid, stateEnum, adTypeEnum)).r(f11189a);
    }
}
