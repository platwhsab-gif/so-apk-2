package c6;

import ir.tapsell.sdk.models.requestModels.ApplicationsState;
import ir.tapsell.sdk.models.requestModels.IabInventoryModel;
import ir.tapsell.sdk.models.requestModels.RequestAdSuggestionJsonParams;
import ir.tapsell.sdk.models.requestModels.UpdateSuggestionJsonParams;
import ir.tapsell.sdk.models.responseModels.LocationEuropean;
import ir.tapsell.sdk.models.responseModels.SdkConfigurationResponseModel;
import ir.tapsell.sdk.models.responseModels.TokenModel;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorLogModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListDirectResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeBannerResponseModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeVideoResponseModel;
import ir.tapsell.sdk.sentry.model.SentryEventPayload;
import java.util.Map;
import z7.f;
import z7.i;
import z7.j;
import z7.o;
import z7.s;
import z7.t;
import z7.y;

/* loaded from: classes.dex */
public interface a {
    @f("location/european")
    x7.b<LocationEuropean> a();

    @f("sdks/config")
    x7.b<SdkConfigurationResponseModel> b(@t("secretKey") String str);

    @o("native/banner")
    x7.b<SuggestionListNativeBannerResponseModel> c(@j Map<String, String> map, @i("sdk-platform") String str, @z7.a RequestAdSuggestionJsonParams requestAdSuggestionJsonParams);

    @o("user-data/up-v2")
    x7.b<Void> d(@j Map<String, String> map, @z7.a IabInventoryModel iabInventoryModel);

    @o
    x7.b<Void> e(@y String str, @i("X-Sentry-Auth") String str2, @z7.a SentryEventPayload sentryEventPayload);

    @o("suggestions/")
    x7.b<SuggestionListDirectResponseModel> f(@j Map<String, String> map, @i("sdk-platform") String str, @z7.a RequestAdSuggestionJsonParams requestAdSuggestionJsonParams);

    @o("sdk-error-log/")
    x7.b<Void> g(@z7.a SdkErrorLogModel sdkErrorLogModel);

    @f("token/")
    x7.b<TokenModel> h(@i("developer-key") String str);

    @o("user-data")
    x7.b<Void> i(@j Map<String, String> map, @z7.a ApplicationsState applicationsState);

    @f
    x7.b<Void> j(@y String str);

    @o("suggestions/{suggestionsId}/status/")
    x7.b<Void> k(@s("suggestionsId") String str, @j Map<String, String> map, @z7.a UpdateSuggestionJsonParams updateSuggestionJsonParams);

    @o("native/video")
    x7.b<SuggestionListNativeVideoResponseModel> l(@j Map<String, String> map, @z7.a RequestAdSuggestionJsonParams requestAdSuggestionJsonParams);
}
