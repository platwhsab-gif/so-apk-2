package com.simplecityapps.recyclerview_fastscroll.views;

import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.simplecityapps.recyclerview_fastscroll.utils.Utils;

@TargetApi(11)
/* loaded from: classes.dex */
public class FastScrollPopup {
    private ObjectAnimator mAlphaAnimator;
    private int mBackgroundSize;
    private int mCornerRadius;
    private FastScrollRecyclerView mRecyclerView;
    private Resources mRes;
    private String mSectionName;
    private boolean mVisible;
    private Path mBackgroundPath = new Path();
    private RectF mBackgroundRect = new RectF();
    private Rect mInvalidateRect = new Rect();
    private Rect mTmpRect = new Rect();
    private Rect mBgBounds = new Rect();
    private Rect mTextBounds = new Rect();
    private float mAlpha = 1.0f;
    private Paint mBackgroundPaint = new Paint(1);
    private Paint mTextPaint = new Paint(1);

    public FastScrollPopup(Resources resources, FastScrollRecyclerView fastScrollRecyclerView) {
        this.mRes = resources;
        this.mRecyclerView = fastScrollRecyclerView;
        this.mTextPaint.setAlpha(0);
        setTextSize(Utils.toScreenPixels(this.mRes, 56.0f));
        setBackgroundSize(Utils.toPixels(this.mRes, 88.0f));
    }

    public void setBgColor(int i) {
        this.mBackgroundPaint.setColor(i);
        this.mRecyclerView.invalidate(this.mBgBounds);
    }

    public void setTextColor(int i) {
        this.mTextPaint.setColor(i);
        this.mRecyclerView.invalidate(this.mBgBounds);
    }

    public void setTextSize(int i) {
        this.mTextPaint.setTextSize(i);
        this.mRecyclerView.invalidate(this.mBgBounds);
    }

    public void setBackgroundSize(int i) {
        this.mBackgroundSize = i;
        this.mCornerRadius = this.mBackgroundSize / 2;
        this.mRecyclerView.invalidate(this.mBgBounds);
    }

    public void setTypeface(Typeface typeface) {
        this.mTextPaint.setTypeface(typeface);
        this.mRecyclerView.invalidate(this.mBgBounds);
    }

    public void animateVisibility(boolean z) {
        if (this.mVisible != z) {
            this.mVisible = z;
            if (this.mAlphaAnimator != null) {
                this.mAlphaAnimator.cancel();
            }
            float[] fArr = new float[1];
            fArr[0] = z ? 1.0f : 0.0f;
            this.mAlphaAnimator = ObjectAnimator.ofFloat(this, "alpha", fArr);
            this.mAlphaAnimator.setDuration(z ? 200L : 150L);
            this.mAlphaAnimator.start();
        }
    }

    public void setAlpha(float f) {
        this.mAlpha = f;
        this.mRecyclerView.invalidate(this.mBgBounds);
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    public void draw(Canvas canvas) {
        float[] fArr;
        if (isVisible()) {
            int iSave = canvas.save(1);
            canvas.translate(this.mBgBounds.left, this.mBgBounds.top);
            this.mTmpRect.set(this.mBgBounds);
            this.mTmpRect.offsetTo(0, 0);
            this.mBackgroundPath.reset();
            this.mBackgroundRect.set(this.mTmpRect);
            if (Utils.isRtl(this.mRes)) {
                fArr = new float[]{this.mCornerRadius, this.mCornerRadius, this.mCornerRadius, this.mCornerRadius, this.mCornerRadius, this.mCornerRadius, 0.0f, 0.0f};
            } else {
                fArr = new float[]{this.mCornerRadius, this.mCornerRadius, this.mCornerRadius, this.mCornerRadius, 0.0f, 0.0f, this.mCornerRadius, this.mCornerRadius};
            }
            this.mBackgroundPath.addRoundRect(this.mBackgroundRect, fArr, Path.Direction.CW);
            this.mBackgroundPaint.setAlpha((int) (this.mAlpha * 255.0f));
            this.mTextPaint.setAlpha((int) (this.mAlpha * 255.0f));
            canvas.drawPath(this.mBackgroundPath, this.mBackgroundPaint);
            canvas.drawText(this.mSectionName, (this.mBgBounds.width() - this.mTextBounds.width()) / 2, this.mBgBounds.height() - ((this.mBgBounds.height() - this.mTextBounds.height()) / 2), this.mTextPaint);
            canvas.restoreToCount(iSave);
        }
    }

    public void setSectionName(String str) {
        if (!str.equals(this.mSectionName)) {
            this.mSectionName = str;
            this.mTextPaint.getTextBounds(str, 0, str.length(), this.mTextBounds);
            this.mTextBounds.right = (int) (this.mTextBounds.left + this.mTextPaint.measureText(str));
        }
    }

    public Rect updateFastScrollerBounds(FastScrollRecyclerView fastScrollRecyclerView, int i) {
        this.mInvalidateRect.set(this.mBgBounds);
        if (isVisible()) {
            int scrollBarWidth = fastScrollRecyclerView.getScrollBarWidth();
            int iHeight = (this.mBackgroundSize - this.mTextBounds.height()) / 2;
            int i2 = this.mBackgroundSize;
            int iMax = Math.max(this.mBackgroundSize, (iHeight * 2) + this.mTextBounds.width());
            if (Utils.isRtl(this.mRes)) {
                this.mBgBounds.left = fastScrollRecyclerView.getScrollBarWidth() * 2;
                this.mBgBounds.right = iMax + this.mBgBounds.left;
            } else {
                this.mBgBounds.right = fastScrollRecyclerView.getWidth() - (fastScrollRecyclerView.getScrollBarWidth() * 2);
                this.mBgBounds.left = this.mBgBounds.right - iMax;
            }
            this.mBgBounds.top = (i - i2) + (fastScrollRecyclerView.getScrollBarThumbHeight() / 2);
            this.mBgBounds.top = Math.max(scrollBarWidth, Math.min(this.mBgBounds.top, (fastScrollRecyclerView.getHeight() - scrollBarWidth) - i2));
            this.mBgBounds.bottom = this.mBgBounds.top + i2;
        } else {
            this.mBgBounds.setEmpty();
        }
        this.mInvalidateRect.union(this.mBgBounds);
        return this.mInvalidateRect;
    }

    public boolean isVisible() {
        return this.mAlpha > 0.0f && !TextUtils.isEmpty(this.mSectionName);
    }
}
