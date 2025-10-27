package com.recyclerviewpager;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.os.Build;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.v7.widget.ActivityChooserView;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@TargetApi(10)
/* loaded from: classes.dex */
public class RecyclerViewPager extends RecyclerView {
    View mCurView;
    int mFirstTopWhenDragging;
    int mFisrtLeftWhenDragging;
    private float mFlingFactor;
    private boolean mHasCalledOnPageChanged;
    int mMaxLeftWhenDragging;
    int mMaxTopWhenDragging;
    int mMinLeftWhenDragging;
    int mMinTopWhenDragging;
    boolean mNeedAdjust;
    private List<OnPageChangedListener> mOnPageChangedListeners;
    private int mPositionBeforeScroll;
    private int mPositionOnTouchDown;
    private boolean mSinglePageFling;
    private int mSmoothScrollTargetPosition;
    private float mTouchSpan;
    private float mTriggerOffset;
    private RecyclerViewPagerAdapter<?> mViewPagerAdapter;
    private boolean reverseLayout;

    public interface OnPageChangedListener {
        void OnPageChanged(int i, int i2);
    }

    public RecyclerViewPager(Context context) {
        this(context, null);
    }

    public RecyclerViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTriggerOffset = 0.25f;
        this.mFlingFactor = 0.15f;
        this.mSmoothScrollTargetPosition = -1;
        this.mPositionBeforeScroll = -1;
        this.mMaxLeftWhenDragging = Integer.MIN_VALUE;
        this.mMinLeftWhenDragging = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mMaxTopWhenDragging = Integer.MIN_VALUE;
        this.mMinTopWhenDragging = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.mPositionOnTouchDown = -1;
        this.mHasCalledOnPageChanged = true;
        this.reverseLayout = false;
        initAttrs(context, attributeSet, i);
        setNestedScrollingEnabled(false);
    }

    private void initAttrs(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.styleable.RecyclerViewPager}, i, 0);
        this.mFlingFactor = typedArrayObtainStyledAttributes.getFloat(R.styleable.RecyclerViewPager_rvp_flingFactor, 0.15f);
        this.mTriggerOffset = typedArrayObtainStyledAttributes.getFloat(R.styleable.RecyclerViewPager_rvp_triggerOffset, 0.25f);
        this.mSinglePageFling = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RecyclerViewPager_rvp_singlePageFling, this.mSinglePageFling);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setFlingFactor(float f) {
        this.mFlingFactor = f;
    }

    public float getFlingFactor() {
        return this.mFlingFactor;
    }

    public void setTriggerOffset(float f) {
        this.mTriggerOffset = f;
    }

    public float getTriggerOffset() {
        return this.mTriggerOffset;
    }

    public void setSinglePageFling(boolean z) {
        this.mSinglePageFling = z;
    }

    public boolean isSinglePageFling() {
        return this.mSinglePageFling;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        try {
            Field declaredField = parcelable.getClass().getDeclaredField("mLayoutState");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(parcelable);
            Field declaredField2 = obj.getClass().getDeclaredField("mAnchorOffset");
            Field declaredField3 = obj.getClass().getDeclaredField("mAnchorPosition");
            declaredField3.setAccessible(true);
            declaredField2.setAccessible(true);
            if (declaredField2.getInt(obj) > 0) {
                declaredField3.set(obj, Integer.valueOf(declaredField3.getInt(obj) - 1));
            } else if (declaredField2.getInt(obj) < 0) {
                declaredField3.set(obj, Integer.valueOf(declaredField3.getInt(obj) + 1));
            }
            declaredField2.setInt(obj, 0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        this.mViewPagerAdapter = ensureRecyclerViewPagerAdapter(adapter);
        super.setAdapter(this.mViewPagerAdapter);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void swapAdapter(RecyclerView.Adapter adapter, boolean z) {
        this.mViewPagerAdapter = ensureRecyclerViewPagerAdapter(adapter);
        super.swapAdapter(this.mViewPagerAdapter, z);
    }

    @Override // android.support.v7.widget.RecyclerView
    public RecyclerView.Adapter getAdapter() {
        if (this.mViewPagerAdapter != null) {
            return this.mViewPagerAdapter.mAdapter;
        }
        return null;
    }

    public RecyclerViewPagerAdapter getWrapperAdapter() {
        return this.mViewPagerAdapter;
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        if (layoutManager instanceof LinearLayoutManager) {
            this.reverseLayout = ((LinearLayoutManager) layoutManager).getReverseLayout();
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        boolean zFling = super.fling((int) (i * this.mFlingFactor), (int) (i2 * this.mFlingFactor));
        if (zFling) {
            if (getLayoutManager().canScrollHorizontally()) {
                adjustPositionX(i);
            } else {
                adjustPositionY(i2);
            }
        }
        return zFling;
    }

    @Override // android.support.v7.widget.RecyclerView
    public void smoothScrollToPosition(int i) {
        this.mPositionBeforeScroll = getCurrentPosition();
        this.mSmoothScrollTargetPosition = i;
        if (getLayoutManager() != null && (getLayoutManager() instanceof LinearLayoutManager)) {
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(getContext()) { // from class: com.recyclerviewpager.RecyclerViewPager.1
                @Override // android.support.v7.widget.LinearSmoothScroller
                public PointF computeScrollVectorForPosition(int i2) {
                    if (getLayoutManager() == null) {
                        return null;
                    }
                    return ((LinearLayoutManager) getLayoutManager()).computeScrollVectorForPosition(i2);
                }

                @Override // android.support.v7.widget.LinearSmoothScroller, android.support.v7.widget.RecyclerView.SmoothScroller
                protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    int rightDecorationWidth;
                    int bottomDecorationHeight;
                    if (getLayoutManager() != null) {
                        int iCalculateDxToMakeVisible = calculateDxToMakeVisible(view, getHorizontalSnapPreference());
                        int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
                        if (iCalculateDxToMakeVisible > 0) {
                            rightDecorationWidth = iCalculateDxToMakeVisible - getLayoutManager().getLeftDecorationWidth(view);
                        } else {
                            rightDecorationWidth = iCalculateDxToMakeVisible + getLayoutManager().getRightDecorationWidth(view);
                        }
                        if (iCalculateDyToMakeVisible > 0) {
                            bottomDecorationHeight = iCalculateDyToMakeVisible - getLayoutManager().getTopDecorationHeight(view);
                        } else {
                            bottomDecorationHeight = getLayoutManager().getBottomDecorationHeight(view) + iCalculateDyToMakeVisible;
                        }
                        int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((rightDecorationWidth * rightDecorationWidth) + (bottomDecorationHeight * bottomDecorationHeight)));
                        if (iCalculateTimeForDeceleration > 0) {
                            action.update(-rightDecorationWidth, -bottomDecorationHeight, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                        }
                    }
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            if (i != -1) {
                getLayoutManager().startSmoothScroll(linearSmoothScroller);
                return;
            }
            return;
        }
        super.smoothScrollToPosition(i);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void scrollToPosition(int i) {
        this.mPositionBeforeScroll = getCurrentPosition();
        this.mSmoothScrollTargetPosition = i;
        super.scrollToPosition(i);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.recyclerviewpager.RecyclerViewPager.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT < 16) {
                    RecyclerViewPager.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                } else {
                    RecyclerViewPager.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                if (RecyclerViewPager.this.mSmoothScrollTargetPosition >= 0 && RecyclerViewPager.this.mSmoothScrollTargetPosition < RecyclerViewPager.this.getItemCount() && RecyclerViewPager.this.mOnPageChangedListeners != null) {
                    for (OnPageChangedListener onPageChangedListener : RecyclerViewPager.this.mOnPageChangedListeners) {
                        if (onPageChangedListener != null) {
                            onPageChangedListener.OnPageChanged(RecyclerViewPager.this.mPositionBeforeScroll, RecyclerViewPager.this.getCurrentPosition());
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getItemCount() {
        if (this.mViewPagerAdapter == null) {
            return 0;
        }
        return this.mViewPagerAdapter.getItemCount();
    }

    public int getCurrentPosition() {
        int centerYChildPosition;
        if (getLayoutManager().canScrollHorizontally()) {
            centerYChildPosition = ViewUtils.getCenterXChildPosition(this);
        } else {
            centerYChildPosition = ViewUtils.getCenterYChildPosition(this);
        }
        if (centerYChildPosition < 0) {
            return this.mSmoothScrollTargetPosition;
        }
        return centerYChildPosition;
    }

    protected void adjustPositionX(int i) {
        View centerXChild;
        if (this.reverseLayout) {
            i *= -1;
        }
        if (getChildCount() > 0) {
            int centerXChildPosition = ViewUtils.getCenterXChildPosition(this);
            int flingCount = getFlingCount(i, (getWidth() - getPaddingLeft()) - getPaddingRight());
            int i2 = centerXChildPosition + flingCount;
            if (this.mSinglePageFling) {
                int iMax = Math.max(-1, Math.min(1, flingCount));
                i2 = iMax == 0 ? centerXChildPosition : iMax + this.mPositionOnTouchDown;
            }
            int iMin = Math.min(Math.max(i2, 0), getItemCount() - 1);
            if (iMin == centerXChildPosition && ((!this.mSinglePageFling || this.mPositionOnTouchDown == centerXChildPosition) && (centerXChild = ViewUtils.getCenterXChild(this)) != null)) {
                if (this.mTouchSpan > centerXChild.getWidth() * this.mTriggerOffset * this.mTriggerOffset && iMin != 0) {
                    iMin = !this.reverseLayout ? iMin - 1 : iMin + 1;
                } else if (this.mTouchSpan < centerXChild.getWidth() * (-this.mTriggerOffset) && iMin != getItemCount() - 1) {
                    iMin = !this.reverseLayout ? iMin + 1 : iMin - 1;
                }
            }
            smoothScrollToPosition(safeTargetPosition(iMin, getItemCount()));
        }
    }

    public void addOnPageChangedListener(OnPageChangedListener onPageChangedListener) {
        if (this.mOnPageChangedListeners == null) {
            this.mOnPageChangedListeners = new ArrayList();
        }
        this.mOnPageChangedListeners.add(onPageChangedListener);
    }

    public void removeOnPageChangedListener(OnPageChangedListener onPageChangedListener) {
        if (this.mOnPageChangedListeners != null) {
            this.mOnPageChangedListeners.remove(onPageChangedListener);
        }
    }

    public void clearOnPageChangedListeners() {
        if (this.mOnPageChangedListeners != null) {
            this.mOnPageChangedListeners.clear();
        }
    }

    protected void adjustPositionY(int i) {
        View centerYChild;
        if (this.reverseLayout) {
            i *= -1;
        }
        if (getChildCount() > 0) {
            int centerYChildPosition = ViewUtils.getCenterYChildPosition(this);
            int flingCount = getFlingCount(i, (getHeight() - getPaddingTop()) - getPaddingBottom());
            int i2 = centerYChildPosition + flingCount;
            if (this.mSinglePageFling) {
                int iMax = Math.max(-1, Math.min(1, flingCount));
                i2 = iMax == 0 ? centerYChildPosition : iMax + this.mPositionOnTouchDown;
            }
            int iMin = Math.min(Math.max(i2, 0), getItemCount() - 1);
            if (iMin == centerYChildPosition && ((!this.mSinglePageFling || this.mPositionOnTouchDown == centerYChildPosition) && (centerYChild = ViewUtils.getCenterYChild(this)) != null)) {
                if (this.mTouchSpan > centerYChild.getHeight() * this.mTriggerOffset && iMin != 0) {
                    iMin = !this.reverseLayout ? iMin - 1 : iMin + 1;
                } else if (this.mTouchSpan < centerYChild.getHeight() * (-this.mTriggerOffset) && iMin != getItemCount() - 1) {
                    iMin = !this.reverseLayout ? iMin + 1 : iMin - 1;
                }
            }
            smoothScrollToPosition(safeTargetPosition(iMin, getItemCount()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int centerYChildPosition;
        if (motionEvent.getAction() == 0 && getLayoutManager() != null) {
            if (getLayoutManager().canScrollHorizontally()) {
                centerYChildPosition = ViewUtils.getCenterXChildPosition(this);
            } else {
                centerYChildPosition = ViewUtils.getCenterYChildPosition(this);
            }
            this.mPositionOnTouchDown = centerYChildPosition;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2 && this.mCurView != null) {
            this.mMaxLeftWhenDragging = Math.max(this.mCurView.getLeft(), this.mMaxLeftWhenDragging);
            this.mMaxTopWhenDragging = Math.max(this.mCurView.getTop(), this.mMaxTopWhenDragging);
            this.mMinLeftWhenDragging = Math.min(this.mCurView.getLeft(), this.mMinLeftWhenDragging);
            this.mMinTopWhenDragging = Math.min(this.mCurView.getTop(), this.mMinTopWhenDragging);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 1) {
            this.mNeedAdjust = true;
            this.mCurView = getLayoutManager().canScrollHorizontally() ? ViewUtils.getCenterXChild(this) : ViewUtils.getCenterYChild(this);
            if (this.mCurView != null) {
                if (this.mHasCalledOnPageChanged) {
                    this.mPositionBeforeScroll = getChildLayoutPosition(this.mCurView);
                    this.mHasCalledOnPageChanged = false;
                }
                this.mFisrtLeftWhenDragging = this.mCurView.getLeft();
                this.mFirstTopWhenDragging = this.mCurView.getTop();
            } else {
                this.mPositionBeforeScroll = -1;
            }
            this.mTouchSpan = 0.0f;
            return;
        }
        if (i == 2) {
            this.mNeedAdjust = false;
            if (this.mCurView != null) {
                if (getLayoutManager().canScrollHorizontally()) {
                    this.mTouchSpan = this.mCurView.getLeft() - this.mFisrtLeftWhenDragging;
                } else {
                    this.mTouchSpan = this.mCurView.getTop() - this.mFirstTopWhenDragging;
                }
            } else {
                this.mTouchSpan = 0.0f;
            }
            this.mCurView = null;
            return;
        }
        if (i == 0) {
            if (this.mNeedAdjust) {
                int centerXChildPosition = getLayoutManager().canScrollHorizontally() ? ViewUtils.getCenterXChildPosition(this) : ViewUtils.getCenterYChildPosition(this);
                if (this.mCurView != null) {
                    centerXChildPosition = getChildAdapterPosition(this.mCurView);
                    if (getLayoutManager().canScrollHorizontally()) {
                        int left = this.mCurView.getLeft() - this.mFisrtLeftWhenDragging;
                        if (left > this.mCurView.getWidth() * this.mTriggerOffset && this.mCurView.getLeft() >= this.mMaxLeftWhenDragging) {
                            centerXChildPosition = !this.reverseLayout ? centerXChildPosition - 1 : centerXChildPosition + 1;
                        } else if (left < this.mCurView.getWidth() * (-this.mTriggerOffset) && this.mCurView.getLeft() <= this.mMinLeftWhenDragging) {
                            centerXChildPosition = !this.reverseLayout ? centerXChildPosition + 1 : centerXChildPosition - 1;
                        }
                    } else {
                        int top = this.mCurView.getTop() - this.mFirstTopWhenDragging;
                        if (top > this.mCurView.getHeight() * this.mTriggerOffset && this.mCurView.getTop() >= this.mMaxTopWhenDragging) {
                            centerXChildPosition = !this.reverseLayout ? centerXChildPosition - 1 : centerXChildPosition + 1;
                        } else if (top < this.mCurView.getHeight() * (-this.mTriggerOffset) && this.mCurView.getTop() <= this.mMinTopWhenDragging) {
                            centerXChildPosition = !this.reverseLayout ? centerXChildPosition + 1 : centerXChildPosition - 1;
                        }
                    }
                }
                smoothScrollToPosition(safeTargetPosition(centerXChildPosition, getItemCount()));
                this.mCurView = null;
            } else if (this.mSmoothScrollTargetPosition != this.mPositionBeforeScroll) {
                if (this.mOnPageChangedListeners != null) {
                    for (OnPageChangedListener onPageChangedListener : this.mOnPageChangedListeners) {
                        if (onPageChangedListener != null) {
                            onPageChangedListener.OnPageChanged(this.mPositionBeforeScroll, this.mSmoothScrollTargetPosition);
                        }
                    }
                }
                this.mHasCalledOnPageChanged = true;
                this.mPositionBeforeScroll = this.mSmoothScrollTargetPosition;
            }
            this.mMaxLeftWhenDragging = Integer.MIN_VALUE;
            this.mMinLeftWhenDragging = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
            this.mMaxTopWhenDragging = Integer.MIN_VALUE;
            this.mMinTopWhenDragging = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
    }

    @NonNull
    protected RecyclerViewPagerAdapter ensureRecyclerViewPagerAdapter(RecyclerView.Adapter adapter) {
        return adapter instanceof RecyclerViewPagerAdapter ? (RecyclerViewPagerAdapter) adapter : new RecyclerViewPagerAdapter(this, adapter);
    }

    private int getFlingCount(int i, int i2) {
        if (i == 0) {
            return 0;
        }
        return (int) ((i > 0 ? 1 : -1) * Math.ceil((((r0 * i) * this.mFlingFactor) / i2) - this.mTriggerOffset));
    }

    private int safeTargetPosition(int i, int i2) {
        if (i < 0) {
            return 0;
        }
        if (i >= i2) {
            return i2 - 1;
        }
        return i;
    }
}
