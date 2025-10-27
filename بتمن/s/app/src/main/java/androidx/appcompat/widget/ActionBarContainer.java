package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    private boolean f1082g;

    /* renamed from: h, reason: collision with root package name */
    private View f1083h;

    /* renamed from: i, reason: collision with root package name */
    private View f1084i;

    /* renamed from: j, reason: collision with root package name */
    private View f1085j;

    /* renamed from: k, reason: collision with root package name */
    Drawable f1086k;

    /* renamed from: l, reason: collision with root package name */
    Drawable f1087l;

    /* renamed from: m, reason: collision with root package name */
    Drawable f1088m;

    /* renamed from: n, reason: collision with root package name */
    boolean f1089n;

    /* renamed from: o, reason: collision with root package name */
    boolean f1090o;

    /* renamed from: p, reason: collision with root package name */
    private int f1091p;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        androidx.core.view.v.U(this, new b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActionBar);
        this.f1086k = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_background);
        this.f1087l = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_backgroundStacked);
        this.f1091p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ActionBar_height, -1);
        boolean z8 = true;
        if (getId() == R.id.split_action_bar) {
            this.f1089n = true;
            this.f1088m = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1089n ? this.f1086k != null || this.f1087l != null : this.f1088m != null) {
            z8 = false;
        }
        setWillNotDraw(z8);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1086k;
        if (drawable != null && drawable.isStateful()) {
            this.f1086k.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1087l;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1087l.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1088m;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1088m.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1083h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1086k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1087l;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1088m;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1084i = findViewById(R.id.action_bar);
        this.f1085j = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1082g || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z8, i8, i9, i10, i11);
        View view2 = this.f1083h;
        boolean z9 = true;
        boolean z10 = false;
        boolean z11 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i12 = layoutParams.bottomMargin;
            view2.layout(i8, measuredHeight2 - i12, i10, measuredHeight - i12);
        }
        if (this.f1089n) {
            Drawable drawable3 = this.f1088m;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z9 = false;
            }
        } else {
            if (this.f1086k != null) {
                if (this.f1084i.getVisibility() == 0) {
                    drawable2 = this.f1086k;
                    left = this.f1084i.getLeft();
                    top = this.f1084i.getTop();
                    right = this.f1084i.getRight();
                    view = this.f1084i;
                } else {
                    View view3 = this.f1085j;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f1086k.setBounds(0, 0, 0, 0);
                        z10 = true;
                    } else {
                        drawable2 = this.f1086k;
                        left = this.f1085j.getLeft();
                        top = this.f1085j.getTop();
                        right = this.f1085j.getRight();
                        view = this.f1085j;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z10 = true;
            }
            this.f1090o = z11;
            if (!z11 || (drawable = this.f1087l) == null) {
                z9 = z10;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z9) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            android.view.View r0 = r3.f1084i
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L1c
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 != r1) goto L1c
            int r0 = r3.f1091p
            if (r0 < 0) goto L1c
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r5 = java.lang.Math.min(r0, r5)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r1)
        L1c:
            super.onMeasure(r4, r5)
            android.view.View r4 = r3.f1084i
            if (r4 != 0) goto L24
            return
        L24:
            int r4 = android.view.View.MeasureSpec.getMode(r5)
            android.view.View r0 = r3.f1083h
            if (r0 == 0) goto L6f
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 == r2) goto L6f
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == r0) goto L6f
            android.view.View r0 = r3.f1084i
            boolean r0 = r3.b(r0)
            if (r0 != 0) goto L47
            android.view.View r0 = r3.f1084i
        L42:
            int r0 = r3.a(r0)
            goto L53
        L47:
            android.view.View r0 = r3.f1085j
            boolean r0 = r3.b(r0)
            if (r0 != 0) goto L52
            android.view.View r0 = r3.f1085j
            goto L42
        L52:
            r0 = 0
        L53:
            if (r4 != r1) goto L5a
            int r4 = android.view.View.MeasureSpec.getSize(r5)
            goto L5d
        L5a:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L5d:
            int r5 = r3.getMeasuredWidth()
            android.view.View r1 = r3.f1083h
            int r1 = r3.a(r1)
            int r0 = r0 + r1
            int r4 = java.lang.Math.min(r0, r4)
            r3.setMeasuredDimension(r5, r4)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1086k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1086k);
        }
        this.f1086k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1084i;
            if (view != null) {
                this.f1086k.setBounds(view.getLeft(), this.f1084i.getTop(), this.f1084i.getRight(), this.f1084i.getBottom());
            }
        }
        boolean z8 = true;
        if (!this.f1089n ? this.f1086k != null || this.f1087l != null : this.f1088m != null) {
            z8 = false;
        }
        setWillNotDraw(z8);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1088m;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1088m);
        }
        this.f1088m = drawable;
        boolean z8 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1089n && (drawable2 = this.f1088m) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1089n ? !(this.f1086k != null || this.f1087l != null) : this.f1088m == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1087l;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1087l);
        }
        this.f1087l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1090o && (drawable2 = this.f1087l) != null) {
                drawable2.setBounds(this.f1083h.getLeft(), this.f1083h.getTop(), this.f1083h.getRight(), this.f1083h.getBottom());
            }
        }
        boolean z8 = true;
        if (!this.f1089n ? this.f1086k != null || this.f1087l != null : this.f1088m != null) {
            z8 = false;
        }
        setWillNotDraw(z8);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(p0 p0Var) {
        View view = this.f1083h;
        if (view != null) {
            removeView(view);
        }
        this.f1083h = p0Var;
        if (p0Var != null) {
            addView(p0Var);
            ViewGroup.LayoutParams layoutParams = p0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            p0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z8) {
        this.f1082g = z8;
        setDescendantFocusability(z8 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z8 = i8 == 0;
        Drawable drawable = this.f1086k;
        if (drawable != null) {
            drawable.setVisible(z8, false);
        }
        Drawable drawable2 = this.f1087l;
        if (drawable2 != null) {
            drawable2.setVisible(z8, false);
        }
        Drawable drawable3 = this.f1088m;
        if (drawable3 != null) {
            drawable3.setVisible(z8, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i8) {
        if (i8 != 0) {
            return super.startActionModeForChild(view, callback, i8);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f1086k && !this.f1089n) || (drawable == this.f1087l && this.f1090o) || ((drawable == this.f1088m && this.f1089n) || super.verifyDrawable(drawable));
    }
}
