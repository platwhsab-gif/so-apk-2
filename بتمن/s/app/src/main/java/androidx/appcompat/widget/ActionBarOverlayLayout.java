package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import androidx.core.view.e0;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements c0, androidx.core.view.n, androidx.core.view.l, androidx.core.view.m {
    static final int[] L = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    private androidx.core.view.e0 A;
    private androidx.core.view.e0 B;
    private androidx.core.view.e0 C;
    private androidx.core.view.e0 D;
    private d E;
    private OverScroller F;
    ViewPropertyAnimator G;
    final AnimatorListenerAdapter H;
    private final Runnable I;
    private final Runnable J;
    private final androidx.core.view.o K;

    /* renamed from: g, reason: collision with root package name */
    private int f1106g;

    /* renamed from: h, reason: collision with root package name */
    private int f1107h;

    /* renamed from: i, reason: collision with root package name */
    private ContentFrameLayout f1108i;

    /* renamed from: j, reason: collision with root package name */
    ActionBarContainer f1109j;

    /* renamed from: k, reason: collision with root package name */
    private d0 f1110k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1111l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1112m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1113n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1114o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1115p;

    /* renamed from: q, reason: collision with root package name */
    boolean f1116q;

    /* renamed from: r, reason: collision with root package name */
    private int f1117r;

    /* renamed from: s, reason: collision with root package name */
    private int f1118s;

    /* renamed from: t, reason: collision with root package name */
    private final Rect f1119t;

    /* renamed from: u, reason: collision with root package name */
    private final Rect f1120u;

    /* renamed from: v, reason: collision with root package name */
    private final Rect f1121v;

    /* renamed from: w, reason: collision with root package name */
    private final Rect f1122w;

    /* renamed from: x, reason: collision with root package name */
    private final Rect f1123x;

    /* renamed from: y, reason: collision with root package name */
    private final Rect f1124y;

    /* renamed from: z, reason: collision with root package name */
    private final Rect f1125z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.G = null;
            actionBarOverlayLayout.f1116q = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.G = null;
            actionBarOverlayLayout.f1116q = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.G = actionBarOverlayLayout.f1109j.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.H);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.G = actionBarOverlayLayout.f1109j.animate().translationY(-ActionBarOverlayLayout.this.f1109j.getHeight()).setListener(ActionBarOverlayLayout.this.H);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z8);

        void d();

        void e();

        void onWindowVisibilityChanged(int i8);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i8, int i9) {
            super(i8, i9);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1107h = 0;
        this.f1119t = new Rect();
        this.f1120u = new Rect();
        this.f1121v = new Rect();
        this.f1122w = new Rect();
        this.f1123x = new Rect();
        this.f1124y = new Rect();
        this.f1125z = new Rect();
        androidx.core.view.e0 e0Var = androidx.core.view.e0.f1790b;
        this.A = e0Var;
        this.B = e0Var;
        this.C = e0Var;
        this.D = e0Var;
        this.H = new a();
        this.I = new b();
        this.J = new c();
        v(context);
        this.K = new androidx.core.view.o(this);
    }

    private void A() {
        u();
        this.I.run();
    }

    private boolean B(float f8) {
        this.F.fling(0, 0, 0, (int) f8, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.F.getFinalY() > this.f1109j.getHeight();
    }

    private void p() {
        u();
        this.J.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean q(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.q(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d0 t(View view) {
        if (view instanceof d0) {
            return (d0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void v(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(L);
        this.f1106g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1111l = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1112m = context.getApplicationInfo().targetSdkVersion < 19;
        this.F = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.J, 600L);
    }

    private void y() {
        u();
        postDelayed(this.I, 600L);
    }

    @Override // androidx.appcompat.widget.c0
    public void a(Menu menu, j.a aVar) {
        z();
        this.f1110k.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.c0
    public boolean b() {
        z();
        return this.f1110k.b();
    }

    @Override // androidx.appcompat.widget.c0
    public void c() {
        z();
        this.f1110k.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.c0
    public boolean d() {
        z();
        return this.f1110k.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1111l == null || this.f1112m) {
            return;
        }
        int bottom = this.f1109j.getVisibility() == 0 ? (int) (this.f1109j.getBottom() + this.f1109j.getTranslationY() + 0.5f) : 0;
        this.f1111l.setBounds(0, bottom, getWidth(), this.f1111l.getIntrinsicHeight() + bottom);
        this.f1111l.draw(canvas);
    }

    @Override // androidx.appcompat.widget.c0
    public boolean e() {
        z();
        return this.f1110k.e();
    }

    @Override // androidx.appcompat.widget.c0
    public boolean f() {
        z();
        return this.f1110k.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        z();
        boolean zQ = q(this.f1109j, rect, true, true, false, true);
        this.f1122w.set(rect);
        c1.a(this, this.f1122w, this.f1119t);
        if (!this.f1123x.equals(this.f1122w)) {
            this.f1123x.set(this.f1122w);
            zQ = true;
        }
        if (!this.f1120u.equals(this.f1119t)) {
            this.f1120u.set(this.f1119t);
            zQ = true;
        }
        if (zQ) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.c0
    public boolean g() {
        z();
        return this.f1110k.g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1109j;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.K.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f1110k.getTitle();
    }

    @Override // androidx.appcompat.widget.c0
    public void h(int i8) {
        z();
        if (i8 == 2) {
            this.f1110k.u();
        } else if (i8 == 5) {
            this.f1110k.v();
        } else {
            if (i8 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.c0
    public void i() {
        z();
        this.f1110k.h();
    }

    @Override // androidx.core.view.m
    public void j(View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        k(view, i8, i9, i10, i11, i12);
    }

    @Override // androidx.core.view.l
    public void k(View view, int i8, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            onNestedScroll(view, i8, i9, i10, i11);
        }
    }

    @Override // androidx.core.view.l
    public boolean l(View view, View view2, int i8, int i9) {
        return i9 == 0 && onStartNestedScroll(view, view2, i8);
    }

    @Override // androidx.core.view.l
    public void m(View view, View view2, int i8, int i9) {
        if (i9 == 0) {
            onNestedScrollAccepted(view, view2, i8);
        }
    }

    @Override // androidx.core.view.l
    public void n(View view, int i8) {
        if (i8 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.l
    public void o(View view, int i8, int i9, int[] iArr, int i10) {
        if (i10 == 0) {
            onNestedPreScroll(view, i8, i9, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        androidx.core.view.e0 e0VarV = androidx.core.view.e0.v(windowInsets, this);
        boolean zQ = q(this.f1109j, new Rect(e0VarV.i(), e0VarV.k(), e0VarV.j(), e0VarV.h()), true, true, false, true);
        androidx.core.view.v.f(this, e0VarV, this.f1119t);
        Rect rect = this.f1119t;
        androidx.core.view.e0 e0VarL = e0VarV.l(rect.left, rect.top, rect.right, rect.bottom);
        this.A = e0VarL;
        boolean z8 = true;
        if (!this.B.equals(e0VarL)) {
            this.B = this.A;
            zQ = true;
        }
        if (this.f1120u.equals(this.f1119t)) {
            z8 = zQ;
        } else {
            this.f1120u.set(this.f1119t);
        }
        if (z8) {
            requestLayout();
        }
        return e0VarV.a().c().b().t();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        androidx.core.view.v.Q(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i14 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int measuredHeight;
        androidx.core.view.e0 e0VarA;
        z();
        measureChildWithMargins(this.f1109j, i8, 0, i9, 0);
        e eVar = (e) this.f1109j.getLayoutParams();
        int iMax = Math.max(0, this.f1109j.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f1109j.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1109j.getMeasuredState());
        boolean z8 = (androidx.core.view.v.z(this) & 256) != 0;
        if (z8) {
            measuredHeight = this.f1106g;
            if (this.f1114o && this.f1109j.getTabContainer() != null) {
                measuredHeight += this.f1106g;
            }
        } else {
            measuredHeight = this.f1109j.getVisibility() != 8 ? this.f1109j.getMeasuredHeight() : 0;
        }
        this.f1121v.set(this.f1119t);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 21) {
            this.C = this.A;
        } else {
            this.f1124y.set(this.f1122w);
        }
        if (!this.f1113n && !z8) {
            Rect rect = this.f1121v;
            rect.top += measuredHeight;
            rect.bottom += 0;
            if (i10 >= 21) {
                e0VarA = this.C.l(0, measuredHeight, 0, 0);
                this.C = e0VarA;
            }
        } else if (i10 >= 21) {
            e0VarA = new e0.b(this.C).c(o.b.b(this.C.i(), this.C.k() + measuredHeight, this.C.j(), this.C.h() + 0)).a();
            this.C = e0VarA;
        } else {
            Rect rect2 = this.f1124y;
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        q(this.f1108i, this.f1121v, true, true, true, true);
        if (i10 >= 21 && !this.D.equals(this.C)) {
            androidx.core.view.e0 e0Var = this.C;
            this.D = e0Var;
            androidx.core.view.v.g(this.f1108i, e0Var);
        } else if (i10 < 21 && !this.f1125z.equals(this.f1124y)) {
            this.f1125z.set(this.f1124y);
            this.f1108i.a(this.f1124y);
        }
        measureChildWithMargins(this.f1108i, i8, 0, i9, 0);
        e eVar2 = (e) this.f1108i.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1108i.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1108i.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1108i.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i8, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i9, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public boolean onNestedFling(View view, float f8, float f9, boolean z8) {
        if (!this.f1115p || !z8) {
            return false;
        }
        if (B(f9)) {
            p();
        } else {
            A();
        }
        this.f1116q = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public boolean onNestedPreFling(View view, float f8, float f9) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        int i12 = this.f1117r + i9;
        this.f1117r = i12;
        setActionBarHideOffset(i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public void onNestedScrollAccepted(View view, View view2, int i8) {
        this.K.b(view, view2, i8);
        this.f1117r = getActionBarHideOffset();
        u();
        d dVar = this.E;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public boolean onStartNestedScroll(View view, View view2, int i8) {
        if ((i8 & 2) == 0 || this.f1109j.getVisibility() != 0) {
            return false;
        }
        return this.f1115p;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.n
    public void onStopNestedScroll(View view) {
        if (this.f1115p && !this.f1116q) {
            if (this.f1117r <= this.f1109j.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.E;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i8) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i8);
        }
        z();
        int i9 = this.f1118s ^ i8;
        this.f1118s = i8;
        boolean z8 = (i8 & 4) == 0;
        boolean z9 = (i8 & 256) != 0;
        d dVar = this.E;
        if (dVar != null) {
            dVar.c(!z9);
            if (z8 || !z9) {
                this.E.a();
            } else {
                this.E.d();
            }
        }
        if ((i9 & 256) == 0 || this.E == null) {
            return;
        }
        androidx.core.view.v.Q(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i8) {
        super.onWindowVisibilityChanged(i8);
        this.f1107h = i8;
        d dVar = this.E;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i8) {
        u();
        this.f1109j.setTranslationY(-Math.max(0, Math.min(i8, this.f1109j.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.E = dVar;
        if (getWindowToken() != null) {
            this.E.onWindowVisibilityChanged(this.f1107h);
            int i8 = this.f1118s;
            if (i8 != 0) {
                onWindowSystemUiVisibilityChanged(i8);
                androidx.core.view.v.Q(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z8) {
        this.f1114o = z8;
    }

    public void setHideOnContentScrollEnabled(boolean z8) {
        if (z8 != this.f1115p) {
            this.f1115p = z8;
            if (z8) {
                return;
            }
            u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i8) {
        z();
        this.f1110k.setIcon(i8);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f1110k.setIcon(drawable);
    }

    public void setLogo(int i8) {
        z();
        this.f1110k.m(i8);
    }

    public void setOverlayMode(boolean z8) {
        this.f1113n = z8;
        this.f1112m = z8 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z8) {
    }

    public void setUiOptions(int i8) {
    }

    @Override // androidx.appcompat.widget.c0
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f1110k.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.c0
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f1110k.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.I);
        removeCallbacks(this.J);
        ViewPropertyAnimator viewPropertyAnimator = this.G;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f1113n;
    }

    void z() {
        if (this.f1108i == null) {
            this.f1108i = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f1109j = (ActionBarContainer) findViewById(R.id.action_bar_container);
            this.f1110k = t(findViewById(R.id.action_bar));
        }
    }
}
