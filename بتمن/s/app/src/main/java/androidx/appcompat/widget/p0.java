package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.a;
import androidx.appcompat.widget.i0;

/* loaded from: classes.dex */
public class p0 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: p, reason: collision with root package name */
    private static final Interpolator f1465p = new DecelerateInterpolator();

    /* renamed from: g, reason: collision with root package name */
    Runnable f1466g;

    /* renamed from: h, reason: collision with root package name */
    private c f1467h;

    /* renamed from: i, reason: collision with root package name */
    i0 f1468i;

    /* renamed from: j, reason: collision with root package name */
    private Spinner f1469j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1470k;

    /* renamed from: l, reason: collision with root package name */
    int f1471l;

    /* renamed from: m, reason: collision with root package name */
    int f1472m;

    /* renamed from: n, reason: collision with root package name */
    private int f1473n;

    /* renamed from: o, reason: collision with root package name */
    private int f1474o;

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f1475g;

        a(View view) {
            this.f1475g = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            p0.this.smoothScrollTo(this.f1475g.getLeft() - ((p0.this.getWidth() - this.f1475g.getWidth()) / 2), 0);
            p0.this.f1466g = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return p0.this.f1468i.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i8) {
            return ((d) p0.this.f1468i.getChildAt(i8)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i8) {
            return i8;
        }

        @Override // android.widget.Adapter
        public View getView(int i8, View view, ViewGroup viewGroup) {
            if (view == null) {
                return p0.this.c((a.c) getItem(i8), true);
            }
            ((d) view).a((a.c) getItem(i8));
            return view;
        }
    }

    private class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = p0.this.f1468i.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = p0.this.f1468i.getChildAt(i8);
                childAt.setSelected(childAt == view);
            }
        }
    }

    private class d extends LinearLayout {

        /* renamed from: g, reason: collision with root package name */
        private final int[] f1479g;

        /* renamed from: h, reason: collision with root package name */
        private a.c f1480h;

        /* renamed from: i, reason: collision with root package name */
        private TextView f1481i;

        /* renamed from: j, reason: collision with root package name */
        private ImageView f1482j;

        /* renamed from: k, reason: collision with root package name */
        private View f1483k;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(Context context, a.c cVar, boolean z8) {
            int i8 = R.attr.actionBarTabStyle;
            super(context, null, i8);
            int[] iArr = {android.R.attr.background};
            this.f1479g = iArr;
            this.f1480h = cVar;
            w0 w0VarU = w0.u(context, null, iArr, i8, 0);
            if (w0VarU.r(0)) {
                setBackgroundDrawable(w0VarU.f(0));
            }
            w0VarU.v();
            if (z8) {
                setGravity(8388627);
            }
            c();
        }

        public void a(a.c cVar) {
            this.f1480h = cVar;
            c();
        }

        public a.c b() {
            return this.f1480h;
        }

        public void c() {
            a.c cVar = this.f1480h;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f1483k = viewB;
                TextView textView = this.f1481i;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1482j;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1482j.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1483k;
            if (view != null) {
                removeView(view);
                this.f1483k = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f1482j == null) {
                    o oVar = new o(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    oVar.setLayoutParams(layoutParams);
                    addView(oVar, 0);
                    this.f1482j = oVar;
                }
                this.f1482j.setImageDrawable(drawableC);
                this.f1482j.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1482j;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1482j.setImageDrawable(null);
                }
            }
            boolean z8 = !TextUtils.isEmpty(charSequenceD);
            if (z8) {
                if (this.f1481i == null) {
                    z zVar = new z(getContext(), null, R.attr.actionBarTabTextStyle);
                    zVar.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    zVar.setLayoutParams(layoutParams2);
                    addView(zVar);
                    this.f1481i = zVar;
                }
                this.f1481i.setText(charSequenceD);
                this.f1481i.setVisibility(0);
            } else {
                TextView textView2 = this.f1481i;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1481i.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1482j;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            y0.a(this, z8 ? null : cVar.a());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i8, int i9) {
            super.onMeasure(i8, i9);
            if (p0.this.f1471l > 0) {
                int measuredWidth = getMeasuredWidth();
                int i10 = p0.this.f1471l;
                if (measuredWidth > i10) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z8) {
            boolean z9 = isSelected() != z8;
            super.setSelected(z8);
            if (z9 && z8) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new i0.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private boolean d() {
        Spinner spinner = this.f1469j;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f1469j == null) {
            this.f1469j = b();
        }
        removeView(this.f1468i);
        addView(this.f1469j, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1469j.getAdapter() == null) {
            this.f1469j.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1466g;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1466g = null;
        }
        this.f1469j.setSelection(this.f1474o);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1469j);
        addView(this.f1468i, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1469j.getSelectedItemPosition());
        return false;
    }

    public void a(int i8) {
        View childAt = this.f1468i.getChildAt(i8);
        Runnable runnable = this.f1466g;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1466g = aVar;
        post(aVar);
    }

    d c(a.c cVar, boolean z8) {
        d dVar = new d(getContext(), cVar, z8);
        if (z8) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1473n));
        } else {
            dVar.setFocusable(true);
            if (this.f1467h == null) {
                this.f1467h = new c();
            }
            dVar.setOnClickListener(this.f1467h);
        }
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1466g;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g.a aVarB = g.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f1472m = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1466g;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
        ((d) view).b().e();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            int r8 = android.view.View.MeasureSpec.getMode(r7)
            r0 = 1
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            if (r8 != r2) goto Lc
            r3 = 1
            goto Ld
        Lc:
            r3 = 0
        Ld:
            r6.setFillViewport(r3)
            androidx.appcompat.widget.i0 r4 = r6.f1468i
            int r4 = r4.getChildCount()
            if (r4 <= r0) goto L3f
            if (r8 == r2) goto L1e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 != r5) goto L3f
        L1e:
            r8 = 2
            if (r4 <= r8) goto L2f
            int r8 = android.view.View.MeasureSpec.getSize(r7)
            float r8 = (float) r8
            r4 = 1053609165(0x3ecccccd, float:0.4)
            float r8 = r8 * r4
            int r8 = (int) r8
            r6.f1471l = r8
            goto L36
        L2f:
            int r4 = android.view.View.MeasureSpec.getSize(r7)
            int r4 = r4 / r8
            r6.f1471l = r4
        L36:
            int r8 = r6.f1471l
            int r4 = r6.f1472m
            int r8 = java.lang.Math.min(r8, r4)
            goto L40
        L3f:
            r8 = -1
        L40:
            r6.f1471l = r8
            int r8 = r6.f1473n
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r2)
            if (r3 != 0) goto L4f
            boolean r2 = r6.f1470k
            if (r2 == 0) goto L4f
            goto L50
        L4f:
            r0 = 0
        L50:
            if (r0 == 0) goto L67
            androidx.appcompat.widget.i0 r0 = r6.f1468i
            r0.measure(r1, r8)
            androidx.appcompat.widget.i0 r0 = r6.f1468i
            int r0 = r0.getMeasuredWidth()
            int r1 = android.view.View.MeasureSpec.getSize(r7)
            if (r0 <= r1) goto L67
            r6.e()
            goto L6a
        L67:
            r6.f()
        L6a:
            int r0 = r6.getMeasuredWidth()
            super.onMeasure(r7, r8)
            int r7 = r6.getMeasuredWidth()
            if (r3 == 0) goto L7e
            if (r0 == r7) goto L7e
            int r7 = r6.f1474o
            r6.setTabSelected(r7)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.p0.onMeasure(int, int):void");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z8) {
        this.f1470k = z8;
    }

    public void setContentHeight(int i8) {
        this.f1473n = i8;
        requestLayout();
    }

    public void setTabSelected(int i8) {
        this.f1474o = i8;
        int childCount = this.f1468i.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = this.f1468i.getChildAt(i9);
            boolean z8 = i9 == i8;
            childAt.setSelected(z8);
            if (z8) {
                a(i8);
            }
            i9++;
        }
        Spinner spinner = this.f1469j;
        if (spinner == null || i8 < 0) {
            return;
        }
        spinner.setSelection(i8);
    }
}
