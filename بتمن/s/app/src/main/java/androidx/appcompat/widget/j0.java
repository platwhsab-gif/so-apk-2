package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class j0 implements h.e {
    private static Method M;
    private static Method N;
    private static Method O;
    private AdapterView.OnItemClickListener A;
    private AdapterView.OnItemSelectedListener B;
    final g C;
    private final f D;
    private final e E;
    private final c F;
    private Runnable G;
    final Handler H;
    private final Rect I;
    private Rect J;
    private boolean K;
    PopupWindow L;

    /* renamed from: g, reason: collision with root package name */
    private Context f1400g;

    /* renamed from: h, reason: collision with root package name */
    private ListAdapter f1401h;

    /* renamed from: i, reason: collision with root package name */
    f0 f1402i;

    /* renamed from: j, reason: collision with root package name */
    private int f1403j;

    /* renamed from: k, reason: collision with root package name */
    private int f1404k;

    /* renamed from: l, reason: collision with root package name */
    private int f1405l;

    /* renamed from: m, reason: collision with root package name */
    private int f1406m;

    /* renamed from: n, reason: collision with root package name */
    private int f1407n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1408o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1409p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1410q;

    /* renamed from: r, reason: collision with root package name */
    private int f1411r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1412s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1413t;

    /* renamed from: u, reason: collision with root package name */
    int f1414u;

    /* renamed from: v, reason: collision with root package name */
    private View f1415v;

    /* renamed from: w, reason: collision with root package name */
    private int f1416w;

    /* renamed from: x, reason: collision with root package name */
    private DataSetObserver f1417x;

    /* renamed from: y, reason: collision with root package name */
    private View f1418y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f1419z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewS = j0.this.s();
            if (viewS == null || viewS.getWindowToken() == null) {
                return;
            }
            j0.this.K();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
            f0 f0Var;
            if (i8 == -1 || (f0Var = j0.this.f1402i) == null) {
                return;
            }
            f0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    private class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.this.q();
        }
    }

    private class d extends DataSetObserver {
        d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (j0.this.a()) {
                j0.this.K();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            j0.this.dismiss();
        }
    }

    private class e implements AbsListView.OnScrollListener {
        e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i8) {
            if (i8 != 1 || j0.this.v() || j0.this.L.getContentView() == null) {
                return;
            }
            j0 j0Var = j0.this;
            j0Var.H.removeCallbacks(j0Var.C);
            j0.this.C.run();
        }
    }

    private class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x8 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = j0.this.L) != null && popupWindow.isShowing() && x8 >= 0 && x8 < j0.this.L.getWidth() && y8 >= 0 && y8 < j0.this.L.getHeight()) {
                j0 j0Var = j0.this;
                j0Var.H.postDelayed(j0Var.C, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            j0 j0Var2 = j0.this;
            j0Var2.H.removeCallbacks(j0Var2.C);
            return false;
        }
    }

    private class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0 f0Var = j0.this.f1402i;
            if (f0Var == null || !androidx.core.view.v.D(f0Var) || j0.this.f1402i.getCount() <= j0.this.f1402i.getChildCount()) {
                return;
            }
            int childCount = j0.this.f1402i.getChildCount();
            j0 j0Var = j0.this;
            if (childCount <= j0Var.f1414u) {
                j0Var.L.setInputMethodMode(2);
                j0.this.K();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                M = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                O = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                N = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public j0(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public j0(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f1403j = -2;
        this.f1404k = -2;
        this.f1407n = 1002;
        this.f1411r = 0;
        this.f1412s = false;
        this.f1413t = false;
        this.f1414u = Integer.MAX_VALUE;
        this.f1416w = 0;
        this.C = new g();
        this.D = new f();
        this.E = new e();
        this.F = new c();
        this.I = new Rect();
        this.f1400g = context;
        this.H = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ListPopupWindow, i8, i9);
        this.f1405l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1406m = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1408o = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        q qVar = new q(context, attributeSet, i8, i9);
        this.L = qVar;
        qVar.setInputMethodMode(1);
    }

    private void I(boolean z8) {
        if (Build.VERSION.SDK_INT > 28) {
            this.L.setIsClippedToScreen(z8);
            return;
        }
        Method method = M;
        if (method != null) {
            try {
                method.invoke(this.L, Boolean.valueOf(z8));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012b A[PHI: r1
  0x012b: PHI (r1v1 int) = (r1v0 int), (r1v6 int) binds: [B:45:0x0120, B:47:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int p() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.j0.p():int");
    }

    private int t(View view, int i8, boolean z8) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.L.getMaxAvailableHeight(view, i8, z8);
        }
        Method method = N;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.L, view, Integer.valueOf(i8), Boolean.valueOf(z8))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.L.getMaxAvailableHeight(view, i8);
    }

    private void x() {
        View view = this.f1415v;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1415v);
            }
        }
    }

    public void A(int i8) {
        Drawable background = this.L.getBackground();
        if (background == null) {
            M(i8);
            return;
        }
        background.getPadding(this.I);
        Rect rect = this.I;
        this.f1404k = rect.left + rect.right + i8;
    }

    public void B(int i8) {
        this.f1411r = i8;
    }

    public void C(Rect rect) {
        this.J = rect != null ? new Rect(rect) : null;
    }

    public void D(int i8) {
        this.L.setInputMethodMode(i8);
    }

    public void E(boolean z8) {
        this.K = z8;
        this.L.setFocusable(z8);
    }

    public void F(PopupWindow.OnDismissListener onDismissListener) {
        this.L.setOnDismissListener(onDismissListener);
    }

    public void G(AdapterView.OnItemClickListener onItemClickListener) {
        this.A = onItemClickListener;
    }

    public void H(boolean z8) {
        this.f1410q = true;
        this.f1409p = z8;
    }

    public void J(int i8) {
        this.f1416w = i8;
    }

    @Override // h.e
    public void K() {
        int iP = p();
        boolean zV = v();
        androidx.core.widget.h.b(this.L, this.f1407n);
        if (this.L.isShowing()) {
            if (androidx.core.view.v.D(s())) {
                int width = this.f1404k;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = s().getWidth();
                }
                int i8 = this.f1403j;
                if (i8 == -1) {
                    if (!zV) {
                        iP = -1;
                    }
                    if (zV) {
                        this.L.setWidth(this.f1404k == -1 ? -1 : 0);
                        this.L.setHeight(0);
                    } else {
                        this.L.setWidth(this.f1404k == -1 ? -1 : 0);
                        this.L.setHeight(-1);
                    }
                } else if (i8 != -2) {
                    iP = i8;
                }
                this.L.setOutsideTouchable((this.f1413t || this.f1412s) ? false : true);
                this.L.update(s(), this.f1405l, this.f1406m, width < 0 ? -1 : width, iP < 0 ? -1 : iP);
                return;
            }
            return;
        }
        int width2 = this.f1404k;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = s().getWidth();
        }
        int i9 = this.f1403j;
        if (i9 == -1) {
            iP = -1;
        } else if (i9 != -2) {
            iP = i9;
        }
        this.L.setWidth(width2);
        this.L.setHeight(iP);
        I(true);
        this.L.setOutsideTouchable((this.f1413t || this.f1412s) ? false : true);
        this.L.setTouchInterceptor(this.D);
        if (this.f1410q) {
            androidx.core.widget.h.a(this.L, this.f1409p);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = O;
            if (method != null) {
                try {
                    method.invoke(this.L, this.J);
                } catch (Exception e8) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e8);
                }
            }
        } else {
            this.L.setEpicenterBounds(this.J);
        }
        androidx.core.widget.h.c(this.L, s(), this.f1405l, this.f1406m, this.f1411r);
        this.f1402i.setSelection(-1);
        if (!this.K || this.f1402i.isInTouchMode()) {
            q();
        }
        if (this.K) {
            return;
        }
        this.H.post(this.F);
    }

    public void L(int i8) {
        f0 f0Var = this.f1402i;
        if (!a() || f0Var == null) {
            return;
        }
        f0Var.setListSelectionHidden(false);
        f0Var.setSelection(i8);
        if (f0Var.getChoiceMode() != 0) {
            f0Var.setItemChecked(i8, true);
        }
    }

    public void M(int i8) {
        this.f1404k = i8;
    }

    @Override // h.e
    public boolean a() {
        return this.L.isShowing();
    }

    public int b() {
        return this.f1405l;
    }

    public void d(int i8) {
        this.f1405l = i8;
    }

    @Override // h.e
    public void dismiss() {
        this.L.dismiss();
        x();
        this.L.setContentView(null);
        this.f1402i = null;
        this.H.removeCallbacks(this.C);
    }

    public Drawable g() {
        return this.L.getBackground();
    }

    @Override // h.e
    public ListView i() {
        return this.f1402i;
    }

    public void j(Drawable drawable) {
        this.L.setBackgroundDrawable(drawable);
    }

    public void k(int i8) {
        this.f1406m = i8;
        this.f1408o = true;
    }

    public int n() {
        if (this.f1408o) {
            return this.f1406m;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1417x;
        if (dataSetObserver == null) {
            this.f1417x = new d();
        } else {
            ListAdapter listAdapter2 = this.f1401h;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1401h = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1417x);
        }
        f0 f0Var = this.f1402i;
        if (f0Var != null) {
            f0Var.setAdapter(this.f1401h);
        }
    }

    public void q() {
        f0 f0Var = this.f1402i;
        if (f0Var != null) {
            f0Var.setListSelectionHidden(true);
            f0Var.requestLayout();
        }
    }

    f0 r(Context context, boolean z8) {
        return new f0(context, z8);
    }

    public View s() {
        return this.f1418y;
    }

    public int u() {
        return this.f1404k;
    }

    public boolean v() {
        return this.L.getInputMethodMode() == 2;
    }

    public boolean w() {
        return this.K;
    }

    public void y(View view) {
        this.f1418y = view;
    }

    public void z(int i8) {
        this.L.setAnimationStyle(i8);
    }
}
