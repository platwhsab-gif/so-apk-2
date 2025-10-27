package f;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;

/* loaded from: classes.dex */
class b extends Drawable implements Drawable.Callback {

    /* renamed from: g, reason: collision with root package name */
    private d f11411g;

    /* renamed from: h, reason: collision with root package name */
    private Rect f11412h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f11413i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f11414j;

    /* renamed from: l, reason: collision with root package name */
    private boolean f11416l;

    /* renamed from: n, reason: collision with root package name */
    private boolean f11418n;

    /* renamed from: o, reason: collision with root package name */
    private Runnable f11419o;

    /* renamed from: p, reason: collision with root package name */
    private long f11420p;

    /* renamed from: q, reason: collision with root package name */
    private long f11421q;

    /* renamed from: r, reason: collision with root package name */
    private c f11422r;

    /* renamed from: k, reason: collision with root package name */
    private int f11415k = 255;

    /* renamed from: m, reason: collision with root package name */
    private int f11417m = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* renamed from: f.b$b, reason: collision with other inner class name */
    private static class C0110b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    static class c implements Drawable.Callback {

        /* renamed from: g, reason: collision with root package name */
        private Drawable.Callback f11424g;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f11424g;
            this.f11424g = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f11424g = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
            Drawable.Callback callback = this.f11424g;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j8);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f11424g;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a, reason: collision with root package name */
        final b f11425a;

        /* renamed from: b, reason: collision with root package name */
        Resources f11426b;

        /* renamed from: c, reason: collision with root package name */
        int f11427c;

        /* renamed from: d, reason: collision with root package name */
        int f11428d;

        /* renamed from: e, reason: collision with root package name */
        int f11429e;

        /* renamed from: f, reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f11430f;

        /* renamed from: g, reason: collision with root package name */
        Drawable[] f11431g;

        /* renamed from: h, reason: collision with root package name */
        int f11432h;

        /* renamed from: i, reason: collision with root package name */
        boolean f11433i;

        /* renamed from: j, reason: collision with root package name */
        boolean f11434j;

        /* renamed from: k, reason: collision with root package name */
        Rect f11435k;

        /* renamed from: l, reason: collision with root package name */
        boolean f11436l;

        /* renamed from: m, reason: collision with root package name */
        boolean f11437m;

        /* renamed from: n, reason: collision with root package name */
        int f11438n;

        /* renamed from: o, reason: collision with root package name */
        int f11439o;

        /* renamed from: p, reason: collision with root package name */
        int f11440p;

        /* renamed from: q, reason: collision with root package name */
        int f11441q;

        /* renamed from: r, reason: collision with root package name */
        boolean f11442r;

        /* renamed from: s, reason: collision with root package name */
        int f11443s;

        /* renamed from: t, reason: collision with root package name */
        boolean f11444t;

        /* renamed from: u, reason: collision with root package name */
        boolean f11445u;

        /* renamed from: v, reason: collision with root package name */
        boolean f11446v;

        /* renamed from: w, reason: collision with root package name */
        boolean f11447w;

        /* renamed from: x, reason: collision with root package name */
        boolean f11448x;

        /* renamed from: y, reason: collision with root package name */
        boolean f11449y;

        /* renamed from: z, reason: collision with root package name */
        int f11450z;

