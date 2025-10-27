package ir.tapsell.sdk.utils;

import android.content.Context;
import ir.tapsell.sdk.models.suggestionList.SuggestionListResponseModel;
import ir.tapsell.sdk.models.suggestions.BaseAdSuggestion;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: classes.dex */
public class a {
    public static <E extends SuggestionListResponseModel> BaseAdSuggestion a(Context context, E e8) {
        if (context == null || e8 == null) {
            return null;
        }
        c(context, e8);
        if (e8.getSuggestions() == null || e8.getSuggestions().size() == 0) {
            return null;
        }
        return (BaseAdSuggestion) e8.getSuggestions().get(0);
    }

    public static void b(SuggestionListResponseModel suggestionListResponseModel) {
        Collections.shuffle(suggestionListResponseModel.getSuggestions(), new Random(new Date().getTime()));
    }

    public static <T extends BaseAdSuggestion> void c(Context context, SuggestionListResponseModel<T> suggestionListResponseModel) {
        List<T> suggestions = suggestionListResponseModel.getSuggestions();
        if (suggestions == null || suggestions.size() <= 0) {
            return;
        }
        Iterator<T> it = suggestions.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (!next.isValidForThisUser(context)) {
                it.remove();
            }
            if (next.getCreative() == null || !next.getCreative().isValid()) {
                it.remove();
            }
        }
    }
}
