package com.gjiazhe.scrollparallaximageview.parallaxstyle;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView;

@TargetApi(11)
/* loaded from: classes.dex */
public class VerticalScaleStyle implements ScrollParallaxImageView.ParallaxStyle {
    private float finalScaleRatio;

    public VerticalScaleStyle() {
        this.finalScaleRatio = 0.7f;
    }

    public VerticalScaleStyle(float f) {
        this.finalScaleRatio = 0.7f;
        this.finalScaleRatio = f;
    }

    public void setFinalScaleRatio(float f) {
        this.finalScaleRatio = f;
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void transform(ScrollParallaxImageView scrollParallaxImageView, Canvas canvas, int i, int i2) {
        float f;
        int width = (scrollParallaxImageView.getWidth() - scrollParallaxImageView.getPaddingLeft()) - scrollParallaxImageView.getPaddingRight();
        int height = (scrollParallaxImageView.getHeight() - scrollParallaxImageView.getPaddingTop()) - scrollParallaxImageView.getPaddingBottom();
        int i3 = scrollParallaxImageView.getResources().getDisplayMetrics().heightPixels;
        if (height < i3) {
            if (i2 <= (i3 - height) / 2) {
                f = ((((1.0f - this.finalScaleRatio) * 2.0f) * (i2 + height)) / (i3 + height)) + this.finalScaleRatio;
            } else {
                f = ((((1.0f - this.finalScaleRatio) * 2.0f) * (i3 - i2)) / (i3 + height)) + this.finalScaleRatio;
            }
            canvas.scale(f, f, width / 2, height / 2);
        }
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void onAttachedToImageView(ScrollParallaxImageView scrollParallaxImageView) {
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void onDetachedFromImageView(ScrollParallaxImageView scrollParallaxImageView) {
    }
}
