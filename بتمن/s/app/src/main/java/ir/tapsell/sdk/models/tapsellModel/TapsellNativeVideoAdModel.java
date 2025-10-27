package ir.tapsell.sdk.models.tapsellModel;

import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;

/* loaded from: classes.dex */
public class TapsellNativeVideoAdModel extends TapsellAdModel<NativeVideoAdSuggestion> {
    private NativeVideoAdSuggestion adSuggestion;
    private boolean paused = false;
    private boolean videoStarted = false;
    private boolean autoStartVideo = false;
    private boolean fullScreenBtnEnabled = true;
    private boolean muteVideoBtnEnabled = true;
    private boolean muteVideo = false;
    private boolean shownOnce = false;
    private Integer videoDuration = null;
    private int currentPercentage = 0;

    @Override // ir.tapsell.sdk.models.tapsellModel.TapsellAdModel
    public NativeVideoAdSuggestion getAdSuggestion() {
        return this.adSuggestion;
    }

    public int getCurrentPercentage() {
        return this.currentPercentage;
    }

    public Integer getVideoDuration() {
        return this.videoDuration;
    }

    public boolean isAutoStartVideo() {
        return this.autoStartVideo;
    }

    public boolean isFullScreenBtnEnabled() {
        return this.fullScreenBtnEnabled;
    }

    public boolean isMuteVideo() {
        return this.muteVideo;
    }

    public boolean isMuteVideoBtnEnabled() {
        return this.muteVideoBtnEnabled;
    }

    public boolean isPaused() {
        return this.paused;
    }

    public boolean isShownOnce() {
        return this.shownOnce;
    }

    public boolean isVideoStarted() {
        return this.videoStarted;
    }

    @Override // ir.tapsell.sdk.models.tapsellModel.TapsellAdModel
    public void setAdSuggestion(NativeVideoAdSuggestion nativeVideoAdSuggestion) {
        this.adSuggestion = nativeVideoAdSuggestion;
    }

    public void setAutoStartVideo(boolean z8) {
        this.autoStartVideo = z8;
    }

    public void setCurrentPercentage(int i8) {
        this.currentPercentage = i8;
    }

    public void setFullScreenBtnEnabled(boolean z8) {
        this.fullScreenBtnEnabled = z8;
    }

    public void setMuteVideo(boolean z8) {
        this.muteVideo = z8;
    }

    public void setMuteVideoBtnEnabled(boolean z8) {
        this.muteVideoBtnEnabled = z8;
    }

    public void setPaused(boolean z8) {
        this.paused = z8;
    }

    public void setShownOnce(boolean z8) {
        this.shownOnce = z8;
    }

    public void setVideoDuration(Integer num) {
        this.videoDuration = num;
    }

    public void setVideoStarted(boolean z8) {
        this.videoStarted = z8;
    }
}
