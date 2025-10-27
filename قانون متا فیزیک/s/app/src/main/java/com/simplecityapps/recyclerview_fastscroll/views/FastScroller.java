package com.simplecityapps.recyclerview_fastscroll.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.support.annotation.ColorInt;
import android.support.v4.view.animation.FastOutLinearInInterpolator;
import android.support.v4.view.animation.LinearOutSlowInInterpolator;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.futuremind.recyclerviewfastscroll.R;
import com.simplecityapps.recyclerview_fastscroll.interfaces.OnFastScrollStateChangeListener;
import com.simplecityapps.recyclerview_fastscroll.utils.Utils;

@TargetApi(11)
/* loaded from: classes.dex */
public class FastScroller {
    private static final int DEFAULT_AUTO_HIDE_DELAY = 1500;
    boolean mAnimatingShow;
    private Animator mAutoHideAnimator;
    private int mAutoHideDelay;
    private boolean mAutoHideEnabled;
    private final Runnable mHideRunnable;
    private boolean mIsDragging;
    private FastScrollPopup mPopup;
    private FastScrollRecyclerView mRecyclerView;
    private Paint mThumb;
    private int mThumbHeight;
    private int mTouchInset;
    private int mTouchOffset;
    private Paint mTrack;
    private int mWidth;
    private Rect mTmpRect = new Rect();
    private Rect mInvalidateRect = new Rect();
    private Rect mInvalidateTmpRect = new Rect();
    public Point mThumbPosition = new Point(-1, -1);
    public Point mOffset = new Point(0, 0);

