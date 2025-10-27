package ir.tapsell.sdk.nativeads.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.R;

/* loaded from: classes.dex */
public class RatioFrameLayout extends FrameLayout implements NoProguard {
    private float aspectRatio;
    private RatioViewStyle mStyle;

    public RatioFrameLayout(Context context) {
        this(context, null, 0);
    }

    public RatioFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RatioFrameLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.aspectRatio = 0.5625f;
        RatioViewStyle ratioViewStyle = RatioViewStyle.FIXED_WIDTH;
        this.mStyle = ratioViewStyle;
        if (attributeSet == null) {
            this.mStyle = ratioViewStyle;
            this.aspectRatio = 0.5625f;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RatioFrameLayout, 0, 0);
        try {
            this.mStyle = RatioViewStyle.fromId(typedArrayObtainStyledAttributes.getInt(R.styleable.RatioFrameLayout_aspect_style, 0));
            this.aspectRatio = typedArrayObtainStyledAttributes.getFloat(R.styleable.RatioFrameLayout_aspect_ratio, 0.5625f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.mStyle != RatioViewStyle.FIXED_WIDTH) {
            int size = View.MeasureSpec.getSize(i9);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.round(size / this.aspectRatio), 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else {
            int size2 = View.MeasureSpec.getSize(i8);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(this.aspectRatio * size2), 1073741824));
        }
    }

    public void setAspectRatio(RatioViewStyle ratioViewStyle, float f8) {
        this.aspectRatio = f8;
        this.mStyle = ratioViewStyle;
        requestLayout();
    }
}
