package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public abstract class DrawableResource<T extends Drawable> implements Resource<T>, Initializable {

    /* renamed from: g, reason: collision with root package name */
    protected final T f3983g;

    public DrawableResource(T t8) {
        this.f3983g = (T) Preconditions.d(t8);
    }

    public void a() {
        Bitmap bitmapE;
        T t8 = this.f3983g;
        if (t8 instanceof BitmapDrawable) {
            bitmapE = ((BitmapDrawable) t8).getBitmap();
        } else if (!(t8 instanceof GifDrawable)) {
            return;
        } else {
            bitmapE = ((GifDrawable) t8).e();
        }
        bitmapE.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f3983g.getConstantState();
        return constantState == null ? this.f3983g : (T) constantState.newDrawable();
    }
}
