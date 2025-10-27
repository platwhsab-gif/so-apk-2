package ir.tapsell.sdk.nativeads;

import ir.tapsell.sdk.NoProguard;

/* loaded from: classes.dex */
public class TapsellNativeVideoAdConfig implements NoProguard {
    private boolean autoStartVideo = true;
    private boolean fullscreenBtnEnabled = true;
    private boolean muteVideoBtnEnabled = true;
    private boolean muteVideo = false;

    public boolean isAutoStartVideo() {
        return this.autoStartVideo;
    }

    public boolean isFullscreenBtnEnabled() {
        return this.fullscreenBtnEnabled;
    }

    public boolean isMuteVideo() {
        return this.muteVideo;
    }

    public boolean isMuteVideoBtnEnabled() {
        return this.muteVideoBtnEnabled;
    }

    public void setAutoStartVideo(boolean z8) {
        this.autoStartVideo = z8;
    }

    public void setFullscreenBtnEnabled(boolean z8) {
        this.fullscreenBtnEnabled = z8;
    }

    public void setMuteVideo(boolean z8) {
        this.muteVideo = z8;
    }

    public void setMuteVideoBtnEnabled(boolean z8) {
        this.muteVideoBtnEnabled = z8;
    }
}
