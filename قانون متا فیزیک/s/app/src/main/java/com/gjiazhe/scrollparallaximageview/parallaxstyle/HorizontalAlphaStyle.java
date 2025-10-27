package com.gjiazhe.scrollparallaximageview.parallaxstyle;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView;

@TargetApi(11)
/* loaded from: classes.dex */
public class HorizontalAlphaStyle implements ScrollParallaxImageView.ParallaxStyle {
    private float finalAlpha;

    public HorizontalAlphaStyle() {
        this.finalAlpha = 0.3f;
    }

    public HorizontalAlphaStyle(float f) {
        this.finalAlpha = 0.3f;
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("the alpha must between 0 and 1.");
        }
        this.finalAlpha = f;
    }

    public void setFinalAlpha(float f) {
        this.finalAlpha = f;
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void transform(ScrollParallaxImageView scrollParallaxImageView, Canvas canvas, int i, int i2) {
        float f;
        int width = (scrollParallaxImageView.getWidth() - scrollParallaxImageView.getPaddingLeft()) - scrollParallaxImageView.getPaddingRight();
        int i3 = scrollParallaxImageView.getResources().getDisplayMetrics().widthPixels;
        if (width < i3) {
            if (i <= (i3 - width) / 2) {
                f = ((((1.0f - this.finalAlpha) * 2.0f) * (i + width)) / (width + i3)) + this.finalAlpha;
            } else {
                f = ((((1.0f - this.finalAlpha) * 2.0f) * (i3 - i)) / (width + i3)) + this.finalAlpha;
            }
            scrollParallaxImageView.setAlpha(f);
        }
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void onAttachedToImageView(ScrollParallaxImageView scrollParallaxImageView) {
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void onDetachedFromImageView(ScrollParallaxImageView scrollParallaxImageView) {
    }
}
