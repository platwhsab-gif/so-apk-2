package com.lb.recyclerview_fast_scroller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.support.annotation.IdRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

@TargetApi(11)
/* loaded from: classes.dex */
public class RecyclerViewFastScroller extends LinearLayout {
    private static final int BUBBLE_ANIMATION_DURATION = 100;
    private static final int TRACK_SNAP_RANGE = 5;
    private TextView bubble;
    private ObjectAnimator currentAnimator;
    private View handle;
    private int height;
    private boolean isInitialized;
    private final RecyclerView.OnScrollListener onScrollListener;
    private RecyclerView recyclerView;

    public interface BubbleTextGetter {
        String getTextToShowInBubble(int i);
    }

    public RecyclerViewFastScroller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isInitialized = false;
        this.currentAnimator = null;
        this.onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                RecyclerViewFastScroller.this.updateBubbleAndHandlePosition();
            }
        };
        init(context);
    }

    public RecyclerViewFastScroller(Context context) {
        super(context);
        this.isInitialized = false;
        this.currentAnimator = null;
        this.onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                RecyclerViewFastScroller.this.updateBubbleAndHandlePosition();
            }
        };
        init(context);
    }

    public RecyclerViewFastScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isInitialized = false;
        this.currentAnimator = null;
        this.onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                RecyclerViewFastScroller.this.updateBubbleAndHandlePosition();
            }
        };
        init(context);
    }

    protected void init(Context context) {
        if (!this.isInitialized) {
            this.isInitialized = true;
            setOrientation(0);
            setClipChildren(false);
        }
    }

    public void setViewsToUse(@LayoutRes int i, @IdRes int i2, @IdRes int i3) {
        LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, true);
        this.bubble = (TextView) findViewById(i2);
        if (this.bubble != null) {
            this.bubble.setVisibility(4);
        }
        this.handle = findViewById(i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.height = i2;
        updateBubbleAndHandlePosition();
    }

    public void setBubbleColor(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.bubble.setBackgroundTintList(ColorStateList.valueOf(i));
        } else {
            this.bubble.setBackgroundColor(i);
        }
    }

    public void setBubbleTextColor(int i) {
        this.bubble.setTextColor(i);
    }

    public void setBubbleTextSize(float f) {
        this.bubble.setTextSize(f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                if (motionEvent.getX() < this.handle.getX() - ViewCompat.getPaddingStart(this.handle)) {
                    return false;
                }
                if (this.currentAnimator != null) {
                    this.currentAnimator.cancel();
                }
                if (this.bubble != null && this.bubble.getVisibility() == 4) {
                    showBubble();
                }
                this.handle.setSelected(true);
                break;
            case 1:
            case 3:
                this.handle.setSelected(false);
                hideBubble();
                return true;
            case 2:
                break;
            default:
                return super.onTouchEvent(motionEvent);
        }
        float y = motionEvent.getY();
        setBubbleAndHandlePosition(y);
        setRecyclerViewPosition(y);
        return true;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        if (this.recyclerView != recyclerView) {
            if (this.recyclerView != null) {
                this.recyclerView.removeOnScrollListener(this.onScrollListener);
            }
            this.recyclerView = recyclerView;
            if (this.recyclerView != null) {
                recyclerView.addOnScrollListener(this.onScrollListener);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.recyclerView != null) {
            this.recyclerView.removeOnScrollListener(this.onScrollListener);
            this.recyclerView = null;
        }
    }

    private void setRecyclerViewPosition(float f) {
        float f2 = 0.0f;
        if (this.recyclerView != null) {
            int itemCount = this.recyclerView.getAdapter().getItemCount();
            if (this.handle.getY() != 0.0f) {
                if (this.handle.getY() + this.handle.getHeight() >= this.height - 5) {
                    f2 = 1.0f;
                } else {
                    f2 = f / this.height;
                }
            }
            int valueInRange = getValueInRange(0, itemCount - 1, (int) (f2 * itemCount));
            ((LinearLayoutManager) this.recyclerView.getLayoutManager()).scrollToPositionWithOffset(valueInRange, 0);
            String textToShowInBubble = ((BubbleTextGetter) this.recyclerView.getAdapter()).getTextToShowInBubble(valueInRange);
            if (this.bubble != null) {
                this.bubble.setText(textToShowInBubble);
            }
        }
    }

    private int getValueInRange(int i, int i2, int i3) {
        return Math.min(Math.max(i, i3), i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBubbleAndHandlePosition() {
        if (this.bubble != null && !this.handle.isSelected()) {
            setBubbleAndHandlePosition((this.recyclerView.computeVerticalScrollOffset() / (this.recyclerView.computeVerticalScrollRange() - this.height)) * this.height);
        }
    }

    private void setBubbleAndHandlePosition(float f) {
        int height = this.handle.getHeight();
        this.handle.setY(getValueInRange(0, this.height - height, (int) (f - (height / 2))));
        if (this.bubble != null) {
            int height2 = this.bubble.getHeight();
            this.bubble.setY(getValueInRange(0, (this.height - height2) - (height / 2), (int) (f - height2)));
        }
    }

    private void showBubble() {
        if (this.bubble != null) {
            this.bubble.setVisibility(0);
            if (this.currentAnimator != null) {
                this.currentAnimator.cancel();
            }
            this.currentAnimator = ObjectAnimator.ofFloat(this.bubble, "alpha", 0.0f, 1.0f).setDuration(100L);
            this.currentAnimator.start();
        }
    }

    private void hideBubble() {
        if (this.bubble != null) {
            if (this.currentAnimator != null) {
                this.currentAnimator.cancel();
            }
            this.currentAnimator = ObjectAnimator.ofFloat(this.bubble, "alpha", 1.0f, 0.0f).setDuration(100L);
            this.currentAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.lb.recyclerview_fast_scroller.RecyclerViewFastScroller.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    RecyclerViewFastScroller.this.bubble.setVisibility(4);
                    RecyclerViewFastScroller.this.currentAnimator = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    RecyclerViewFastScroller.this.bubble.setVisibility(4);
                    RecyclerViewFastScroller.this.currentAnimator = null;
                }
            });
            this.currentAnimator.start();
        }
    }
}
