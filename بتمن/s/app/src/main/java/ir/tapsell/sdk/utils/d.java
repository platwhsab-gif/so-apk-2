package ir.tapsell.sdk.utils;

import android.content.Context;
import ir.tapsell.sdk.models.suggestionList.SuggestionListNativeVideoResponseModel;
import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;

/* loaded from: classes.dex */
public class d {
    public static NativeVideoAdSuggestion a(Context context, SuggestionListNativeVideoResponseModel suggestionListNativeVideoResponseModel) {
        if (context == null || suggestionListNativeVideoResponseModel == null) {
            return null;
        }
        a.c(context, suggestionListNativeVideoResponseModel);
        if (suggestionListNativeVideoResponseModel.getSuggestions() == null || suggestionListNativeVideoResponseModel.getSuggestions().size() == 0) {
            return null;
        }
        return suggestionListNativeVideoResponseModel.getSuggestions().get(0);
    }
}
