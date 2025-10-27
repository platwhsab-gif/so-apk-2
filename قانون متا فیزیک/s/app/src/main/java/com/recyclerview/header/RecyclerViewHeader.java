package com.recyclerview.header;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(11)
/* loaded from: classes.dex */
public class RecyclerViewHeader extends RelativeLayout {
    private int downTranslation;
    private boolean hidden;
    private int intendedVisibility;
    private boolean isAttachedToRecycler;
    private boolean isVertical;
    private LayoutManagerDelegate layoutManager;
    private RecyclerViewDelegate recyclerView;
    private boolean recyclerWantsTouch;

    @Retention(RetentionPolicy.SOURCE)
    private @interface Visibility {
    }

    public RecyclerViewHeader(Context context) {
        super(context);
        this.intendedVisibility = 0;
        this.hidden = false;
    }

    public RecyclerViewHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.intendedVisibility = 0;
        this.hidden = false;
    }

    public RecyclerViewHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.intendedVisibility = 0;
        this.hidden = false;
    }

    public final void attachTo(@NonNull final RecyclerView recyclerView) {
        validate(recyclerView);
        this.recyclerView = RecyclerViewDelegate.with(recyclerView);
        this.layoutManager = LayoutManagerDelegate.with(recyclerView.getLayoutManager());
        this.isVertical = this.layoutManager.isVertical();
        this.isAttachedToRecycler = true;
        this.recyclerView.setHeaderDecoration(new HeaderItemDecoration());
        this.recyclerView.setOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.recyclerview.header.RecyclerViewHeader.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                RecyclerViewHeader.this.onScrollChanged();
            }
        });
        this.recyclerView.setOnChildAttachListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.recyclerview.header.RecyclerViewHeader.2
            @Override // android.support.v7.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
            }

            @Override // android.support.v7.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                recyclerView.post(new Runnable() { // from class: com.recyclerview.header.RecyclerViewHeader.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RecyclerViewHeader.this.recyclerView.invalidateItemDecorations();
                        RecyclerViewHeader.this.onScrollChanged();
                    }
                });
            }
        });
    }

    public final void detach() {
        if (this.isAttachedToRecycler) {
            this.isAttachedToRecycler = false;
            this.recyclerWantsTouch = false;
            this.recyclerView.reset();
            this.recyclerView = null;
            this.layoutManager = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScrollChanged() {
        this.hidden = this.recyclerView.hasItems() && !this.layoutManager.isFirstRowVisible();
        super.setVisibility(this.hidden ? 4 : this.intendedVisibility);
        if (!this.hidden) {
            int iCalculateTranslation = calculateTranslation();
            if (this.isVertical) {
                setTranslationY(iCalculateTranslation);
            } else {
                setTranslationX(iCalculateTranslation);
            }
        }
    }

    private int calculateTranslation() {
        return (this.layoutManager.isReversed() ? this.recyclerView.getTranslationBase(this.isVertical) : 0) - this.recyclerView.getScrollOffset(this.isVertical);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        this.intendedVisibility = i;
        if (!this.hidden) {
            super.setVisibility(this.intendedVisibility);
        }
    }

    public void setVisibility(boolean z) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    @Override // android.view.View
    public final int getVisibility() {
        return this.intendedVisibility;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = 0;
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.isAttachedToRecycler) {
            if (getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                i5 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                i6 = marginLayoutParams.rightMargin + marginLayoutParams.leftMargin;
            } else {
                i5 = 0;
            }
            this.recyclerView.onHeaderSizeChanged(i5 + getHeight(), i6 + getWidth());
            onScrollChanged();
        }
    }

    @Override // android.view.ViewGroup
    @CallSuper
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.recyclerWantsTouch = this.isAttachedToRecycler && this.recyclerView.onInterceptTouchEvent(motionEvent);
        if (this.recyclerWantsTouch && motionEvent.getAction() == 2) {
            this.downTranslation = calculateTranslation();
        }
        return this.recyclerWantsTouch || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @CallSuper
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.recyclerWantsTouch) {
            int iCalculateTranslation = this.downTranslation - calculateTranslation();
            this.recyclerView.onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getX() - (this.isVertical ? 0 : iCalculateTranslation), motionEvent.getY() - (this.isVertical ? iCalculateTranslation : 0), motionEvent.getMetaState()));
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    private void validate(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() == null) {
            throw new IllegalStateException("Be sure to attach RecyclerViewHeader after setting your RecyclerView's LayoutManager.");
        }
    }

    private class HeaderItemDecoration extends RecyclerView.ItemDecoration {
        private int firstRowSpan;
        private int headerHeight;
        private int headerWidth;

        HeaderItemDecoration() {
            this.firstRowSpan = RecyclerViewHeader.this.layoutManager.getFirstRowSpan();
        }

        public void setWidth(int i) {
            this.headerWidth = i;
        }

        public void setHeight(int i) {
            this.headerHeight = i;
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i = 0;
            super.getItemOffsets(rect, view, recyclerView, state);
            boolean z = recyclerView.getChildLayoutPosition(view) < this.firstRowSpan;
            int i2 = (z && RecyclerViewHeader.this.isVertical) ? this.headerHeight : 0;
            if (z && !RecyclerViewHeader.this.isVertical) {
                i = this.headerWidth;
            }
            if (RecyclerViewHeader.this.layoutManager.isReversed()) {
                rect.bottom = i2;
                rect.right = i;
            } else {
                rect.top = i2;
                rect.left = i;
            }
        }
    }

    private static class RecyclerViewDelegate {
        private HeaderItemDecoration decoration;
        private RecyclerView.OnChildAttachStateChangeListener onChildAttachListener;
        private RecyclerView.OnScrollListener onScrollListener;

        @NonNull
        private final RecyclerView recyclerView;

        private RecyclerViewDelegate(@NonNull RecyclerView recyclerView) {
            this.recyclerView = recyclerView;
        }

        public static RecyclerViewDelegate with(@NonNull RecyclerView recyclerView) {
            return new RecyclerViewDelegate(recyclerView);
        }

        final void onHeaderSizeChanged(int i, int i2) {
            if (this.decoration != null) {
                this.decoration.setHeight(i);
                this.decoration.setWidth(i2);
                this.recyclerView.post(new Runnable() { // from class: com.recyclerview.header.RecyclerViewHeader.RecyclerViewDelegate.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RecyclerViewDelegate.this.invalidateItemDecorations();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void invalidateItemDecorations() {
            if (!this.recyclerView.isComputingLayout()) {
                this.recyclerView.invalidateItemDecorations();
            }
        }

        final int getScrollOffset(boolean z) {
            return z ? this.recyclerView.computeVerticalScrollOffset() : this.recyclerView.computeHorizontalScrollOffset();
        }

        final int getTranslationBase(boolean z) {
            if (z) {
                return this.recyclerView.computeVerticalScrollRange() - this.recyclerView.getHeight();
            }
            return this.recyclerView.computeHorizontalScrollRange() - this.recyclerView.getWidth();
        }

        final boolean hasItems() {
            return (this.recyclerView.getAdapter() == null || this.recyclerView.getAdapter().getItemCount() == 0) ? false : true;
        }

        final void setHeaderDecoration(HeaderItemDecoration headerItemDecoration) {
            clearHeaderDecoration();
            this.decoration = headerItemDecoration;
            this.recyclerView.addItemDecoration(this.decoration, 0);
        }

        final void clearHeaderDecoration() {
            if (this.decoration != null) {
                this.recyclerView.removeItemDecoration(this.decoration);
                this.decoration = null;
            }
        }

        final void setOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
            clearOnScrollListener();
            this.onScrollListener = onScrollListener;
            this.recyclerView.addOnScrollListener(this.onScrollListener);
        }

        final void clearOnScrollListener() {
            if (this.onScrollListener != null) {
                this.recyclerView.removeOnScrollListener(this.onScrollListener);
                this.onScrollListener = null;
            }
        }

        final void setOnChildAttachListener(RecyclerView.OnChildAttachStateChangeListener onChildAttachStateChangeListener) {
            clearOnChildAttachListener();
            this.onChildAttachListener = onChildAttachStateChangeListener;
            this.recyclerView.addOnChildAttachStateChangeListener(this.onChildAttachListener);
        }

        final void clearOnChildAttachListener() {
            if (this.onChildAttachListener != null) {
                this.recyclerView.removeOnChildAttachStateChangeListener(this.onChildAttachListener);
                this.onChildAttachListener = null;
            }
        }

        final void reset() {
            clearHeaderDecoration();
            clearOnScrollListener();
            clearOnChildAttachListener();
        }

        boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return this.recyclerView.onInterceptTouchEvent(motionEvent);
        }

        boolean onTouchEvent(MotionEvent motionEvent) {
            return this.recyclerView.onTouchEvent(motionEvent);
        }
    }

    private static class LayoutManagerDelegate {

        @Nullable
        private final GridLayoutManager grid;

        @Nullable
        private final LinearLayoutManager linear;

        @Nullable
        private final StaggeredGridLayoutManager staggeredGrid;

        private LayoutManagerDelegate(@NonNull RecyclerView.LayoutManager layoutManager) {
            Class<?> cls = layoutManager.getClass();
            if (cls == LinearLayoutManager.class) {
                this.linear = (LinearLayoutManager) layoutManager;
                this.grid = null;
                this.staggeredGrid = null;
            } else {
                if (cls == GridLayoutManager.class) {
                    this.linear = null;
                    this.grid = (GridLayoutManager) layoutManager;
                    this.staggeredGrid = null;
                    return;
                }
                throw new IllegalArgumentException("Currently RecyclerViewHeader supports only LinearLayoutManager and GridLayoutManager.");
            }
        }

        public static LayoutManagerDelegate with(@NonNull RecyclerView.LayoutManager layoutManager) {
            return new LayoutManagerDelegate(layoutManager);
        }

        final int getFirstRowSpan() {
            if (this.linear != null) {
                return 1;
            }
            if (this.grid != null) {
                return this.grid.getSpanCount();
            }
            return 0;
        }

        final boolean isFirstRowVisible() {
            return this.linear != null ? this.linear.findFirstVisibleItemPosition() == 0 : this.grid != null && this.grid.findFirstVisibleItemPosition() == 0;
        }

        final boolean isReversed() {
            if (this.linear != null) {
                return this.linear.getReverseLayout();
            }
            if (this.grid != null) {
                return this.grid.getReverseLayout();
            }
            return false;
        }

        final boolean isVertical() {
            return this.linear != null ? this.linear.getOrientation() == 1 : this.grid != null && this.grid.getOrientation() == 1;
        }
    }
}
