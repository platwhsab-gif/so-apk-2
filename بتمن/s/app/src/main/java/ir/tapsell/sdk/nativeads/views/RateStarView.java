package ir.tapsell.sdk.nativeads.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.utils.h;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class RateStarView extends View implements NoProguard {
    private static final String INSTANCE_EMPTY_COLOR = "empty_color";
    private static final String INSTANCE_FULL_COLOR = "full_color";
    private static final String INSTANCE_MAX = "max";
    private static final String INSTANCE_RATE = "rate";
    private static final String INSTANCE_STARS = "stars";
    private static final String INSTANCE_STATE = "super_instance_state";
    private static final String INSTANCE_STROKE_COLOR = "stroke_color";
    private static final String INSTANCE_STROKE_ENABLED = "stroke_enabled";
    private static final String INSTANCE_STROKE_WIDTH = "stroke_width";
    private static final int defaultWidthDp = 150;
    private Bitmap cache;
    private Canvas cacheCanvas;
    private int emptyColor;
    private Paint emptyPaint;
    private int fullColor;
    private Paint fullPaint;
    private Bitmap mask;
    private Canvas maskCanvas;
    private Paint maskPaint;
    private float max;
    private float rate;
    private int stars;
    private Path starsPath;
    private int strokeColor;
    private boolean strokeEnabled;
    private Paint strokePaint;
    private int strokeWidthDpi;
    private Rect viewRect;
    private Paint whitePaint;

    public RateStarView(Context context) {
        super(context);
        this.emptyColor = Color.rgb(100, 100, 100);
        this.fullColor = Color.rgb(255, 215, 0);
        this.strokeColor = -16777216;
        this.strokeEnabled = true;
        this.strokeWidthDpi = 1;
        this.stars = 5;
        this.max = 5.0f;
        this.rate = 2.6f;
        initialize(context, null, 0, 0);
    }

    public RateStarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.emptyColor = Color.rgb(100, 100, 100);
        this.fullColor = Color.rgb(255, 215, 0);
        this.strokeColor = -16777216;
        this.strokeEnabled = true;
        this.strokeWidthDpi = 1;
        this.stars = 5;
        this.max = 5.0f;
        this.rate = 2.6f;
        initialize(context, attributeSet, 0, 0);
    }

    public RateStarView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.emptyColor = Color.rgb(100, 100, 100);
        this.fullColor = Color.rgb(255, 215, 0);
        this.strokeColor = -16777216;
        this.strokeEnabled = true;
        this.strokeWidthDpi = 1;
        this.stars = 5;
        this.max = 5.0f;
        this.rate = 2.6f;
        initialize(context, attributeSet, i8, 0);
    }

    @TargetApi(21)
    public RateStarView(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.emptyColor = Color.rgb(100, 100, 100);
        this.fullColor = Color.rgb(255, 215, 0);
        this.strokeColor = -16777216;
        this.strokeEnabled = true;
        this.strokeWidthDpi = 1;
        this.stars = 5;
        this.max = 5.0f;
        this.rate = 2.6f;
        initialize(context, attributeSet, i8, i9);
    }

    private Path createStarBySize(float f8, int i8, float f9) {
        float f10 = f9;
        float f11 = (f8 - (f10 * 2.0f)) / 2.0f;
        float f12 = 1.0f * f11;
        float f13 = f11 / 2.0f;
        float radians = (float) Math.toRadians(360.0f / i8);
        float f14 = radians / 2.0f;
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        ArrayList arrayList = new ArrayList();
        double d8 = -1.5707964f;
        while (d8 < 4.712389f) {
            double d9 = f10 + f11;
            double d10 = f12;
            double dCos = Math.cos(d8);
            Double.isNaN(d10);
            Double.isNaN(d9);
            float f15 = f11;
            float f16 = f12;
            float f17 = (float) (d9 + (dCos * d10));
            double dSin = Math.sin(d8);
            Double.isNaN(d10);
            Double.isNaN(d9);
            arrayList.add(new PointF(f17, (float) ((d10 * dSin) + d9)));
            double d11 = f13;
            double d12 = f14;
            Double.isNaN(d12);
            double d13 = d12 + d8;
            double dCos2 = Math.cos(d13);
            Double.isNaN(d11);
            Double.isNaN(d9);
            double dSin2 = Math.sin(d13);
            Double.isNaN(d11);
            Double.isNaN(d9);
            arrayList.add(new PointF((float) (d9 + (dCos2 * d11)), (float) (d9 + (d11 * dSin2))));
            double d14 = radians;
            Double.isNaN(d14);
            d8 += d14;
            f11 = f15;
            f14 = f14;
            f10 = f9;
            f13 = f13;
            f12 = f16;
        }
        path.moveTo(f10 + f11, f10);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            path.lineTo(((PointF) arrayList.get(i9)).x, ((PointF) arrayList.get(i9)).y);
        }
        path.close();
        return path;
    }

    private void initPaints() {
        Paint paint = new Paint(1);
        this.emptyPaint = paint;
        paint.setColor(this.emptyColor);
        Paint paint2 = new Paint(1);
        this.maskPaint = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint3 = new Paint(1);
        this.whitePaint = paint3;
        paint3.setColor(-1);
        Paint paint4 = new Paint(1);
        this.fullPaint = paint4;
        paint4.setColor(this.fullColor);
        Paint paint5 = new Paint(1);
        this.strokePaint = paint5;
        paint5.setColor(this.strokeColor);
        this.strokePaint.setStyle(Paint.Style.STROKE);
        this.strokePaint.setStrokeJoin(Paint.Join.ROUND);
        this.strokePaint.setStrokeWidth(h.a(getResources(), this.strokeWidthDpi));
    }

    private void initStarsPath() {
        this.starsPath = new Path();
        float width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / this.stars;
        Path pathCreateStarBySize = createStarBySize(width, 5, (!this.strokeEnabled || this.strokeWidthDpi == 0) ? 0.0f : h.a(getResources(), this.strokeWidthDpi));
        for (int i8 = 0; i8 < this.stars; i8++) {
            this.starsPath.addPath(pathCreateStarBySize, i8 * width, 0.0f);
        }
    }

    private void initialize(Context context, AttributeSet attributeSet, int i8, int i9) {
        initPaints();
    }

    private void onFirstDraw() {
        this.viewRect = new Rect(0, 0, getWidth(), getHeight());
        this.mask = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_4444);
        this.maskCanvas = new Canvas(this.mask);
        this.cache = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_4444);
        this.cacheCanvas = new Canvas(this.cache);
    }

    public int getEmptyColor() {
        return this.emptyColor;
    }

    public int getFullColor() {
        return this.fullColor;
    }

    public float getMax() {
        return this.max;
    }

    public float getRate() {
        return this.rate;
    }

    public int getStars() {
        return this.stars;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public int getStrokeWidthDpi() {
        return this.strokeWidthDpi;
    }

    public boolean isStrokeEnabled() {
        return this.strokeEnabled;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.viewRect == null) {
            onFirstDraw();
        }
        if (this.starsPath == null) {
            initStarsPath();
        }
        this.maskCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
        this.maskCanvas.save();
        this.maskCanvas.translate(getPaddingLeft(), getPaddingTop());
        this.maskCanvas.drawPath(this.starsPath, this.whitePaint);
        this.maskCanvas.restore();
        this.cache.eraseColor(0);
        this.cacheCanvas.setBitmap(this.cache);
        this.cacheCanvas.drawRect(this.viewRect, this.emptyPaint);
        this.cacheCanvas.drawRect(0.0f, 0.0f, getPaddingLeft() + ((this.rate * ((getWidth() - getPaddingRight()) - getPaddingLeft())) / this.max), getHeight(), this.fullPaint);
        this.cacheCanvas.drawBitmap(this.mask, (Rect) null, this.viewRect, this.maskPaint);
        canvas.drawBitmap(this.cache, 0.0f, 0.0f, this.whitePaint);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        if (this.strokeEnabled) {
            canvas.drawPath(this.starsPath, this.strokePaint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int size = View.MeasureSpec.getSize(i8);
        if (getLayoutParams().width == -2) {
            size = (int) h.a(getResources(), 150.0f);
        }
        if (this.stars <= 0) {
            super.onMeasure(i8, i9);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) ((((size - getPaddingLeft()) - getPaddingRight()) / this.stars) + getPaddingTop() + getPaddingBottom()), 1073741824));
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.emptyColor = bundle.getInt(INSTANCE_EMPTY_COLOR);
        this.fullColor = bundle.getInt(INSTANCE_FULL_COLOR);
        this.strokeColor = bundle.getInt(INSTANCE_STROKE_COLOR);
        this.strokeWidthDpi = bundle.getInt(INSTANCE_STROKE_WIDTH);
        this.strokeEnabled = bundle.getBoolean(INSTANCE_STROKE_ENABLED);
        this.stars = bundle.getInt(INSTANCE_STARS);
        this.rate = bundle.getFloat(INSTANCE_RATE);
        this.max = bundle.getFloat(INSTANCE_MAX);
        super.onRestoreInstanceState(bundle.getParcelable(INSTANCE_STATE));
        initPaints();
        this.starsPath = null;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(INSTANCE_STATE, super.onSaveInstanceState());
        bundle.putInt(INSTANCE_EMPTY_COLOR, getEmptyColor());
        bundle.putInt(INSTANCE_FULL_COLOR, getFullColor());
        bundle.putInt(INSTANCE_STROKE_COLOR, getStrokeColor());
        bundle.putBoolean(INSTANCE_STROKE_ENABLED, isStrokeEnabled());
        bundle.putInt(INSTANCE_STROKE_WIDTH, getStrokeWidthDpi());
        bundle.putInt(INSTANCE_STARS, getStars());
        bundle.putFloat(INSTANCE_RATE, getRate());
        bundle.putFloat(INSTANCE_MAX, getMax());
        return bundle;
    }

    public void setEmptyColor(int i8) {
        if (this.emptyPaint == null) {
            this.emptyPaint = new Paint(1);
        }
        this.emptyColor = i8;
        this.emptyPaint.setColor(i8);
        invalidate();
    }

    public void setFullColor(int i8) {
        this.fullColor = i8;
        if (this.fullPaint == null) {
            this.fullPaint = new Paint(1);
        }
        this.fullPaint.setColor(i8);
        invalidate();
    }

    public void setMax(float f8) {
        this.max = f8;
        invalidate();
    }

    public void setRate(float f8) {
        this.rate = f8;
        invalidate();
    }

    public void setStars(int i8) {
        this.stars = i8;
        this.starsPath = null;
        invalidate();
    }

    public void setStrokeColor(int i8) {
        this.strokeColor = i8;
        if (this.strokePaint == null) {
            this.strokePaint = new Paint(1);
        }
        this.strokePaint.setColor(i8);
        invalidate();
    }

    public void setStrokeEnabled(boolean z8) {
        this.strokeEnabled = z8;
        this.starsPath = null;
        invalidate();
    }

    public void setStrokeWidthDpi(int i8) {
        this.strokeWidthDpi = i8;
        if (this.strokePaint == null) {
            this.strokePaint = new Paint(1);
        }
        this.strokePaint.setStrokeWidth(h.a(getResources(), i8));
        this.starsPath = null;
        invalidate();
    }
}
