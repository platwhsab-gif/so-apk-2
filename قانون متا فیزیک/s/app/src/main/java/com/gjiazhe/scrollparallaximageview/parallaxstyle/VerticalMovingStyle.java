package com.gjiazhe.scrollparallaximageview.parallaxstyle;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.widget.ImageView;
import com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView;

@TargetApi(11)
/* loaded from: classes.dex */
public class VerticalMovingStyle implements ScrollParallaxImageView.ParallaxStyle {
    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void onAttachedToImageView(ScrollParallaxImageView scrollParallaxImageView) {
        scrollParallaxImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void onDetachedFromImageView(ScrollParallaxImageView scrollParallaxImageView) {
    }

    @Override // com.gjiazhe.scrollparallaximageview.ScrollParallaxImageView.ParallaxStyle
    public void transform(ScrollParallaxImageView scrollParallaxImageView, Canvas canvas, int i, int i2) {
        if (scrollParallaxImageView.getScaleType() == ImageView.ScaleType.CENTER_CROP) {
            int intrinsicWidth = scrollParallaxImageView.getDrawable().getIntrinsicWidth();
            int intrinsicHeight = scrollParallaxImageView.getDrawable().getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                int width = (scrollParallaxImageView.getWidth() - scrollParallaxImageView.getPaddingLeft()) - scrollParallaxImageView.getPaddingRight();
                int height = (scrollParallaxImageView.getHeight() - scrollParallaxImageView.getPaddingTop()) - scrollParallaxImageView.getPaddingBottom();
                int i3 = scrollParallaxImageView.getResources().getDisplayMetrics().heightPixels;
                if (intrinsicWidth * height < intrinsicHeight * width) {
                    if (i2 < (-height)) {
                        i2 = -height;
                    } else if (i2 > i3) {
                        i2 = i3;
                    }
                    float fAbs = Math.abs((((width / intrinsicWidth) * intrinsicHeight) - height) * 0.5f);
                    canvas.translate(0.0f, (-((fAbs * (height - i3)) + ((2.0f * fAbs) * i2))) / (i3 + height));
                }
            }
        }
    }
}
