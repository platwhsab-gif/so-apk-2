package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R;

/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f1092o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f1093p;

    /* renamed from: q, reason: collision with root package name */
    private View f1094q;

    /* renamed from: r, reason: collision with root package name */
    private View f1095r;

    /* renamed from: s, reason: collision with root package name */
    private View f1096s;

    /* renamed from: t, reason: collision with root package name */
    private LinearLayout f1097t;

    /* renamed from: u, reason: collision with root package name */
    private TextView f1098u;

    /* renamed from: v, reason: collision with root package name */
    private TextView f1099v;

    /* renamed from: w, reason: collision with root package name */
    private int f1100w;

    /* renamed from: x, reason: collision with root package name */
    private int f1101x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1102y;

    /* renamed from: z, reason: collision with root package name */
    private int f1103z;

    class a implements View.OnClickListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ g.b f1104g;

        a(g.b bVar) {
            this.f1104g = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1104g.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        w0 w0VarU = w0.u(context, attributeSet, R.styleable.ActionMode, i8, 0);
        androidx.core.view.v.U(this, w0VarU.f(R.styleable.ActionMode_background));
        this.f1100w = w0VarU.m(R.styleable.ActionMode_titleTextStyle, 0);
        this.f1101x = w0VarU.m(R.styleable.ActionMode_subtitleTextStyle, 0);
        this.f1270k = w0VarU.l(R.styleable.ActionMode_height, 0);
        this.f1103z = w0VarU.m(R.styleable.ActionMode_closeItemLayout, R.layout.abc_action_mode_close_item_material);
        w0VarU.v();
    }

    private void i() {
        if (this.f1097t == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1097t = linearLayout;
            this.f1098u = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f1099v = (TextView) this.f1097t.findViewById(R.id.action_bar_subtitle);
            if (this.f1100w != 0) {
                this.f1098u.setTextAppearance(getContext(), this.f1100w);
            }
            if (this.f1101x != 0) {
                this.f1099v.setTextAppearance(getContext(), this.f1101x);
            }
        }
        this.f1098u.setText(this.f1092o);
        this.f1099v.setText(this.f1093p);
        boolean z8 = !TextUtils.isEmpty(this.f1092o);
        boolean z9 = !TextUtils.isEmpty(this.f1093p);
        int i8 = 0;
        this.f1099v.setVisibility(z9 ? 0 : 8);
        LinearLayout linearLayout2 = this.f1097t;
        if (!z8 && !z9) {
            i8 = 8;
        }
        linearLayout2.setVisibility(i8);
        if (this.f1097t.getParent() == null) {
            addView(this.f1097t);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ androidx.core.view.a0 f(int i8, long j8) {
        return super.f(i8, j8);
    }

    public void g() {
        if (this.f1094q == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1093p;
    }

    public CharSequence getTitle() {
        return this.f1092o;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(g.b r4) {
        /*
            r3 = this;
            android.view.View r0 = r3.f1094q
            if (r0 != 0) goto L19
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r3.f1103z
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r3, r2)
            r3.f1094q = r0
        L15:
            r3.addView(r0)
            goto L22
        L19:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L22
            android.view.View r0 = r3.f1094q
            goto L15
        L22:
            android.view.View r0 = r3.f1094q
            int r1 = androidx.appcompat.R.id.action_mode_close_button
            android.view.View r0 = r0.findViewById(r1)
            r3.f1095r = r0
            androidx.appcompat.widget.ActionBarContextView$a r1 = new androidx.appcompat.widget.ActionBarContextView$a
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            android.view.Menu r4 = r4.e()
            androidx.appcompat.view.menu.e r4 = (androidx.appcompat.view.menu.e) r4
            androidx.appcompat.widget.c r0 = r3.f1269j
            if (r0 == 0) goto L41
            r0.y()
        L41:
            androidx.appcompat.widget.c r0 = new androidx.appcompat.widget.c
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            r3.f1269j = r0
            r1 = 1
            r0.J(r1)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r2 = -1
            r0.<init>(r1, r2)
            androidx.appcompat.widget.c r1 = r3.f1269j
            android.content.Context r2 = r3.f1267h
            r4.c(r1, r2)
            androidx.appcompat.widget.c r4 = r3.f1269j
            androidx.appcompat.view.menu.k r4 = r4.o(r3)
            androidx.appcompat.widget.ActionMenuView r4 = (androidx.appcompat.widget.ActionMenuView) r4
            r3.f1268i = r4
            r1 = 0
            androidx.core.view.v.U(r4, r1)
            androidx.appcompat.widget.ActionMenuView r4 = r3.f1268i
            r3.addView(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContextView.h(g.b):void");
    }

    public boolean j() {
        return this.f1102y;
    }

    public void k() {
        removeAllViews();
        this.f1096s = null;
        this.f1268i = null;
        this.f1269j = null;
        View view = this.f1095r;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        c cVar = this.f1269j;
        if (cVar != null) {
            return cVar.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f1269j;
        if (cVar != null) {
            cVar.B();
            this.f1269j.C();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f1092o);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        boolean zB = c1.b(this);
        int paddingRight = zB ? (i10 - i8) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1094q;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1094q.getLayoutParams();
            int i12 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i13 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = androidx.appcompat.widget.a.d(paddingRight, i12, zB);
            paddingRight = androidx.appcompat.widget.a.d(iD + e(this.f1094q, iD, paddingTop, paddingTop2, zB), i13, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f1097t;
        if (linearLayout != null && this.f1096s == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f1097t, iE, paddingTop, paddingTop2, zB);
        }
        int i14 = iE;
        View view2 = this.f1096s;
        if (view2 != null) {
            e(view2, i14, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i10 - i8) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1268i;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        if (View.MeasureSpec.getMode(i8) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i9) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i8);
        int size2 = this.f1270k;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i9);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1094q;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1094q.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f1268i;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f1268i, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1097t;
        if (linearLayout != null && this.f1096s == null) {
            if (this.f1102y) {
                this.f1097t.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1097t.getMeasuredWidth();
                boolean z8 = measuredWidth <= paddingLeft;
                if (z8) {
                    paddingLeft -= measuredWidth;
                }
                this.f1097t.setVisibility(z8 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f1096s;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i10 = layoutParams.width;
            int i11 = i10 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i10 >= 0) {
                paddingLeft = Math.min(i10, paddingLeft);
            }
            int i12 = layoutParams.height;
            int i13 = i12 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i12 >= 0) {
                iMin = Math.min(i12, iMin);
            }
            this.f1096s.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i11), View.MeasureSpec.makeMeasureSpec(iMin, i13));
        }
        if (this.f1270k > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            int measuredHeight = getChildAt(i15).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i14) {
                i14 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i14);
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i8) {
        this.f1270k = i8;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1096s;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1096s = view;
        if (view != null && (linearLayout = this.f1097t) != null) {
            removeView(linearLayout);
            this.f1097t = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1093p = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1092o = charSequence;
        i();
    }

    public void setTitleOptional(boolean z8) {
        if (z8 != this.f1102y) {
            requestLayout();
        }
        this.f1102y = z8;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i8) {
        super.setVisibility(i8);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
