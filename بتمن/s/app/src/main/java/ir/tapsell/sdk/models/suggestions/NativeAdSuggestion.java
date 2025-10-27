package ir.tapsell.sdk.models.suggestions;

import d6.b;
import ir.tapsell.sdk.models.creatives.NativeBaseCreativeModel;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class NativeAdSuggestion<T extends NativeBaseCreativeModel> extends BaseAdSuggestion<T> {
    private void reportClick() {
        Iterator<String> it = getCreative().getThirdPartyTrackingUrls().iterator();
        while (it.hasNext()) {
            b.f(it.next());
        }
    }

    private void reportDoing() {
        Iterator<String> it = getCreative().getDoingTrackers().iterator();
        while (it.hasNext()) {
            b.f(it.next());
        }
    }

    private void reportDone() {
        Iterator<String> it = getCreative().getDoneTrackers().iterator();
        while (it.hasNext()) {
            b.f(it.next());
        }
    }

    public boolean isAppInstallation() {
        return (getCreative() == null || getCreative().getRate() == null) ? false : true;
    }

    public void reportAdIsClick() {
        if (isClickReported()) {
            return;
        }
        setClickIsReported(true);
        if (getCreative() == null || getCreative().getThirdPartyTrackingUrls() == null) {
            return;
        }
        reportClick();
    }

    @Override // ir.tapsell.sdk.models.suggestions.BaseAdSuggestion
    public void reportAdIsDoing() {
        if (getCreative() == null || getSuggestionId() == null || getCreative().getDoingTrackers() == null || getCreative().getDoingTrackers().size() == 0) {
            super.reportAdIsDoing();
        } else {
            if (isDoingReported()) {
                return;
            }
            setDoingIsReported(true);
            reportDoing();
        }
    }

    @Override // ir.tapsell.sdk.models.suggestions.BaseAdSuggestion
    public void reportAdIsDone() {
        if (getCreative() == null || getSuggestionId() == null || getCreative().getDoneTrackers() == null || getCreative().getDoneTrackers().size() == 0) {
            super.reportAdIsDone();
        } else {
            if (isDoneReported()) {
                return;
            }
            setDoneIsReported(true);
            reportDone();
        }
    }
}
