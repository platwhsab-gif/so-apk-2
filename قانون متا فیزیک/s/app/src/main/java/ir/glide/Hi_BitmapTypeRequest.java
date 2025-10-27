package ir.glide;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.widget.ImageView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.BitmapTypeRequest;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import java.util.concurrent.ExecutionException;
import wir.hitex.recycler.Hitex_ParallaxImageView;

@TargetApi(8)
/* loaded from: classes.dex */
public class Hi_BitmapTypeRequest {
    private BitmapRequestBuilder requestBuilder;

    Hi_BitmapTypeRequest(BitmapTypeRequest bitmapTypeRequest) {
        this.requestBuilder = bitmapTypeRequest;
    }

    Hi_BitmapTypeRequest(BitmapRequestBuilder bitmapRequestBuilder) {
        this.requestBuilder = bitmapRequestBuilder;
    }

    public Hi_BitmapTypeRequest DontAnimate() {
        this.requestBuilder.dontAnimate();
        return this;
    }

    public Hi_BitmapTypeRequest CenterCrop() {
        this.requestBuilder.centerCrop();
        return this;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ir.glide.Hi_BitmapTypeRequest$1] */
    public CanvasWrapper.BitmapWrapper Get() {
        final CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        new AsyncTask<Void, Void, Void>() { // from class: ir.glide.Hi_BitmapTypeRequest.1
            Bitmap theBitmap;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                try {
                    this.theBitmap = (Bitmap) Hi_BitmapTypeRequest.this.requestBuilder.into(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                    return null;
                } catch (InterruptedException | ExecutionException e) {
                    BA.LogError(e.getMessage());
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Void r3) {
                if (this.theBitmap != null) {
                    bitmapWrapper.setObject(this.theBitmap);
                }
            }
        }.execute(new Void[0]);
        while (bitmapWrapper.IsInitialized()) {
        }
        return bitmapWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Into(ImageViewWrapper imageViewWrapper) {
        this.requestBuilder.into((ImageView) imageViewWrapper.getObject());
    }

    public void Into2(final BA ba, final String str, final Object obj) throws ExecutionException, InterruptedException {
        this.requestBuilder.into((BitmapRequestBuilder) new SimpleTarget<Bitmap>() { // from class: ir.glide.Hi_BitmapTypeRequest.2
            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj2, GlideAnimation glideAnimation) {
                onResourceReady((Bitmap) obj2, (GlideAnimation<? super Bitmap>) glideAnimation);
            }

            public void onResourceReady(Bitmap bitmap, GlideAnimation<? super Bitmap> glideAnimation) {
                CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
                bitmapWrapper.setObject(bitmap);
                ba.raiseEventFromDifferentThread(this, null, 0, str.toLowerCase(BA.cul) + "_onresourceready", true, new Object[]{obj, bitmapWrapper});
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ir.glide.Hi_BitmapTypeRequest$3] */
    public void Into3(final Hitex_ParallaxImageView hitex_ParallaxImageView, final int i, final int i2) {
        new AsyncTask<Void, Void, Void>() { // from class: ir.glide.Hi_BitmapTypeRequest.3
            Bitmap theBitmap;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                try {
                    this.theBitmap = (Bitmap) Hi_BitmapTypeRequest.this.requestBuilder.into(i, i2).get();
                    return null;
                } catch (InterruptedException | ExecutionException e) {
                    BA.LogError(e.getMessage());
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Void r3) {
                if (this.theBitmap != null) {
                    hitex_ParallaxImageView.setImageBitmap2(this.theBitmap);
                }
            }
        }.execute(new Void[0]);
    }

    public Hi_BitmapTypeRequest Error(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        this.requestBuilder.error((Drawable) new BitmapDrawable(BA.applicationContext.getResources(), bitmapWrapper.getObject()));
        return this;
    }

    public Hi_BitmapTypeRequest Placeholder(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        this.requestBuilder.placeholder((Drawable) new BitmapDrawable(BA.applicationContext.getResources(), bitmapWrapper.getObject()));
        return this;
    }

    public Hi_BitmapTypeRequest FallBack(CanvasWrapper.BitmapWrapper bitmapWrapper) {
        this.requestBuilder.fallback((Drawable) new BitmapDrawable(BA.applicationContext.getResources(), bitmapWrapper.getObject()));
        return this;
    }

    public Hi_BitmapTypeRequest FitCenter() {
        this.requestBuilder.fitCenter();
        return this;
    }

    public Hi_BitmapTypeRequest Override(int i, int i2) {
        this.requestBuilder.override(i, i2);
        return this;
    }

    public Hi_BitmapTypeRequest SizeMultiplier(float f) {
        this.requestBuilder.sizeMultiplier(f);
        return this;
    }

    public Hi_BitmapTypeRequest AsIs() {
        this.requestBuilder.asIs();
        return this;
    }

    public Hi_Animation Animate() {
        return new Hi_Animation(this.requestBuilder);
    }

    public Hi_BitmapTypeRequest Clone() {
        this.requestBuilder.mo5clone();
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Hi_BitmapTypeRequest DiskCacheStrategy(String str) {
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

    public Hi_BitmapTypeRequest SkipMemoryCache(boolean z) {
        this.requestBuilder.skipMemoryCache(z);
        return this;
    }
}