    public FastScroller(Context context, FastScrollRecyclerView fastScrollRecyclerView, AttributeSet attributeSet) {
        this.mAutoHideDelay = DEFAULT_AUTO_HIDE_DELAY;
        this.mAutoHideEnabled = true;
        Resources resources = context.getResources();
        this.mRecyclerView = fastScrollRecyclerView;
        this.mPopup = new FastScrollPopup(resources, fastScrollRecyclerView);
        this.mThumbHeight = Utils.toPixels(resources, 48.0f);
        this.mWidth = Utils.toPixels(resources, 8.0f);
        this.mTouchInset = Utils.toPixels(resources, -24.0f);
        this.mThumb = new Paint(1);
        this.mTrack = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.styleable.FastScrollRecyclerView}, 0, 0);
        try {
            this.mAutoHideEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FastScrollRecyclerView_fastScrollAutoHide, true);
            this.mAutoHideDelay = typedArrayObtainStyledAttributes.getInteger(R.styleable.FastScrollRecyclerView_fastScrollAutoHideDelay, DEFAULT_AUTO_HIDE_DELAY);
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.FastScrollRecyclerView_fastScrollTrackColor, 520093696);
            int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.FastScrollRecyclerView_fastScrollThumbColor, -16777216);
            int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.FastScrollRecyclerView_fastScrollPopupBgColor, -16777216);
            int color4 = typedArrayObtainStyledAttributes.getColor(R.styleable.FastScrollRecyclerView_fastScrollPopupTextColor, -1);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FastScrollRecyclerView_fastScrollPopupTextSize, Utils.toScreenPixels(resources, 56.0f));
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FastScrollRecyclerView_fastScrollPopupBackgroundSize, Utils.toPixels(resources, 88.0f));
            this.mTrack.setColor(color);
            this.mThumb.setColor(color2);
            this.mPopup.setBgColor(color3);
            this.mPopup.setTextColor(color4);
            this.mPopup.setTextSize(dimensionPixelSize);
            this.mPopup.setBackgroundSize(dimensionPixelSize2);
            typedArrayObtainStyledAttributes.recycle();
            this.mHideRunnable = new Runnable() { // from class: com.simplecityapps.recyclerview_fastscroll.views.FastScroller.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!FastScroller.this.mIsDragging) {
                        if (FastScroller.this.mAutoHideAnimator != null) {
                            FastScroller.this.mAutoHideAnimator.cancel();
                        }
                        FastScroller fastScroller = FastScroller.this;
                        FastScroller fastScroller2 = FastScroller.this;
                        int[] iArr = new int[1];
                        iArr[0] = (Utils.isRtl(FastScroller.this.mRecyclerView.getResources()) ? -1 : 1) * FastScroller.this.mWidth;
                        fastScroller.mAutoHideAnimator = ObjectAnimator.ofInt(fastScroller2, "offsetX", iArr);
                        FastScroller.this.mAutoHideAnimator.setInterpolator(new FastOutLinearInInterpolator());
                        FastScroller.this.mAutoHideAnimator.setDuration(200L);
                        FastScroller.this.mAutoHideAnimator.start();
                    }
                }
            };
            this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.simplecityapps.recyclerview_fastscroll.views.FastScroller.2
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    super.onScrolled(recyclerView, i, i2);
                    FastScroller.this.show();
                }
            });
            if (this.mAutoHideEnabled) {
                postAutoHideDelayed();
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public int getThumbHeight() {
        return this.mThumbHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isDragging() {
        return this.mIsDragging;
    }

    public void handleTouchEvent(MotionEvent motionEvent, int i, int i2, int i3, OnFastScrollStateChangeListener onFastScrollStateChangeListener) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(this.mRecyclerView.getContext());
        int action = motionEvent.getAction();
        int y = (int) motionEvent.getY();
        switch (action) {
            case 0:
                if (isNearPoint(i, i2)) {
                    this.mTouchOffset = i2 - this.mThumbPosition.y;
                    break;
                }
                break;
            case 1:
            case 3:
                this.mTouchOffset = 0;
                if (this.mIsDragging) {
                    this.mIsDragging = false;
                    this.mPopup.animateVisibility(false);
                    if (onFastScrollStateChangeListener != null) {
                        onFastScrollStateChangeListener.onFastScrollStop();
                        break;
                    }
                }
                break;
            case 2:
                if (!this.mIsDragging && isNearPoint(i, i2) && Math.abs(y - i2) > viewConfiguration.getScaledTouchSlop()) {
                    this.mRecyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                    this.mIsDragging = true;
                    this.mTouchOffset += i3 - i2;
                    this.mPopup.animateVisibility(true);
                    if (onFastScrollStateChangeListener != null) {
                        onFastScrollStateChangeListener.onFastScrollStart();
                    }
                }
                if (this.mIsDragging) {
                    int height = this.mRecyclerView.getHeight() - this.mThumbHeight;
                    String strScrollToPositionAtProgress = this.mRecyclerView.scrollToPositionAtProgress((Math.max(0, Math.min(height, y - this.mTouchOffset)) - 0) / (height - 0));
                    this.mPopup.setSectionName(strScrollToPositionAtProgress);
                    this.mPopup.animateVisibility(strScrollToPositionAtProgress.isEmpty() ? false : true);
                    this.mRecyclerView.invalidate(this.mPopup.updateFastScrollerBounds(this.mRecyclerView, this.mThumbPosition.y));
                    break;
                }
                break;
        }
    }

    public void draw(Canvas canvas) {
        if (this.mThumbPosition.x >= 0 && this.mThumbPosition.y >= 0) {
            canvas.drawRect(this.mThumbPosition.x + this.mOffset.x, (this.mThumbHeight / 2) + this.mOffset.y, this.mThumbPosition.x + this.mOffset.x + this.mWidth, (this.mRecyclerView.getHeight() + this.mOffset.y) - (this.mThumbHeight / 2), this.mTrack);
            canvas.drawRect(this.mThumbPosition.x + this.mOffset.x, this.mThumbPosition.y + this.mOffset.y, this.mThumbPosition.x + this.mOffset.x + this.mWidth, this.mThumbPosition.y + this.mOffset.y + this.mThumbHeight, this.mThumb);
            this.mPopup.draw(canvas);
        }
    }

    private boolean isNearPoint(int i, int i2) {
        this.mTmpRect.set(this.mThumbPosition.x, this.mThumbPosition.y, this.mThumbPosition.x + this.mWidth, this.mThumbPosition.y + this.mThumbHeight);
        this.mTmpRect.inset(this.mTouchInset, this.mTouchInset);
        return this.mTmpRect.contains(i, i2);
    }

    public void setThumbPosition(int i, int i2) {
        if (this.mThumbPosition.x != i || this.mThumbPosition.y != i2) {
            this.mInvalidateRect.set(this.mThumbPosition.x + this.mOffset.x, this.mOffset.y, this.mThumbPosition.x + this.mOffset.x + this.mWidth, this.mRecyclerView.getHeight() + this.mOffset.y);
            this.mThumbPosition.set(i, i2);
            this.mInvalidateTmpRect.set(this.mThumbPosition.x + this.mOffset.x, this.mOffset.y, this.mThumbPosition.x + this.mOffset.x + this.mWidth, this.mRecyclerView.getHeight() + this.mOffset.y);
            this.mInvalidateRect.union(this.mInvalidateTmpRect);
            this.mRecyclerView.invalidate(this.mInvalidateRect);
        }
    }

    public void setOffset(int i, int i2) {
        if (this.mOffset.x != i || this.mOffset.y != i2) {
            this.mInvalidateRect.set(this.mThumbPosition.x + this.mOffset.x, this.mOffset.y, this.mThumbPosition.x + this.mOffset.x + this.mWidth, this.mRecyclerView.getHeight() + this.mOffset.y);
            this.mOffset.set(i, i2);
            this.mInvalidateTmpRect.set(this.mThumbPosition.x + this.mOffset.x, this.mOffset.y, this.mThumbPosition.x + this.mOffset.x + this.mWidth, this.mRecyclerView.getHeight() + this.mOffset.y);
            this.mInvalidateRect.union(this.mInvalidateTmpRect);
            this.mRecyclerView.invalidate(this.mInvalidateRect);
        }
    }

    public void setOffsetX(int i) {
        setOffset(i, this.mOffset.y);
    }

    public int getOffsetX() {
        return this.mOffset.x;
    }

    public void show() {
        if (!this.mAnimatingShow) {
            if (this.mAutoHideAnimator != null) {
                this.mAutoHideAnimator.cancel();
            }
            this.mAutoHideAnimator = ObjectAnimator.ofInt(this, "offsetX", 0);
            this.mAutoHideAnimator.setInterpolator(new LinearOutSlowInInterpolator());
            this.mAutoHideAnimator.setDuration(150L);
            this.mAutoHideAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.simplecityapps.recyclerview_fastscroll.views.FastScroller.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    FastScroller.this.mAnimatingShow = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    FastScroller.this.mAnimatingShow = false;
                }
            });
            this.mAnimatingShow = true;
            this.mAutoHideAnimator.start();
        }
        if (this.mAutoHideEnabled) {
            postAutoHideDelayed();
        } else {
            cancelAutoHide();
        }
    }

    protected void postAutoHideDelayed() {
        if (this.mRecyclerView != null) {
            cancelAutoHide();
            this.mRecyclerView.postDelayed(this.mHideRunnable, this.mAutoHideDelay);
        }
    }

    protected void cancelAutoHide() {
        if (this.mRecyclerView != null) {
            this.mRecyclerView.removeCallbacks(this.mHideRunnable);
        }
    }

    public void setThumbColor(@ColorInt int i) {
        this.mThumb.setColor(i);
        this.mRecyclerView.invalidate(this.mInvalidateRect);
    }

    public void setTrackColor(@ColorInt int i) {
        this.mTrack.setColor(i);
        this.mRecyclerView.invalidate(this.mInvalidateRect);
    }

    public void setPopupBgColor(@ColorInt int i) {
        this.mPopup.setBgColor(i);
    }

    public void setPopupTextColor(@ColorInt int i) {
        this.mPopup.setTextColor(i);
    }

    public void setPopupTypeface(Typeface typeface) {
        this.mPopup.setTypeface(typeface);
    }

    public void setPopupTextSize(int i) {
        this.mPopup.setTextSize(i);
    }

    public void setAutoHideDelay(int i) {
        this.mAutoHideDelay = i;
        if (this.mAutoHideEnabled) {
            postAutoHideDelayed();
        }
    }

    public void setAutoHideEnabled(boolean z) {
        this.mAutoHideEnabled = z;
        if (z) {
            postAutoHideDelayed();
        } else {
            cancelAutoHide();
        }
    }
}
