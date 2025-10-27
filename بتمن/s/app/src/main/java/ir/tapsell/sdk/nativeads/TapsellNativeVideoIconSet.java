package ir.tapsell.sdk.nativeads;

import ir.tapsell.sdk.NoProguard;

/* loaded from: classes.dex */
public class TapsellNativeVideoIconSet implements NoProguard {
    private int fullscreenIcon;
    private int playIcon;
    private int replayIcon;
    private int skipIcon;
    private int soundOffIcon;
    private int soundOnIcon;

    public static class Builder implements NoProguard {
        private int fullscreenIcon;
        private int playIcon;
        private int replayIcon;
        private int skipIcon;
        private int soundOffIcon;
        private int soundOnIcon;

        public TapsellNativeVideoIconSet create() {
            return new TapsellNativeVideoIconSet(this.soundOffIcon, this.soundOnIcon, this.playIcon, this.replayIcon, this.fullscreenIcon, this.skipIcon);
        }

        public Builder setFullscreenIcon(int i8) {
            this.fullscreenIcon = i8;
            return this;
        }

        public Builder setPlayIcon(int i8) {
            this.playIcon = i8;
            return this;
        }

        public Builder setReplayIcon(int i8) {
            this.replayIcon = i8;
            return this;
        }

        public Builder setSkipIcon(int i8) {
            this.skipIcon = i8;
            return this;
        }

        public Builder setSoundOffIcon(int i8) {
            this.soundOffIcon = i8;
            return this;
        }

        public Builder setSoundOnIcon(int i8) {
            this.soundOnIcon = i8;
            return this;
        }
    }

    private TapsellNativeVideoIconSet(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.soundOffIcon = i8;
        this.soundOnIcon = i9;
        this.playIcon = i10;
        this.replayIcon = i11;
        this.fullscreenIcon = i12;
        this.skipIcon = i13;
    }

    public int getFullscreenIcon() {
        return this.fullscreenIcon;
    }

    public int getPlayIcon() {
        return this.playIcon;
    }

    public int getReplayIcon() {
        return this.replayIcon;
    }

    public int getSkipIcon() {
        return this.skipIcon;
    }

    public int getSoundOffIcon() {
        return this.soundOffIcon;
    }

    public int getSoundOnIcon() {
        return this.soundOnIcon;
    }
}
