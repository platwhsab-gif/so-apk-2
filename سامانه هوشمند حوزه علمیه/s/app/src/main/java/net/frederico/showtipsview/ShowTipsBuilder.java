package net.frederico.showtipsview;

import android.app.Activity;
import android.view.View;

/* loaded from: classes.dex */
public class ShowTipsBuilder {
    ShowTipsView showtipsView;

    public ShowTipsBuilder(Activity activity) {
        this.showtipsView = new ShowTipsView(activity);
    }

    public ShowTipsBuilder setTarget(View v) {
        this.showtipsView.setTarget(v);
        return this;
    }

    public ShowTipsBuilder setTarget2(View v, int x, int y, int radius) {
        this.showtipsView.setTarget2(v, x, y, radius);
        return this;
    }

    public ShowTipsView build() {
        return this.showtipsView;
    }

    public ShowTipsBuilder setTitle(String text) {
        this.showtipsView.setTitle(text);
        return this;
    }

    public ShowTipsBuilder setDescription(String text) {
        this.showtipsView.setDescription(text);
        return this;
    }

    public ShowTipsBuilder displayOneTime(int showtipId) {
        this.showtipsView.setDisplayOneTime(true);
        this.showtipsView.setDisplayOneTimeID(showtipId);
        return this;
    }

    public ShowTipsBuilder setCallback(ShowTipsViewInterface callback) {
        this.showtipsView.setCallback(callback);
        return this;
    }

    public ShowTipsBuilder setDelay(int delay) {
        this.showtipsView.setDelay(delay);
        return this;
    }

    public ShowTipsBuilder setTitleColor(int color) {
        this.showtipsView.setTitle_color(color);
        return this;
    }

    public ShowTipsBuilder setDescriptionColor(int color) {
        this.showtipsView.setDescription_color(color);
        return this;
    }

    public ShowTipsBuilder setBackgroundColor(int color) {
        this.showtipsView.setBackground_color(color);
        return this;
    }

    public ShowTipsBuilder setCircleColor(int color) {
        this.showtipsView.setCircleColor(color);
        return this;
    }

    public ShowTipsBuilder setButtonText(String text) {
        this.showtipsView.setButtonText(text);
        return this;
    }
}
