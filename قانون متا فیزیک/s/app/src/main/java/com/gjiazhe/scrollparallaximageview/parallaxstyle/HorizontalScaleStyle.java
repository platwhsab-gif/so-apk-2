package com.gjiazhe.scrollparallaximageview.parallaxstyle;

import android.graphics.Canvas;
import com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView;

/* loaded from: classes.dex */
public class HorizontalScaleStyle implements ScrollParallaxImageView.ParallaxStyle {
    private float finalScaleRatio;

    public HorizontalScaleStyle() {
        this.finalScaleRatio = 0.7f;
    }

    public HorizontalScaleStyle(float f) {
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
        int i3 = scrollParallaxImageView.getResources().getDisplayMetrics().widthPixels;
        if (width < i3) {
            if (i <= (i3 - width) / 2) {
                f = ((((1.0f - this.finalScaleRatio) * 2.0f) * (i + width)) / (i3 + width)) + this.finalScaleRatio;
            } else {
                f = ((((1.0f - this.finalScaleRatio) * 2.0f) * (i3 - i)) / (i3 + width)) + this.finalScaleRatio;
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
