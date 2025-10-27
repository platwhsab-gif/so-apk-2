package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;

/* loaded from: classes.dex */
abstract class a extends ViewGroup {

    /* renamed from: g, reason: collision with root package name */
    protected final C0020a f1266g;

    /* renamed from: h, reason: collision with root package name */
    protected final Context f1267h;

    /* renamed from: i, reason: collision with root package name */
    protected ActionMenuView f1268i;

    /* renamed from: j, reason: collision with root package name */
    protected c f1269j;

    /* renamed from: k, reason: collision with root package name */
    protected int f1270k;

    /* renamed from: l, reason: collision with root package name */
    protected androidx.core.view.a0 f1271l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1272m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1273n;

    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0020a implements androidx.core.view.b0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1274a = false;

        /* renamed from: b, reason: collision with root package name */
        int f1275b;

        protected C0020a() {
        }

        @Override // androidx.core.view.b0
        public void a(View view) {
            this.f1274a = true;
        }

        @Override // androidx.core.view.b0
        public void b(View view) {
            if (this.f1274a) {
                return;
            }
            a aVar = a.this;
            aVar.f1271l = null;
            a.super.setVisibility(this.f1275b);
        }

        @Override // androidx.core.view.b0
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1274a = false;
        }

        public C0020a d(androidx.core.view.a0 a0Var, int i8) {
            a.this.f1271l = a0Var;
            this.f1275b = i8;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    a(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f1266g = new C0020a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1267h = context;
        } else {
            this.f1267h = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i8, int i9, boolean z8) {
        return z8 ? i8 - i9 : i8 + i9;
    }

    protected int c(View view, int i8, int i9, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), i9);
        return Math.max(0, (i8 - view.getMeasuredWidth()) - i10);
    }

    protected int e(View view, int i8, int i9, int i10, boolean z8) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i9 + ((i10 - measuredHeight) / 2);
        if (z8) {
            view.layout(i8 - measuredWidth, i11, i8, measuredHeight + i11);
        } else {
            view.layout(i8, i11, i8 + measuredWidth, measuredHeight + i11);
        }
        return z8 ? -measuredWidth : measuredWidth;
    }

    public androidx.core.view.a0 f(int i8, long j8) {
        androidx.core.view.a0 a0VarA;
        androidx.core.view.a0 a0Var = this.f1271l;
        if (a0Var != null) {
            a0Var.b();
        }
        if (i8 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            a0VarA = androidx.core.view.v.c(this).a(1.0f);
        } else {
            a0VarA = androidx.core.view.v.c(this).a(0.0f);
        }
        a0VarA.d(j8);
        a0VarA.f(this.f1266g.d(a0VarA, i8));
        return a0VarA;
    }

    public int getAnimatedVisibility() {
        return this.f1271l != null ? this.f1266g.f1275b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1270k;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f1269j;
        if (cVar != null) {
            cVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1273n = false;
        }
        if (!this.f1273n) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1273n = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1273n = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1272m = false;
        }
        if (!this.f1272m) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1272m = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1272m = false;
        }
        return true;
    }

    public void setContentHeight(int i8) {
        this.f1270k = i8;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        if (i8 != getVisibility()) {
            androidx.core.view.a0 a0Var = this.f1271l;
            if (a0Var != null) {
                a0Var.b();
            }
            super.setVisibility(i8);
        }
    }
}
