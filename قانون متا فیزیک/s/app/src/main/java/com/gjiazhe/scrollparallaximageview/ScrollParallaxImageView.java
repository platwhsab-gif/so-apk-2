package com.gjiazhe.scrollparallaximageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

@TargetApi(11)
/* loaded from: classes.dex */
public class ScrollParallaxImageView extends ImageView implements ViewTreeObserver.OnScrollChangedListener {
    private boolean enableScrollParallax;
    private ParallaxStyle parallaxStyles;
    private int[] viewLocation;

    public interface ParallaxStyle {
        void onAttachedToImageView(ScrollParallaxImageView scrollParallaxImageView);

        void onDetachedFromImageView(ScrollParallaxImageView scrollParallaxImageView);

        void transform(ScrollParallaxImageView scrollParallaxImageView, Canvas canvas, int i, int i2);
    }

    public ScrollParallaxImageView(Context context) {
        this(context, null);
    }

    public ScrollParallaxImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollParallaxImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.viewLocation = new int[2];
        this.enableScrollParallax = true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.enableScrollParallax || getDrawable() == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.parallaxStyles != null) {
            getLocationInWindow(this.viewLocation);
            this.parallaxStyles.transform(this, canvas, this.viewLocation[0], this.viewLocation[1]);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        if (this.enableScrollParallax) {
            invalidate();
        }
    }

    public void setParallaxStyles(ParallaxStyle parallaxStyle) {
        if (this.parallaxStyles != null) {
            this.parallaxStyles.onDetachedFromImageView(this);
        }
        this.parallaxStyles = parallaxStyle;
        this.parallaxStyles.onAttachedToImageView(this);
    }

    public void setEnableScrollParallax(boolean z) {
        this.enableScrollParallax = z;
    }
}
