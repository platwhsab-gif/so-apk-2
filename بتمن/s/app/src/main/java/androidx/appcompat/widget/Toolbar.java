package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    private int A;
    private int B;
    private int C;
    private CharSequence D;
    private CharSequence E;
    private ColorStateList F;
    private ColorStateList G;
    private boolean H;
    private boolean I;
    private final ArrayList<View> J;
    private final ArrayList<View> K;
    private final int[] L;
    f M;
    private final ActionMenuView.e N;
    private x0 O;
    private androidx.appcompat.widget.c P;
    private d Q;
    private j.a R;
    private e.a S;
    private boolean T;
    private final Runnable U;

    /* renamed from: g, reason: collision with root package name */
    private ActionMenuView f1232g;

    /* renamed from: h, reason: collision with root package name */
    private TextView f1233h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f1234i;

    /* renamed from: j, reason: collision with root package name */
    private ImageButton f1235j;

    /* renamed from: k, reason: collision with root package name */
    private ImageView f1236k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1237l;

    /* renamed from: m, reason: collision with root package name */
    private CharSequence f1238m;

    /* renamed from: n, reason: collision with root package name */
    ImageButton f1239n;

    /* renamed from: o, reason: collision with root package name */
    View f1240o;

    /* renamed from: p, reason: collision with root package name */
    private Context f1241p;

    /* renamed from: q, reason: collision with root package name */
    private int f1242q;

    /* renamed from: r, reason: collision with root package name */
    private int f1243r;

    /* renamed from: s, reason: collision with root package name */
    private int f1244s;

    /* renamed from: t, reason: collision with root package name */
    int f1245t;

    /* renamed from: u, reason: collision with root package name */
    private int f1246u;

    /* renamed from: v, reason: collision with root package name */
    private int f1247v;

    /* renamed from: w, reason: collision with root package name */
    private int f1248w;

    /* renamed from: x, reason: collision with root package name */
    private int f1249x;

    /* renamed from: y, reason: collision with root package name */
    private int f1250y;

    /* renamed from: z, reason: collision with root package name */
    private o0 f1251z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: i, reason: collision with root package name */
        int f1252i;

        /* renamed from: j, reason: collision with root package name */
        boolean f1253j;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i8) {
                return new SavedState[i8];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1252i = parcel.readInt();
            this.f1253j = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f1252i);
            parcel.writeInt(this.f1253j ? 1 : 0);
        }
    }

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            f fVar = Toolbar.this.M;
            if (fVar != null) {
                return fVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.O();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    private class d implements androidx.appcompat.view.menu.j {

        /* renamed from: g, reason: collision with root package name */
        androidx.appcompat.view.menu.e f1257g;

        /* renamed from: h, reason: collision with root package name */
        androidx.appcompat.view.menu.g f1258h;

        d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(androidx.appcompat.view.menu.e eVar, boolean z8) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void c(boolean z8) {
            if (this.f1258h != null) {
                androidx.appcompat.view.menu.e eVar = this.f1257g;
                boolean z9 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            break;
                        }
                        if (this.f1257g.getItem(i8) == this.f1258h) {
                            z9 = true;
                            break;
                        }
                        i8++;
                    }
                }
                if (z9) {
                    return;
                }
                e(this.f1257g, this.f1258h);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f1240o;
            if (callback instanceof g.c) {
                ((g.c) callback).d();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1240o);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1239n);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1240o = null;
            toolbar3.a();
            this.f1258h = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f1239n.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1239n);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1239n);
            }
            Toolbar.this.f1240o = gVar.getActionView();
            this.f1258h = gVar;
            ViewParent parent2 = Toolbar.this.f1240o.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1240o);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f740a = 8388611 | (toolbar4.f1245t & 112);
                eVarGenerateDefaultLayoutParams.f1260b = 2;
                toolbar4.f1240o.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1240o);
            }
            Toolbar.this.G();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f1240o;
            if (callback instanceof g.c) {
                ((g.c) callback).c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void h(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f1257g;
            if (eVar2 != null && (gVar = this.f1258h) != null) {
                eVar2.f(gVar);
            }
            this.f1257g = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean j(androidx.appcompat.view.menu.m mVar) {
            return false;
        }
    }

    public static class e extends a.C0017a {

        /* renamed from: b, reason: collision with root package name */
        int f1260b;

        public e(int i8, int i9) {
            super(i8, i9);
            this.f1260b = 0;
            this.f740a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1260b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1260b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1260b = 0;
            a(marginLayoutParams);
        }

        public e(a.C0017a c0017a) {
            super(c0017a);
            this.f1260b = 0;
        }

        public e(e eVar) {
            super((a.C0017a) eVar);
            this.f1260b = 0;
            this.f1260b = eVar.f1260b;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    public interface f {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.C = 8388627;
        this.J = new ArrayList<>();
        this.K = new ArrayList<>();
        this.L = new int[2];
        this.N = new a();
        this.U = new b();
        Context context2 = getContext();
        int[] iArr = R.styleable.Toolbar;
        w0 w0VarU = w0.u(context2, attributeSet, iArr, i8, 0);
        androidx.core.view.v.R(this, context, iArr, attributeSet, w0VarU.q(), i8, 0);
        this.f1243r = w0VarU.m(R.styleable.Toolbar_titleTextAppearance, 0);
        this.f1244s = w0VarU.m(R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.C = w0VarU.k(R.styleable.Toolbar_android_gravity, this.C);
        this.f1245t = w0VarU.k(R.styleable.Toolbar_buttonGravity, 48);
        int iD = w0VarU.d(R.styleable.Toolbar_titleMargin, 0);
        int i9 = R.styleable.Toolbar_titleMargins;
        iD = w0VarU.r(i9) ? w0VarU.d(i9, iD) : iD;
        this.f1250y = iD;
        this.f1249x = iD;
        this.f1248w = iD;
        this.f1247v = iD;
        int iD2 = w0VarU.d(R.styleable.Toolbar_titleMarginStart, -1);
        if (iD2 >= 0) {
            this.f1247v = iD2;
        }
        int iD3 = w0VarU.d(R.styleable.Toolbar_titleMarginEnd, -1);
        if (iD3 >= 0) {
            this.f1248w = iD3;
        }
        int iD4 = w0VarU.d(R.styleable.Toolbar_titleMarginTop, -1);
        if (iD4 >= 0) {
            this.f1249x = iD4;
        }
        int iD5 = w0VarU.d(R.styleable.Toolbar_titleMarginBottom, -1);
        if (iD5 >= 0) {
            this.f1250y = iD5;
        }
        this.f1246u = w0VarU.e(R.styleable.Toolbar_maxButtonHeight, -1);
        int iD6 = w0VarU.d(R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int iD7 = w0VarU.d(R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int iE = w0VarU.e(R.styleable.Toolbar_contentInsetLeft, 0);
        int iE2 = w0VarU.e(R.styleable.Toolbar_contentInsetRight, 0);
        h();
        this.f1251z.e(iE, iE2);
        if (iD6 != Integer.MIN_VALUE || iD7 != Integer.MIN_VALUE) {
            this.f1251z.g(iD6, iD7);
        }
        this.A = w0VarU.d(R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.B = w0VarU.d(R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1237l = w0VarU.f(R.styleable.Toolbar_collapseIcon);
        this.f1238m = w0VarU.o(R.styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceO = w0VarU.o(R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceO)) {
            setTitle(charSequenceO);
        }
        CharSequence charSequenceO2 = w0VarU.o(R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceO2)) {
            setSubtitle(charSequenceO2);
        }
        this.f1241p = getContext();
        setPopupTheme(w0VarU.m(R.styleable.Toolbar_popupTheme, 0));
        Drawable drawableF = w0VarU.f(R.styleable.Toolbar_navigationIcon);
        if (drawableF != null) {
            setNavigationIcon(drawableF);
        }
        CharSequence charSequenceO3 = w0VarU.o(R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceO3)) {
            setNavigationContentDescription(charSequenceO3);
        }
        Drawable drawableF2 = w0VarU.f(R.styleable.Toolbar_logo);
        if (drawableF2 != null) {
            setLogo(drawableF2);
        }
        CharSequence charSequenceO4 = w0VarU.o(R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceO4)) {
            setLogoDescription(charSequenceO4);
        }
        int i10 = R.styleable.Toolbar_titleTextColor;
        if (w0VarU.r(i10)) {
            setTitleTextColor(w0VarU.c(i10));
        }
        int i11 = R.styleable.Toolbar_subtitleTextColor;
        if (w0VarU.r(i11)) {
            setSubtitleTextColor(w0VarU.c(i11));
        }
        int i12 = R.styleable.Toolbar_menu;
        if (w0VarU.r(i12)) {
            x(w0VarU.m(i12, 0));
        }
        w0VarU.v();
    }

    private int B(View view, int i8, int[] iArr, int i9) {
        e eVar = (e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = i8 + Math.max(0, i10);
        iArr[0] = Math.max(0, -i10);
        int iQ = q(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
    }

    private int C(View view, int i8, int[] iArr, int i9) {
        e eVar = (e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i8 - Math.max(0, i10);
        iArr[1] = Math.max(0, -i10);
        int iQ = q(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    private int D(View view, int i8, int i9, int i10, int i11, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i12 = marginLayoutParams.leftMargin - iArr[0];
        int i13 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i12) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i12);
        iArr[1] = Math.max(0, -i13);
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + iMax + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void E(View view, int i8, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void F() {
        removeCallbacks(this.U);
        post(this.U);
    }

    private boolean M() {
        if (!this.T) {
            return false;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (N(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean N(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i8) {
        boolean z8 = androidx.core.view.v.t(this) == 1;
        int childCount = getChildCount();
        int iA = androidx.core.view.e.a(i8, androidx.core.view.v.t(this));
        list.clear();
        if (!z8) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f1260b == 0 && N(childAt) && p(eVar.f740a) == iA) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt2 = getChildAt(i10);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f1260b == 0 && N(childAt2) && p(eVar2.f740a) == iA) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z8) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        e eVarGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        eVarGenerateDefaultLayoutParams.f1260b = 1;
        if (!z8 || this.f1240o == null) {
            addView(view, eVarGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.K.add(view);
        }
    }

    private MenuInflater getMenuInflater() {
        return new g.g(getContext());
    }

    private void h() {
        if (this.f1251z == null) {
            this.f1251z = new o0();
        }
    }

    private void i() {
        if (this.f1236k == null) {
            this.f1236k = new o(getContext());
        }
    }

    private void j() {
        k();
        if (this.f1232g.L() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f1232g.getMenu();
            if (this.Q == null) {
                this.Q = new d();
            }
            this.f1232g.setExpandedActionViewsExclusive(true);
            eVar.c(this.Q, this.f1241p);
        }
    }

    private void k() {
        if (this.f1232g == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1232g = actionMenuView;
            actionMenuView.setPopupTheme(this.f1242q);
            this.f1232g.setOnMenuItemClickListener(this.N);
            this.f1232g.M(this.R, this.S);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f740a = 8388613 | (this.f1245t & 112);
            this.f1232g.setLayoutParams(eVarGenerateDefaultLayoutParams);
            c(this.f1232g, false);
        }
    }

    private void l() {
        if (this.f1235j == null) {
            this.f1235j = new m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f740a = 8388611 | (this.f1245t & 112);
            this.f1235j.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i8) {
        int iT = androidx.core.view.v.t(this);
        int iA = androidx.core.view.e.a(i8, iT) & 7;
        return (iA == 1 || iA == 3 || iA == 5) ? iA : iT == 1 ? 5 : 3;
    }

    private int q(View view, int i8) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i8 > 0 ? (measuredHeight - i8) / 2 : 0;
        int iR = r(eVar.f740a);
        if (iR == 48) {
            return getPaddingTop() - i9;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i9;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i10) {
            iMax = i10;
        } else {
            int i11 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i11 < i12) {
                iMax = Math.max(0, iMax - (i12 - i11));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i8) {
        int i9 = i8 & 112;
        return (i9 == 16 || i9 == 48 || i9 == 80) ? i9 : this.C & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.h.b(marginLayoutParams) + androidx.core.view.h.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i8 = iArr[0];
        int i9 = iArr[1];
        int size = list.size();
        int i10 = 0;
        int measuredWidth = 0;
        while (i10 < size) {
            View view = list.get(i10);
            e eVar = (e) view.getLayoutParams();
            int i11 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - i8;
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - i9;
            int iMax = Math.max(0, i11);
            int iMax2 = Math.max(0, i12);
            int iMax3 = Math.max(0, -i11);
            int iMax4 = Math.max(0, -i12);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i10++;
            i9 = iMax4;
            i8 = iMax3;
        }
        return measuredWidth;
    }

    private boolean y(View view) {
        return view.getParent() == this || this.K.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f1232g;
        return actionMenuView != null && actionMenuView.H();
    }

    void G() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((e) childAt.getLayoutParams()).f1260b != 2 && childAt != this.f1232g) {
                removeViewAt(childCount);
                this.K.add(childAt);
            }
        }
    }

    public void H(int i8, int i9) {
        h();
        this.f1251z.g(i8, i9);
    }

    public void I(androidx.appcompat.view.menu.e eVar, androidx.appcompat.widget.c cVar) {
        if (eVar == null && this.f1232g == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarL = this.f1232g.L();
        if (eVarL == eVar) {
            return;
        }
        if (eVarL != null) {
            eVarL.O(this.P);
            eVarL.O(this.Q);
        }
        if (this.Q == null) {
            this.Q = new d();
        }
        cVar.G(true);
        if (eVar != null) {
            eVar.c(cVar, this.f1241p);
            eVar.c(this.Q, this.f1241p);
        } else {
            cVar.h(this.f1241p, null);
            this.Q.h(this.f1241p, null);
            cVar.c(true);
            this.Q.c(true);
        }
        this.f1232g.setPopupTheme(this.f1242q);
        this.f1232g.setPresenter(cVar);
        this.P = cVar;
    }

    public void J(j.a aVar, e.a aVar2) {
        this.R = aVar;
        this.S = aVar2;
        ActionMenuView actionMenuView = this.f1232g;
        if (actionMenuView != null) {
            actionMenuView.M(aVar, aVar2);
        }
    }

    public void K(Context context, int i8) {
        this.f1244s = i8;
        TextView textView = this.f1234i;
        if (textView != null) {
            textView.setTextAppearance(context, i8);
        }
    }

    public void L(Context context, int i8) {
        this.f1243r = i8;
        TextView textView = this.f1233h;
        if (textView != null) {
            textView.setTextAppearance(context, i8);
        }
    }

    public boolean O() {
        ActionMenuView actionMenuView = this.f1232g;
        return actionMenuView != null && actionMenuView.N();
    }

    void a() {
        for (int size = this.K.size() - 1; size >= 0; size--) {
            addView(this.K.get(size));
        }
        this.K.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1232g) != null && actionMenuView.I();
    }

    public void e() {
        d dVar = this.Q;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f1258h;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f1232g;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f1239n == null) {
            m mVar = new m(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f1239n = mVar;
            mVar.setImageDrawable(this.f1237l);
            this.f1239n.setContentDescription(this.f1238m);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f740a = 8388611 | (this.f1245t & 112);
            eVarGenerateDefaultLayoutParams.f1260b = 2;
            this.f1239n.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.f1239n.setOnClickListener(new c());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1239n;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1239n;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        o0 o0Var = this.f1251z;
        if (o0Var != null) {
            return o0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i8 = this.B;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        o0 o0Var = this.f1251z;
        if (o0Var != null) {
            return o0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        o0 o0Var = this.f1251z;
        if (o0Var != null) {
            return o0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        o0 o0Var = this.f1251z;
        if (o0Var != null) {
            return o0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i8 = this.A;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarL;
        ActionMenuView actionMenuView = this.f1232g;
        return actionMenuView != null && (eVarL = actionMenuView.L()) != null && eVarL.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.B, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return androidx.core.view.v.t(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return androidx.core.view.v.t(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.A, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1236k;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1236k;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f1232g.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1235j;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1235j;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.P;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f1232g.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1241p;
    }

    public int getPopupTheme() {
        return this.f1242q;
    }

    public CharSequence getSubtitle() {
        return this.E;
    }

    final TextView getSubtitleTextView() {
        return this.f1234i;
    }

    public CharSequence getTitle() {
        return this.D;
    }

    public int getTitleMarginBottom() {
        return this.f1250y;
    }

    public int getTitleMarginEnd() {
        return this.f1248w;
    }

    public int getTitleMarginStart() {
        return this.f1247v;
    }

    public int getTitleMarginTop() {
        return this.f1249x;
    }

    final TextView getTitleTextView() {
        return this.f1233h;
    }

    public d0 getWrapper() {
        if (this.O == null) {
            this.O = new x0(this, true);
        }
        return this.O;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof a.C0017a ? new e((a.C0017a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.U);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.I = false;
        }
        if (!this.I) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.I = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.I = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0295 A[LOOP:0: B:109:0x0293->B:110:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b7 A[LOOP:1: B:112:0x02b5->B:113:0x02b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f0 A[LOOP:2: B:121:0x02ee->B:122:0x02f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.L;
        boolean zB = c1.b(this);
        int i10 = !zB ? 1 : 0;
        if (N(this.f1235j)) {
            E(this.f1235j, i8, 0, i9, 0, this.f1246u);
            measuredWidth = this.f1235j.getMeasuredWidth() + s(this.f1235j);
            iMax = Math.max(0, this.f1235j.getMeasuredHeight() + t(this.f1235j));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1235j.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (N(this.f1239n)) {
            E(this.f1239n, i8, 0, i9, 0, this.f1246u);
            measuredWidth = this.f1239n.getMeasuredWidth() + s(this.f1239n);
            iMax = Math.max(iMax, this.f1239n.getMeasuredHeight() + t(this.f1239n));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1239n.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = 0 + Math.max(currentContentInsetStart, measuredWidth);
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (N(this.f1232g)) {
            E(this.f1232g, i8, iMax3, i9, 0, this.f1246u);
            measuredWidth2 = this.f1232g.getMeasuredWidth() + s(this.f1232g);
            iMax = Math.max(iMax, this.f1232g.getMeasuredHeight() + t(this.f1232g));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1232g.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i10] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (N(this.f1240o)) {
            iMax4 += D(this.f1240o, i8, iMax4, i9, 0, iArr);
            iMax = Math.max(iMax, this.f1240o.getMeasuredHeight() + t(this.f1240o));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1240o.getMeasuredState());
        }
        if (N(this.f1236k)) {
            iMax4 += D(this.f1236k, i8, iMax4, i9, 0, iArr);
            iMax = Math.max(iMax, this.f1236k.getMeasuredHeight() + t(this.f1236k));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1236k.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((e) childAt.getLayoutParams()).f1260b == 0 && N(childAt)) {
                iMax4 += D(childAt, i8, iMax4, i9, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i12 = this.f1249x + this.f1250y;
        int i13 = this.f1247v + this.f1248w;
        if (N(this.f1233h)) {
            D(this.f1233h, i8, iMax4 + i13, i9, i12, iArr);
            int measuredWidth3 = this.f1233h.getMeasuredWidth() + s(this.f1233h);
            measuredHeight = this.f1233h.getMeasuredHeight() + t(this.f1233h);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1233h.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (N(this.f1234i)) {
            iMax2 = Math.max(iMax2, D(this.f1234i, i8, iMax4 + i13, i9, measuredHeight + i12, iArr));
            measuredHeight += this.f1234i.getMeasuredHeight() + t(this.f1234i);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1234i.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i8, (-16777216) & iCombineMeasuredStates2), M() ? 0 : View.resolveSizeAndState(Math.max(iMax5 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i9, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        ActionMenuView actionMenuView = this.f1232g;
        androidx.appcompat.view.menu.e eVarL = actionMenuView != null ? actionMenuView.L() : null;
        int i8 = savedState.f1252i;
        if (i8 != 0 && this.Q != null && eVarL != null && (menuItemFindItem = eVarL.findItem(i8)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f1253j) {
            F();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i8);
        }
        h();
        this.f1251z.f(i8 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        d dVar = this.Q;
        if (dVar != null && (gVar = dVar.f1258h) != null) {
            savedState.f1252i = gVar.getItemId();
        }
        savedState.f1253j = A();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.H = false;
        }
        if (!this.H) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.H = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.H = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i8) {
        setCollapseContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f1239n;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i8) {
        setCollapseIcon(e.a.d(getContext(), i8));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f1239n.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1239n;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1237l);
            }
        }
    }

    public void setCollapsible(boolean z8) {
        this.T = z8;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.B) {
            this.B = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.A) {
            this.A = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i8) {
        setLogo(e.a.d(getContext(), i8));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!y(this.f1236k)) {
                c(this.f1236k, true);
            }
        } else {
            ImageView imageView = this.f1236k;
            if (imageView != null && y(imageView)) {
                removeView(this.f1236k);
                this.K.remove(this.f1236k);
            }
        }
        ImageView imageView2 = this.f1236k;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i8) {
        setLogoDescription(getContext().getText(i8));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f1236k;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i8) {
        setNavigationContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f1235j;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i8) {
        setNavigationIcon(e.a.d(getContext(), i8));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!y(this.f1235j)) {
                c(this.f1235j, true);
            }
        } else {
            ImageButton imageButton = this.f1235j;
            if (imageButton != null && y(imageButton)) {
                removeView(this.f1235j);
                this.K.remove(this.f1235j);
            }
        }
        ImageButton imageButton2 = this.f1235j;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f1235j.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.M = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f1232g.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i8) {
        if (this.f1242q != i8) {
            this.f1242q = i8;
            if (i8 == 0) {
                this.f1241p = getContext();
            } else {
                this.f1241p = new ContextThemeWrapper(getContext(), i8);
            }
        }
    }

    public void setSubtitle(int i8) {
        setSubtitle(getContext().getText(i8));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1234i;
            if (textView != null && y(textView)) {
                removeView(this.f1234i);
                this.K.remove(this.f1234i);
            }
        } else {
            if (this.f1234i == null) {
                Context context = getContext();
                z zVar = new z(context);
                this.f1234i = zVar;
                zVar.setSingleLine();
                this.f1234i.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f1244s;
                if (i8 != 0) {
                    this.f1234i.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.G;
                if (colorStateList != null) {
                    this.f1234i.setTextColor(colorStateList);
                }
            }
            if (!y(this.f1234i)) {
                c(this.f1234i, true);
            }
        }
        TextView textView2 = this.f1234i;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.E = charSequence;
    }

    public void setSubtitleTextColor(int i8) {
        setSubtitleTextColor(ColorStateList.valueOf(i8));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.G = colorStateList;
        TextView textView = this.f1234i;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i8) {
        setTitle(getContext().getText(i8));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1233h;
            if (textView != null && y(textView)) {
                removeView(this.f1233h);
                this.K.remove(this.f1233h);
            }
        } else {
            if (this.f1233h == null) {
                Context context = getContext();
                z zVar = new z(context);
                this.f1233h = zVar;
                zVar.setSingleLine();
                this.f1233h.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f1243r;
                if (i8 != 0) {
                    this.f1233h.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.F;
                if (colorStateList != null) {
                    this.f1233h.setTextColor(colorStateList);
                }
            }
            if (!y(this.f1233h)) {
                c(this.f1233h, true);
            }
        }
        TextView textView2 = this.f1233h;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.D = charSequence;
    }

    public void setTitleMarginBottom(int i8) {
        this.f1250y = i8;
        requestLayout();
    }

    public void setTitleMarginEnd(int i8) {
        this.f1248w = i8;
        requestLayout();
    }

    public void setTitleMarginStart(int i8) {
        this.f1247v = i8;
        requestLayout();
    }

    public void setTitleMarginTop(int i8) {
        this.f1249x = i8;
        requestLayout();
    }

    public void setTitleTextColor(int i8) {
        setTitleTextColor(ColorStateList.valueOf(i8));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.F = colorStateList;
        TextView textView = this.f1233h;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        d dVar = this.Q;
        return (dVar == null || dVar.f1258h == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f1232g;
        return actionMenuView != null && actionMenuView.F();
    }

    public void x(int i8) {
        getMenuInflater().inflate(i8, getMenu());
    }

    public boolean z() {
        ActionMenuView actionMenuView = this.f1232g;
        return actionMenuView != null && actionMenuView.G();
    }
}
