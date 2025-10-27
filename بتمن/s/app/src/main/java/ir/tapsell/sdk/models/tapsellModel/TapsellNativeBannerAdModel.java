package ir.tapsell.sdk.models.tapsellModel;

import ir.tapsell.sdk.models.suggestions.NativeBannerAdSuggestion;

/* loaded from: classes.dex */
public class TapsellNativeBannerAdModel extends TapsellAdModel<NativeBannerAdSuggestion> {
    private NativeBannerAdSuggestion adSuggestion;
    private boolean isTotalTimeCountdownStarted;
    private long totalTimeOnScreen;

    public TapsellNativeBannerAdModel() {
        this.isTotalTimeCountdownStarted = false;
        this.totalTimeOnScreen = 0L;
        this.totalTimeOnScreen = 0L;
        this.isTotalTimeCountdownStarted = false;
    }

    @Override // ir.tapsell.sdk.models.tapsellModel.TapsellAdModel
    public NativeBannerAdSuggestion getAdSuggestion() {
        return this.adSuggestion;
    }

    public long getTotalTimeOnScreen() {
        return this.totalTimeOnScreen;
    }

    public boolean isTotalTimeCountdownStarted() {
        return this.isTotalTimeCountdownStarted;
    }

    @Override // ir.tapsell.sdk.models.tapsellModel.TapsellAdModel
    public void setAdSuggestion(NativeBannerAdSuggestion nativeBannerAdSuggestion) {
        this.adSuggestion = nativeBannerAdSuggestion;
    }

    public void setTotalTimeCountdownStarted(boolean z8) {
        this.isTotalTimeCountdownStarted = z8;
    }

    public void setTotalTimeOnScreen(long j8) {
        this.totalTimeOnScreen = j8;
    }
}
