package ir.tapsell.sdk.advertiser.views;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import ir.tapsell.sdk.NoProguard;

/* loaded from: classes.dex */
public class DilatingDotDrawable extends Drawable implements NoProguard {
    private static final String TAG = DilatingDotDrawable.class.getSimpleName();
    final Rect mDirtyBounds = new Rect(0, 0, 0, 0);
    private Paint mPaint;
    private float maxRadius;
    private float radius;

    public DilatingDotDrawable(int i8, float f8, float f9) {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setColor(i8);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.radius = f8;
        setMaxRadius(f9);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.drawCircle(bounds.centerX(), bounds.centerY(), this.radius - 1.0f, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.mDirtyBounds;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return ((int) (this.maxRadius * 2.0f)) + 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return ((int) (this.maxRadius * 2.0f)) + 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getRadius() {
        return this.radius;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mDirtyBounds.offsetTo(rect.left, rect.top);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (i8 != this.mPaint.getAlpha()) {
            this.mPaint.setAlpha(i8);
            invalidateSelf();
        }
    }

    public void setColor(int i8) {
        this.mPaint.setColor(i8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setMaxRadius(float f8) {
        this.maxRadius = f8;
        Rect rect = this.mDirtyBounds;
        int i8 = ((int) (f8 * 2.0f)) + 2;
        rect.bottom = i8;
        rect.right = i8;
    }

    public void setRadius(float f8) {
        this.radius = f8;
        invalidateSelf();
    }
}
