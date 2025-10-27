package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    @Override // com.bumptech.glide.request.target.ImageViewTarget
    protected void p(T t8) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f4209h).getLayoutParams();
        Drawable drawableR = r(t8);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableR = new FixedSizeDrawable(drawableR, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.f4209h).setImageDrawable(drawableR);
    }

    protected abstract Drawable r(T t8);
}
