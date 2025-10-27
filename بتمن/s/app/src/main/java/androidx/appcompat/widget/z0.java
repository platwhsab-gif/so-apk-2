package androidx.appcompat.widget;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
class z0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: p, reason: collision with root package name */
    private static z0 f1588p;

    /* renamed from: q, reason: collision with root package name */
    private static z0 f1589q;

    /* renamed from: g, reason: collision with root package name */
    private final View f1590g;

    /* renamed from: h, reason: collision with root package name */
    private final CharSequence f1591h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1592i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f1593j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f1594k = new b();

    /* renamed from: l, reason: collision with root package name */
    private int f1595l;

    /* renamed from: m, reason: collision with root package name */
    private int f1596m;

    /* renamed from: n, reason: collision with root package name */
    private a1 f1597n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1598o;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            z0.this.g(false);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z0.this.c();
        }
    }

    private z0(View view, CharSequence charSequence) {
        this.f1590g = view;
        this.f1591h = charSequence;
        this.f1592i = androidx.core.view.x.a(ViewConfiguration.get(view.getContext()));
        b();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void a() {
        this.f1590g.removeCallbacks(this.f1593j);
    }

    private void b() {
        this.f1595l = Integer.MAX_VALUE;
        this.f1596m = Integer.MAX_VALUE;
    }

    private void d() {
        this.f1590g.postDelayed(this.f1593j, ViewConfiguration.getLongPressTimeout());
    }

    private static void e(z0 z0Var) {
        z0 z0Var2 = f1588p;
        if (z0Var2 != null) {
            z0Var2.a();
        }
        f1588p = z0Var;
        if (z0Var != null) {
            z0Var.d();
        }
    }

    public static void f(View view, CharSequence charSequence) {
        z0 z0Var = f1588p;
        if (z0Var != null && z0Var.f1590g == view) {
            e(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new z0(view, charSequence);
            return;
        }
        z0 z0Var2 = f1589q;
        if (z0Var2 != null && z0Var2.f1590g == view) {
            z0Var2.c();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean h(MotionEvent motionEvent) {
        int x8 = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        if (Math.abs(x8 - this.f1595l) <= this.f1592i && Math.abs(y8 - this.f1596m) <= this.f1592i) {
            return false;
        }
        this.f1595l = x8;
        this.f1596m = y8;
        return true;
    }

    void c() {
        if (f1589q == this) {
            f1589q = null;
            a1 a1Var = this.f1597n;
            if (a1Var != null) {
                a1Var.c();
                this.f1597n = null;
                b();
                this.f1590g.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1588p == this) {
            e(null);
        }
        this.f1590g.removeCallbacks(this.f1594k);
    }

    void g(boolean z8) throws Resources.NotFoundException {
        long longPressTimeout;
        if (androidx.core.view.v.D(this.f1590g)) {
            e(null);
            z0 z0Var = f1589q;
            if (z0Var != null) {
                z0Var.c();
            }
            f1589q = this;
            this.f1598o = z8;
            a1 a1Var = new a1(this.f1590g.getContext());
            this.f1597n = a1Var;
            a1Var.e(this.f1590g, this.f1595l, this.f1596m, this.f1598o, this.f1591h);
            this.f1590g.addOnAttachStateChangeListener(this);
            if (this.f1598o) {
                longPressTimeout = 2500;
            } else {
                longPressTimeout = ((androidx.core.view.v.z(this.f1590g) & 1) == 1 ? 3000L : 15000L) - ViewConfiguration.getLongPressTimeout();
            }
            this.f1590g.removeCallbacks(this.f1594k);
            this.f1590g.postDelayed(this.f1594k, longPressTimeout);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1597n != null && this.f1598o) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1590g.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                b();
                c();
            }
        } else if (this.f1590g.isEnabled() && this.f1597n == null && h(motionEvent)) {
            e(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f1595l = view.getWidth() / 2;
        this.f1596m = view.getHeight() / 2;
        g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        c();
    }
}
