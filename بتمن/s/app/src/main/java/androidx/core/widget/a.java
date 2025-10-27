package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.v;

/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: x, reason: collision with root package name */
    private static final int f1894x = ViewConfiguration.getTapTimeout();

    /* renamed from: i, reason: collision with root package name */
    final View f1897i;

    /* renamed from: j, reason: collision with root package name */
    private Runnable f1898j;

    /* renamed from: m, reason: collision with root package name */
    private int f1901m;

    /* renamed from: n, reason: collision with root package name */
    private int f1902n;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1906r;

    /* renamed from: s, reason: collision with root package name */
    boolean f1907s;

    /* renamed from: t, reason: collision with root package name */
    boolean f1908t;

    /* renamed from: u, reason: collision with root package name */
    boolean f1909u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1910v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1911w;

    /* renamed from: g, reason: collision with root package name */
    final C0030a f1895g = new C0030a();

    /* renamed from: h, reason: collision with root package name */
    private final Interpolator f1896h = new AccelerateInterpolator();

    /* renamed from: k, reason: collision with root package name */
    private float[] f1899k = {0.0f, 0.0f};

    /* renamed from: l, reason: collision with root package name */
    private float[] f1900l = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: o, reason: collision with root package name */
    private float[] f1903o = {0.0f, 0.0f};

    /* renamed from: p, reason: collision with root package name */
    private float[] f1904p = {0.0f, 0.0f};

    /* renamed from: q, reason: collision with root package name */
    private float[] f1905q = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0030a {

        /* renamed from: a, reason: collision with root package name */
        private int f1912a;

        /* renamed from: b, reason: collision with root package name */
        private int f1913b;

        /* renamed from: c, reason: collision with root package name */
        private float f1914c;

        /* renamed from: d, reason: collision with root package name */
        private float f1915d;

        /* renamed from: j, reason: collision with root package name */
        private float f1921j;

        /* renamed from: k, reason: collision with root package name */
        private int f1922k;

        /* renamed from: e, reason: collision with root package name */
        private long f1916e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f1920i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f1917f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f1918g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f1919h = 0;

        C0030a() {
        }

        private float e(long j8) {
            if (j8 < this.f1916e) {
                return 0.0f;
            }
            long j9 = this.f1920i;
            if (j9 < 0 || j8 < j9) {
                return a.e((j8 - r0) / this.f1912a, 0.0f, 1.0f) * 0.5f;
            }
            float f8 = this.f1921j;
            return (1.0f - f8) + (f8 * a.e((j8 - j9) / this.f1922k, 0.0f, 1.0f));
        }

        private float g(float f8) {
            return ((-4.0f) * f8 * f8) + (f8 * 4.0f);
        }

        public void a() {
            if (this.f1917f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j8 = jCurrentAnimationTimeMillis - this.f1917f;
            this.f1917f = jCurrentAnimationTimeMillis;
            float f8 = j8 * fG;
            this.f1918g = (int) (this.f1914c * f8);
            this.f1919h = (int) (f8 * this.f1915d);
        }

        public int b() {
            return this.f1918g;
        }

        public int c() {
            return this.f1919h;
        }

        public int d() {
            float f8 = this.f1914c;
            return (int) (f8 / Math.abs(f8));
        }

        public int f() {
            float f8 = this.f1915d;
            return (int) (f8 / Math.abs(f8));
        }

        public boolean h() {
            return this.f1920i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f1920i + ((long) this.f1922k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f1922k = a.f((int) (jCurrentAnimationTimeMillis - this.f1916e), 0, this.f1913b);
            this.f1921j = e(jCurrentAnimationTimeMillis);
            this.f1920i = jCurrentAnimationTimeMillis;
        }

        public void j(int i8) {
            this.f1913b = i8;
        }

        public void k(int i8) {
            this.f1912a = i8;
        }

        public void l(float f8, float f9) {
            this.f1914c = f8;
            this.f1915d = f9;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f1916e = jCurrentAnimationTimeMillis;
            this.f1920i = -1L;
            this.f1917f = jCurrentAnimationTimeMillis;
            this.f1921j = 0.5f;
            this.f1918g = 0;
            this.f1919h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f1909u) {
                if (aVar.f1907s) {
                    aVar.f1907s = false;
                    aVar.f1895g.m();
                }
                C0030a c0030a = a.this.f1895g;
                if (c0030a.h() || !a.this.u()) {
                    a.this.f1909u = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f1908t) {
                    aVar2.f1908t = false;
                    aVar2.c();
                }
                c0030a.a();
                a.this.j(c0030a.b(), c0030a.c());
                v.O(a.this.f1897i, this);
            }
        }
    }

    public a(View view) {
        this.f1897i = view;
        float f8 = Resources.getSystem().getDisplayMetrics().density;
        float f9 = (int) ((1575.0f * f8) + 0.5f);
        o(f9, f9);
        float f10 = (int) ((f8 * 315.0f) + 0.5f);
        p(f10, f10);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f1894x);
        r(500);
        q(500);
    }

    private float d(int i8, float f8, float f9, float f10) {
        float fH = h(this.f1899k[i8], f9, this.f1900l[i8], f8);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f11 = this.f1903o[i8];
        float f12 = this.f1904p[i8];
        float f13 = this.f1905q[i8];
        float f14 = f11 * f10;
        return fH > 0.0f ? e(fH * f14, f12, f13) : -e((-fH) * f14, f12, f13);
    }

    static float e(float f8, float f9, float f10) {
        return f8 > f10 ? f10 : f8 < f9 ? f9 : f8;
    }

    static int f(int i8, int i9, int i10) {
        return i8 > i10 ? i10 : i8 < i9 ? i9 : i8;
    }

    private float g(float f8, float f9) {
        if (f9 == 0.0f) {
            return 0.0f;
        }
        int i8 = this.f1901m;
        if (i8 == 0 || i8 == 1) {
            if (f8 < f9) {
                if (f8 >= 0.0f) {
                    return 1.0f - (f8 / f9);
                }
                if (this.f1909u && i8 == 1) {
                    return 1.0f;
                }
            }
        } else if (i8 == 2 && f8 < 0.0f) {
            return f8 / (-f9);
        }
        return 0.0f;
    }

    private float h(float f8, float f9, float f10, float f11) {
        float interpolation;
        float fE = e(f8 * f9, 0.0f, f10);
        float fG = g(f9 - f11, fE) - g(f11, fE);
        if (fG < 0.0f) {
            interpolation = -this.f1896h.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f1896h.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f1907s) {
            this.f1909u = false;
        } else {
            this.f1895g.i();
        }
    }

    private void v() {
        int i8;
        if (this.f1898j == null) {
            this.f1898j = new b();
        }
        this.f1909u = true;
        this.f1907s = true;
        if (this.f1906r || (i8 = this.f1902n) <= 0) {
            this.f1898j.run();
        } else {
            v.P(this.f1897i, this.f1898j, i8);
        }
        this.f1906r = true;
    }

    public abstract boolean a(int i8);

    public abstract boolean b(int i8);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f1897i.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i8, int i9);

    public a k(int i8) {
        this.f1902n = i8;
        return this;
    }

    public a l(int i8) {
        this.f1901m = i8;
        return this;
    }

    public a m(boolean z8) {
        if (this.f1910v && !z8) {
            i();
        }
        this.f1910v = z8;
        return this;
    }

    public a n(float f8, float f9) {
        float[] fArr = this.f1900l;
        fArr[0] = f8;
        fArr[1] = f9;
        return this;
    }

    public a o(float f8, float f9) {
        float[] fArr = this.f1905q;
        fArr[0] = f8 / 1000.0f;
        fArr[1] = f9 / 1000.0f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f1910v
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f1908t = r2
            r5.f1906r = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f1897i
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f1897i
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f1895g
            r7.l(r0, r6)
            boolean r6 = r5.f1909u
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f1911w
            if (r6 == 0) goto L61
            boolean r6 = r5.f1909u
            if (r6 == 0) goto L61
            r1 = 1
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f8, float f9) {
        float[] fArr = this.f1904p;
        fArr[0] = f8 / 1000.0f;
        fArr[1] = f9 / 1000.0f;
        return this;
    }

    public a q(int i8) {
        this.f1895g.j(i8);
        return this;
    }

    public a r(int i8) {
        this.f1895g.k(i8);
        return this;
    }

    public a s(float f8, float f9) {
        float[] fArr = this.f1899k;
        fArr[0] = f8;
        fArr[1] = f9;
        return this;
    }

    public a t(float f8, float f9) {
        float[] fArr = this.f1903o;
        fArr[0] = f8 / 1000.0f;
        fArr[1] = f9 / 1000.0f;
        return this;
    }

    boolean u() {
        C0030a c0030a = this.f1895g;
        int iF = c0030a.f();
        int iD = c0030a.d();
        return (iF != 0 && b(iF)) || (iD != 0 && a(iD));
    }
}
