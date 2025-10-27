package com.simplecityapps.recyclerview_fastscroll.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.simplecityapps.recyclerview_fastscroll.interfaces.OnFastScrollStateChangeListener;
import com.simplecityapps.recyclerview_fastscroll.utils.Utils;

@TargetApi(11)
/* loaded from: classes.dex */
public class FastScrollRecyclerView extends RecyclerView implements RecyclerView.OnItemTouchListener {
    private int mDownX;
    private int mDownY;
    private int mLastY;
    private ScrollPositionState mScrollPosState;
    private FastScroller mScrollbar;
    private OnFastScrollStateChangeListener mStateChangeListener;

    public static class ScrollPositionState {
        public int rowHeight;
        public int rowIndex;
        public int rowTopOffset;
    }

    public interface SectionedAdapter {
        @NonNull
        String getSectionName(int i);
    }

    public FastScrollRecyclerView(Context context) {
        this(context, null);
    }

    public FastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FastScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScrollPosState = new ScrollPositionState();
        this.mScrollbar = new FastScroller(context, this, attributeSet);
    }

    public int getScrollBarWidth() {
        return this.mScrollbar.getWidth();
    }

    public int getScrollBarThumbHeight() {
        return this.mScrollbar.getThumbHeight();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        addOnItemTouchListener(this);
    }

    @Override // android.support.v7.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        return handleTouchEvent(motionEvent);
    }

    @Override // android.support.v7.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        handleTouchEvent(motionEvent);
    }

    private boolean handleTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        switch (action) {
            case 0:
                this.mDownX = x;
                this.mLastY = y;
                this.mDownY = y;
                this.mScrollbar.handleTouchEvent(motionEvent, this.mDownX, this.mDownY, this.mLastY, this.mStateChangeListener);
                break;
            case 1:
            case 3:
                this.mScrollbar.handleTouchEvent(motionEvent, this.mDownX, this.mDownY, this.mLastY, this.mStateChangeListener);
                break;
            case 2:
                this.mLastY = y;
                this.mScrollbar.handleTouchEvent(motionEvent, this.mDownX, this.mDownY, this.mLastY, this.mStateChangeListener);
                break;
        }
        return this.mScrollbar.isDragging();
    }

    @Override // android.support.v7.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    protected int getAvailableScrollHeight(int i, int i2, int i3) {
        return (((getPaddingTop() + i3) + (i * i2)) + getPaddingBottom()) - getHeight();
    }

    protected int getAvailableScrollBarHeight() {
        return getHeight() - this.mScrollbar.getThumbHeight();
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        onUpdateScrollbar();
        this.mScrollbar.draw(canvas);
    }

    protected void synchronizeScrollBarThumbOffsetToViewScroll(ScrollPositionState scrollPositionState, int i, int i2) {
        int width;
        int availableScrollHeight = getAvailableScrollHeight(i, scrollPositionState.rowHeight, i2);
        int availableScrollBarHeight = getAvailableScrollBarHeight();
        if (availableScrollHeight <= 0) {
            this.mScrollbar.setThumbPosition(-1, -1);
            return;
        }
        int paddingTop = (int) (((((getPaddingTop() + i2) + (scrollPositionState.rowIndex * scrollPositionState.rowHeight)) - scrollPositionState.rowTopOffset) / availableScrollHeight) * availableScrollBarHeight);
        if (Utils.isRtl(getResources())) {
            width = 0;
        } else {
            width = getWidth() - this.mScrollbar.getWidth();
        }
        this.mScrollbar.setThumbPosition(width, paddingTop);
    }

    public String scrollToPositionAtProgress(float f) {
        int spanCount;
        int iCeil;
        int itemCount = getAdapter().getItemCount();
        if (itemCount == 0) {
            return "";
        }
        if (!(getLayoutManager() instanceof GridLayoutManager)) {
            spanCount = 1;
            iCeil = itemCount;
        } else {
            spanCount = ((GridLayoutManager) getLayoutManager()).getSpanCount();
            iCeil = (int) Math.ceil(itemCount / spanCount);
        }
        stopScroll();
        getCurScrollState(this.mScrollPosState);
        float f2 = itemCount * f;
        int availableScrollHeight = (int) (getAvailableScrollHeight(iCeil, this.mScrollPosState.rowHeight, 0) * f);
        ((LinearLayoutManager) getLayoutManager()).scrollToPositionWithOffset((spanCount * availableScrollHeight) / this.mScrollPosState.rowHeight, -(availableScrollHeight % this.mScrollPosState.rowHeight));
        if (!(getAdapter() instanceof SectionedAdapter)) {
            return "";
        }
        return ((SectionedAdapter) getAdapter()).getSectionName((int) (f == 1.0f ? f2 - 1.0f : f2));
    }

    public void onUpdateScrollbar() {
        if (getAdapter() != null) {
            int itemCount = getAdapter().getItemCount();
            int iCeil = getLayoutManager() instanceof GridLayoutManager ? (int) Math.ceil(itemCount / ((GridLayoutManager) getLayoutManager()).getSpanCount()) : itemCount;
            if (iCeil == 0) {
                this.mScrollbar.setThumbPosition(-1, -1);
                return;
            }
            getCurScrollState(this.mScrollPosState);
            if (this.mScrollPosState.rowIndex < 0) {
                this.mScrollbar.setThumbPosition(-1, -1);
            } else {
                synchronizeScrollBarThumbOffsetToViewScroll(this.mScrollPosState, iCeil, 0);
            }
        }
    }

    private void getCurScrollState(ScrollPositionState scrollPositionState) {
        scrollPositionState.rowIndex = -1;
        scrollPositionState.rowTopOffset = -1;
        scrollPositionState.rowHeight = -1;
        if (getAdapter().getItemCount() != 0 && getChildCount() != 0) {
            View childAt = getChildAt(0);
            scrollPositionState.rowIndex = getChildAdapterPosition(childAt);
            if (getLayoutManager() instanceof GridLayoutManager) {
                scrollPositionState.rowIndex /= ((GridLayoutManager) getLayoutManager()).getSpanCount();
            }
            scrollPositionState.rowTopOffset = getLayoutManager().getDecoratedTop(childAt);
            scrollPositionState.rowHeight = childAt.getHeight();
        }
    }

    public void setThumbColor(@ColorInt int i) {
        this.mScrollbar.setThumbColor(i);
    }

    public void setTrackColor(@ColorInt int i) {
        this.mScrollbar.setTrackColor(i);
    }

    public void setPopupBgColor(@ColorInt int i) {
        this.mScrollbar.setPopupBgColor(i);
    }

    public void setPopupTextColor(@ColorInt int i) {
        this.mScrollbar.setPopupTextColor(i);
    }

    public void setPopupTextSize(int i) {
        this.mScrollbar.setPopupTextSize(i);
    }

    public void setPopUpTypeface(Typeface typeface) {
        this.mScrollbar.setPopupTypeface(typeface);
    }

    public void setAutoHideDelay(int i) {
        this.mScrollbar.setAutoHideDelay(i);
    }

    public void setAutoHideEnabled(boolean z) {
        this.mScrollbar.setAutoHideEnabled(z);
    }

    public void setStateChangeListener(OnFastScrollStateChangeListener onFastScrollStateChangeListener) {
        this.mStateChangeListener = onFastScrollStateChangeListener;
    }
}