        d(d dVar, b bVar, Resources resources) {
            this.f11433i = false;
            this.f11436l = false;
            this.f11448x = true;
            this.A = 0;
            this.B = 0;
            this.f11425a = bVar;
            this.f11426b = resources != null ? resources : dVar != null ? dVar.f11426b : null;
            int iF = b.f(resources, dVar != null ? dVar.f11427c : 0);
            this.f11427c = iF;
            if (dVar == null) {
                this.f11431g = new Drawable[10];
                this.f11432h = 0;
                return;
            }
            this.f11428d = dVar.f11428d;
            this.f11429e = dVar.f11429e;
            this.f11446v = true;
            this.f11447w = true;
            this.f11433i = dVar.f11433i;
            this.f11436l = dVar.f11436l;
            this.f11448x = dVar.f11448x;
            this.f11449y = dVar.f11449y;
            this.f11450z = dVar.f11450z;
            this.A = dVar.A;
            this.B = dVar.B;
            this.C = dVar.C;
            this.D = dVar.D;
            this.E = dVar.E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.H = dVar.H;
            this.I = dVar.I;
            if (dVar.f11427c == iF) {
                if (dVar.f11434j) {
                    this.f11435k = dVar.f11435k != null ? new Rect(dVar.f11435k) : null;
                    this.f11434j = true;
                }
                if (dVar.f11437m) {
                    this.f11438n = dVar.f11438n;
                    this.f11439o = dVar.f11439o;
                    this.f11440p = dVar.f11440p;
                    this.f11441q = dVar.f11441q;
                    this.f11437m = true;
                }
            }
            if (dVar.f11442r) {
                this.f11443s = dVar.f11443s;
                this.f11442r = true;
            }
            if (dVar.f11444t) {
                this.f11445u = dVar.f11445u;
                this.f11444t = true;
            }
            Drawable[] drawableArr = dVar.f11431g;
            this.f11431g = new Drawable[drawableArr.length];
            this.f11432h = dVar.f11432h;
            SparseArray<Drawable.ConstantState> sparseArray = dVar.f11430f;
            this.f11430f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f11432h);
            int i8 = this.f11432h;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9] != null) {
                    Drawable.ConstantState constantState = drawableArr[i9].getConstantState();
                    if (constantState != null) {
                        this.f11430f.put(i9, constantState);
                    } else {
                        this.f11431g[i9] = drawableArr[i9];
                    }
                }
            }
        }

        private void e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f11430f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i8 = 0; i8 < size; i8++) {
                    this.f11431g[this.f11430f.keyAt(i8)] = s(this.f11430f.valueAt(i8).newDrawable(this.f11426b));
                }
                this.f11430f = null;
            }
        }

        private Drawable s(Drawable drawable) throws SecurityException {
            if (Build.VERSION.SDK_INT >= 23) {
                p.a.l(drawable, this.f11450z);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f11425a);
            return drawableMutate;
        }

        public final int a(Drawable drawable) {
            int i8 = this.f11432h;
            if (i8 >= this.f11431g.length) {
                o(i8, i8 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f11425a);
            this.f11431g[i8] = drawable;
            this.f11432h++;
            this.f11429e = drawable.getChangingConfigurations() | this.f11429e;
            p();
            this.f11435k = null;
            this.f11434j = false;
            this.f11437m = false;
            this.f11446v = false;
            return i8;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i8 = this.f11432h;
                Drawable[] drawableArr = this.f11431g;
                for (int i9 = 0; i9 < i8; i9++) {
                    if (drawableArr[i9] != null && p.a.b(drawableArr[i9])) {
                        p.a.a(drawableArr[i9], theme);
                        this.f11429e |= drawableArr[i9].getChangingConfigurations();
                    }
                }
                y(C0110b.c(theme));
            }
        }

        public boolean c() {
            if (this.f11446v) {
                return this.f11447w;
            }
            e();
            this.f11446v = true;
            int i8 = this.f11432h;
            Drawable[] drawableArr = this.f11431g;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9].getConstantState() == null) {
                    this.f11447w = false;
                    return false;
                }
            }
            this.f11447w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i8 = this.f11432h;
            Drawable[] drawableArr = this.f11431g;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f11430f.get(i9);
                    if (constantState != null && C0110b.a(constantState)) {
                        return true;
                    }
                } else if (p.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f11437m = true;
            e();
            int i8 = this.f11432h;
            Drawable[] drawableArr = this.f11431g;
            this.f11439o = -1;
            this.f11438n = -1;
            this.f11441q = 0;
            this.f11440p = 0;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f11438n) {
                    this.f11438n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f11439o) {
                    this.f11439o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f11440p) {
                    this.f11440p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f11441q) {
                    this.f11441q = minimumHeight;
                }
            }
        }

        final int f() {
            return this.f11431g.length;
        }

        public final Drawable g(int i8) throws SecurityException {
            int iIndexOfKey;
            Drawable drawable = this.f11431g[i8];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f11430f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i8)) < 0) {
                return null;
            }
            Drawable drawableS = s(this.f11430f.valueAt(iIndexOfKey).newDrawable(this.f11426b));
            this.f11431g[i8] = drawableS;
            this.f11430f.removeAt(iIndexOfKey);
            if (this.f11430f.size() == 0) {
                this.f11430f = null;
            }
            return drawableS;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f11428d | this.f11429e;
        }

        public final int h() {
            return this.f11432h;
        }

        public final int i() {
            if (!this.f11437m) {
                d();
            }
            return this.f11439o;
        }

        public final int j() {
            if (!this.f11437m) {
                d();
            }
            return this.f11441q;
        }

        public final int k() {
            if (!this.f11437m) {
                d();
            }
            return this.f11440p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f11433i) {
                return null;
            }
            Rect rect2 = this.f11435k;
            if (rect2 != null || this.f11434j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i8 = this.f11432h;
            Drawable[] drawableArr = this.f11431g;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i10 = rect3.left;
                    if (i10 > rect.left) {
                        rect.left = i10;
                    }
                    int i11 = rect3.top;
                    if (i11 > rect.top) {
                        rect.top = i11;
                    }
                    int i12 = rect3.right;
                    if (i12 > rect.right) {
                        rect.right = i12;
                    }
                    int i13 = rect3.bottom;
                    if (i13 > rect.bottom) {
                        rect.bottom = i13;
                    }
                }
            }
            this.f11434j = true;
            this.f11435k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f11437m) {
                d();
            }
            return this.f11438n;
        }

        public final int n() {
            if (this.f11442r) {
                return this.f11443s;
            }
            e();
            int i8 = this.f11432h;
            Drawable[] drawableArr = this.f11431g;
            int opacity = i8 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i9 = 1; i9 < i8; i9++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i9].getOpacity());
            }
            this.f11443s = opacity;
            this.f11442r = true;
            return opacity;
        }

        public void o(int i8, int i9) {
            Drawable[] drawableArr = new Drawable[i9];
            Drawable[] drawableArr2 = this.f11431g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i8);
            }
            this.f11431g = drawableArr;
        }

        void p() {
            this.f11442r = false;
            this.f11444t = false;
        }

        public final boolean q() {
            return this.f11436l;
        }

        abstract void r();

        public final void t(boolean z8) {
            this.f11436l = z8;
        }

        public final void u(int i8) {
            this.A = i8;
        }

        public final void v(int i8) {
            this.B = i8;
        }

        final boolean w(int i8, int i9) {
            int i10 = this.f11432h;
            Drawable[] drawableArr = this.f11431g;
            boolean z8 = false;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11] != null) {
                    boolean zL = Build.VERSION.SDK_INT >= 23 ? p.a.l(drawableArr[i11], i8) : false;
                    if (i11 == i9) {
                        z8 = zL;
                    }
                }
            }
            this.f11450z = i8;
            return z8;
        }

        public final void x(boolean z8) {
            this.f11433i = z8;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f11426b = resources;
                int iF = b.f(resources, this.f11427c);
                int i8 = this.f11427c;
                this.f11427c = iF;
                if (i8 != iF) {
                    this.f11437m = false;
                    this.f11434j = false;
                }
            }
        }
    }

    b() {
    }

    private void d(Drawable drawable) {
        if (this.f11422r == null) {
            this.f11422r = new c();
        }
        drawable.setCallback(this.f11422r.b(drawable.getCallback()));
        try {
            if (this.f11411g.A <= 0 && this.f11416l) {
                drawable.setAlpha(this.f11415k);
            }
            d dVar = this.f11411g;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    p.a.n(drawable, dVar.F);
                }
                d dVar2 = this.f11411g;
                if (dVar2.I) {
                    p.a.o(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f11411g.f11448x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 23) {
                p.a.l(drawable, p.a.e(this));
            }
            if (i8 >= 19) {
                p.a.i(drawable, this.f11411g.C);
            }
            Rect rect = this.f11412h;
            if (i8 >= 21 && rect != null) {
                p.a.k(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f11422r.a());
        }
    }

    private boolean e() {
        return isAutoMirrored() && p.a.e(this) == 1;
    }

    static int f(Resources resources, int i8) {
        if (resources != null) {
            i8 = resources.getDisplayMetrics().densityDpi;
        }
        if (i8 == 0) {
            return 160;
        }
        return i8;
    }

    void a(boolean z8) {
        boolean z9;
        boolean z10 = true;
        this.f11416l = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            long j8 = this.f11420p;
            if (j8 == 0) {
                z9 = false;
            } else if (j8 <= jUptimeMillis) {
                drawable.setAlpha(this.f11415k);
                this.f11420p = 0L;
                z9 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j8 - jUptimeMillis) * 255)) / this.f11411g.A)) * this.f11415k) / 255);
                z9 = true;
            }
        } else {
            this.f11420p = 0L;
            z9 = false;
        }
        Drawable drawable2 = this.f11414j;
        if (drawable2 != null) {
            long j9 = this.f11421q;
            if (j9 == 0) {
                z10 = z9;
            } else if (j9 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.f11414j = null;
                this.f11421q = 0L;
                z10 = z9;
            } else {
                drawable2.setAlpha(((((int) ((j9 - jUptimeMillis) * 255)) / this.f11411g.B) * this.f11415k) / 255);
            }
        } else {
            this.f11421q = 0L;
            z10 = z9;
        }
        if (z8 && z10) {
            scheduleSelf(this.f11419o, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f11411g.b(theme);
    }

    d b() {
        throw null;
    }

    int c() {
        return this.f11417m;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f11411g.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f11414j;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean g(int r10) throws java.lang.SecurityException {
        /*
            r9 = this;
            int r0 = r9.f11417m
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            f.b$d r0 = r9.f11411g
            int r0 = r0.B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f11414j
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f11413i
            if (r0 == 0) goto L29
            r9.f11414j = r0
            f.b$d r0 = r9.f11411g
            int r0 = r0.B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f11421q = r0
            goto L35
        L29:
            r9.f11414j = r4
            r9.f11421q = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f11413i
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            f.b$d r0 = r9.f11411g
            int r1 = r0.f11432h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.g(r10)
            r9.f11413i = r0
            r9.f11417m = r10
            if (r0 == 0) goto L5a
            f.b$d r10 = r9.f11411g
            int r10 = r10.A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f11420p = r2
        L51:
            r9.d(r0)
            goto L5a
        L55:
            r9.f11413i = r4
            r10 = -1
            r9.f11417m = r10
        L5a:
            long r0 = r9.f11420p
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f11421q
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f11419o
            if (r0 != 0) goto L73
            f.b$a r0 = new f.b$a
            r0.<init>()
            r9.f11419o = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.a(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.g(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11415k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f11411g.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f11411g.c()) {
            return null;
        }
        this.f11411g.f11428d = getChangingConfigurations();
        return this.f11411g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f11413i;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f11412h;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f11411g.q()) {
            return this.f11411g.i();
        }
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f11411g.q()) {
            return this.f11411g.m();
        }
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f11411g.q()) {
            return this.f11411g.j();
        }
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f11411g.q()) {
            return this.f11411g.k();
        }
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f11413i;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f11411g.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            C0110b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectL = this.f11411g.l();
        if (rectL != null) {
            rect.set(rectL);
            padding = (rectL.right | ((rectL.left | rectL.top) | rectL.bottom)) != 0;
        } else {
            Drawable drawable = this.f11413i;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i8 = rect.left;
            rect.left = rect.right;
            rect.right = i8;
        }
        return padding;
    }

    void h(d dVar) throws SecurityException {
        this.f11411g = dVar;
        int i8 = this.f11417m;
        if (i8 >= 0) {
            Drawable drawableG = dVar.g(i8);
            this.f11413i = drawableG;
            if (drawableG != null) {
                d(drawableG);
            }
        }
        this.f11414j = null;
    }

    final void i(Resources resources) {
        this.f11411g.y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f11411g;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f11413i || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f11411g.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z8;
        Drawable drawable = this.f11414j;
        boolean z9 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f11414j = null;
            z8 = true;
        } else {
            z8 = false;
        }
        Drawable drawable2 = this.f11413i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f11416l) {
                this.f11413i.setAlpha(this.f11415k);
            }
        }
        if (this.f11421q != 0) {
            this.f11421q = 0L;
            z8 = true;
        }
        if (this.f11420p != 0) {
            this.f11420p = 0L;
        } else {
            z9 = z8;
        }
        if (z9) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() throws SecurityException {
        if (!this.f11418n && super.mutate() == this) {
            d dVarB = b();
            dVarB.r();
            h(dVarB);
            this.f11418n = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11414j;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f11413i;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        return this.f11411g.w(i8, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        Drawable drawable = this.f11414j;
        if (drawable != null) {
            return drawable.setLevel(i8);
        }
        Drawable drawable2 = this.f11413i;
        if (drawable2 != null) {
            return drawable2.setLevel(i8);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f11414j;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f11413i;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        if (drawable != this.f11413i || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (this.f11416l && this.f11415k == i8) {
            return;
        }
        this.f11416l = true;
        this.f11415k = i8;
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            if (this.f11420p == 0) {
                drawable.setAlpha(i8);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z8) {
        d dVar = this.f11411g;
        if (dVar.C != z8) {
            dVar.C = z8;
            Drawable drawable = this.f11413i;
            if (drawable != null) {
                p.a.i(drawable, z8);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f11411g;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f11413i;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z8) {
        d dVar = this.f11411g;
        if (dVar.f11448x != z8) {
            dVar.f11448x = z8;
            Drawable drawable = this.f11413i;
            if (drawable != null) {
                drawable.setDither(z8);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f8, float f9) {
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            p.a.j(drawable, f8, f9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i8, int i9, int i10, int i11) {
        Rect rect = this.f11412h;
        if (rect == null) {
            this.f11412h = new Rect(i8, i9, i10, i11);
        } else {
            rect.set(i8, i9, i10, i11);
        }
        Drawable drawable = this.f11413i;
        if (drawable != null) {
            p.a.k(drawable, i8, i9, i10, i11);
        }
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f11411g;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            p.a.n(this.f11413i, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f11411g;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            p.a.o(this.f11413i, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        Drawable drawable = this.f11414j;
        if (drawable != null) {
            drawable.setVisible(z8, z9);
        }
        Drawable drawable2 = this.f11413i;
        if (drawable2 != null) {
            drawable2.setVisible(z8, z9);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f11413i || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
