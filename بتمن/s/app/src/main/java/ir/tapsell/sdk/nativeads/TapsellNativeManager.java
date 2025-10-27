package ir.tapsell.sdk.nativeads;

import android.content.Context;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.models.responseModels.DefaultErrorModel;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeVideoResponseModel;
import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TapsellNativeManager implements NoProguard {

    class a extends c6.b<SuggestionListNativeVideoResponseModel, DefaultErrorModel> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f13319b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ TapsellNativeVideoAdRequestListener f13320c;

        a(Context context, TapsellNativeVideoAdRequestListener tapsellNativeVideoAdRequestListener) {
            this.f13319b = context;
            this.f13320c = tapsellNativeVideoAdRequestListener;
        }

        @Override // c6.b
        public void d(x7.b<SuggestionListNativeVideoResponseModel> bVar, Throwable th) {
            this.f13320c.onError(th.getMessage());
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<SuggestionListNativeVideoResponseModel> bVar, DefaultErrorModel defaultErrorModel) {
            this.f13320c.onError(defaultErrorModel.getMessage());
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<SuggestionListNativeVideoResponseModel> bVar, SuggestionListNativeVideoResponseModel suggestionListNativeVideoResponseModel) {
            if (suggestionListNativeVideoResponseModel != null && suggestionListNativeVideoResponseModel.getSelectDirectAdRandomly() != null && suggestionListNativeVideoResponseModel.getSelectDirectAdRandomly().booleanValue()) {
                ir.tapsell.sdk.utils.a.b(suggestionListNativeVideoResponseModel);
            }
            if (suggestionListNativeVideoResponseModel != null && suggestionListNativeVideoResponseModel.getTapsellUserId() != null) {
                ir.tapsell.sdk.c.G().y(suggestionListNativeVideoResponseModel.getTapsellUserId().toString(), this.f13319b);
            }
            NativeVideoAdSuggestion nativeVideoAdSuggestionA = ir.tapsell.sdk.utils.d.a(this.f13319b, suggestionListNativeVideoResponseModel);
            if (nativeVideoAdSuggestionA == null) {
                this.f13320c.onNoAdAvailable();
            } else {
                this.f13320c.onAdAvailable(nativeVideoAdSuggestionA);
            }
        }
    }

    public static void getNativeVideoAd(Context context, String str, HashMap<String, String> map, TapsellNativeVideoAdRequestListener tapsellNativeVideoAdRequestListener) {
        if (context == null) {
            throw new IllegalArgumentException("Context for loading native video ad is null.");
        }
        if (tapsellNativeVideoAdRequestListener == null) {
            throw new IllegalArgumentException("Request listener for loading native video ad is null.");
        }
        getNativeVideoAdWithPermissions(context, str, map, tapsellNativeVideoAdRequestListener);
    }

    public static void getNativeVideoAdWithPermissions(Context context, String str, HashMap<String, String> map, TapsellNativeVideoAdRequestListener tapsellNativeVideoAdRequestListener) {
        if (context == null) {
            b6.b.p("null context");
            if (tapsellNativeVideoAdRequestListener != null) {
                tapsellNativeVideoAdRequestListener.onError("null context");
                return;
            }
            return;
        }
        if (ir.tapsell.sdk.utils.c.a().c(map)) {
            d6.b.j(str, map, new a(context, tapsellNativeVideoAdRequestListener));
            return;
        }
        b6.b.p("ExtraParams is not valid.");
        if (tapsellNativeVideoAdRequestListener != null) {
            tapsellNativeVideoAdRequestListener.onError("ExtraParams is not valid.");
        }
    }
}
