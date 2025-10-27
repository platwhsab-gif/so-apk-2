package ir.glide;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import com.bumptech.glide.GifRequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import java.util.concurrent.ExecutionException;

@TargetApi(4)
/* loaded from: classes.dex */
public class Hi_GifTypeRequest {
    private GifRequestBuilder requestBuilder;

    Hi_GifTypeRequest(GifRequestBuilder gifRequestBuilder) {
        this.requestBuilder = gifRequestBuilder;
    }

    public Hi_GifTypeRequest DontAnimate() {
        this.requestBuilder.dontAnimate();
        return this;
    }

    public Hi_GifTypeRequest CenterCrop() {
        this.requestBuilder.centerCrop();
        return this;
    }

    public CanvasWrapper.BitmapWrapper GetBitmap(int i, int i2) throws ExecutionException, InterruptedException {
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        bitmapWrapper.setObject((Bitmap) this.requestBuilder.into(i, i2).get());
        return bitmapWrapper;
    }

    public Hi_GifTypeRequest Error(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        this.requestBuilder.error((Drawable) new BitmapDrawable(BA.applicationContext.getResources(), bitmapWrapper.getObject()));
        return this;
    }

    public Hi_GifTypeRequest Placeholder(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        this.requestBuilder = this.requestBuilder.placeholder((Drawable) new BitmapDrawable(BA.applicationContext.getResources(), bitmapWrapper.getObject()));
        return this;
    }

    public Hi_GifTypeRequest FallBack(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        this.requestBuilder = this.requestBuilder.fallback((Drawable) new BitmapDrawable(BA.applicationContext.getResources(), bitmapWrapper.getObject()));
        return this;
    }

    public Hi_GifTypeRequest FitCenter() {
        this.requestBuilder.fitCenter();
        return this;
    }

    public Hi_GifTypeRequest Override(int i, int i2) {
        this.requestBuilder.override(i, i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void into(ImageViewWrapper imageViewWrapper) {
        this.requestBuilder.into((ImageView) imageViewWrapper.getObject());
    }

    public Hi_GifTypeRequest SizeMultiplier(float f) {
        this.requestBuilder.sizeMultiplier(f);
        return this;
    }

    public Hi_GifTypeRequest CustomAnimation(int i) {
        this.requestBuilder.animate(i);
        return this;
    }

    public Hi_GifTypeRequest Clone() {
        this.requestBuilder.mo5clone();
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Hi_GifTypeRequest DiskCacheStrategy(String str) {
        switch (str.toUpperCase()) {
            case "NONE":
                this.requestBuilder.diskCacheStrategy(DiskCacheStrategy.NONE);
                return this;
            case "ALL":
                this.requestBuilder.diskCacheStrategy(DiskCacheStrategy.ALL);
                return this;
            case "RESULT":
                this.requestBuilder.diskCacheStrategy(DiskCacheStrategy.RESULT);
                return this;
            case "SOURCE":
                this.requestBuilder.diskCacheStrategy(DiskCacheStrategy.SOURCE);
                return this;
            default:
                return this;
        }
    }

    public Hi_GifTypeRequest SkipMemoryCache(boolean z) {
        this.requestBuilder.skipMemoryCache(z);
        return this;
    }
}
