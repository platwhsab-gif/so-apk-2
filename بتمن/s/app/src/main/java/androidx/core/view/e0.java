package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class e0 {

    /* renamed from: b, reason: collision with root package name */
    public static final e0 f1790b;

    /* renamed from: a, reason: collision with root package name */
    private final l f1791a;

    @SuppressLint({"SoonBlockedPrivateApi"})
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static Field f1792a;

        /* renamed from: b, reason: collision with root package name */
        private static Field f1793b;

        /* renamed from: c, reason: collision with root package name */
        private static Field f1794c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f1795d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f1792a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f1793b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f1794c = declaredField3;
                declaredField3.setAccessible(true);
                f1795d = true;
            } catch (ReflectiveOperationException e8) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e8.getMessage(), e8);
            }
        }

        public static e0 a(View view) throws IllegalArgumentException {
            if (f1795d && view.isAttachedToWindow()) {
                try {
                    Object obj = f1792a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f1793b.get(obj);
                        Rect rect2 = (Rect) f1794c.get(obj);
                        if (rect != null && rect2 != null) {
                            e0 e0VarA = new b().b(o.b.c(rect)).c(o.b.c(rect2)).a();
                            e0VarA.r(e0VarA);
                            e0VarA.d(view.getRootView());
                            return e0VarA;
                        }
                    }
                } catch (IllegalAccessException e8) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e8.getMessage(), e8);
                }
            }
            return null;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final f f1796a;

        public b() {
            int i8 = Build.VERSION.SDK_INT;
            this.f1796a = i8 >= 30 ? new e() : i8 >= 29 ? new d() : i8 >= 20 ? new c() : new f();
        }

        public b(e0 e0Var) {
            int i8 = Build.VERSION.SDK_INT;
            this.f1796a = i8 >= 30 ? new e(e0Var) : i8 >= 29 ? new d(e0Var) : i8 >= 20 ? new c(e0Var) : new f(e0Var);
        }

        public e0 a() {
            return this.f1796a.b();
        }

        @Deprecated
        public b b(o.b bVar) {
            this.f1796a.d(bVar);
            return this;
        }

        @Deprecated
        public b c(o.b bVar) {
            this.f1796a.f(bVar);
            return this;
        }
    }

    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private static Field f1797e = null;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f1798f = false;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor<WindowInsets> f1799g = null;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f1800h = false;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f1801c;

        /* renamed from: d, reason: collision with root package name */
        private o.b f1802d;

        c() {
            this.f1801c = h();
        }

        c(e0 e0Var) {
            super(e0Var);
            this.f1801c = e0Var.t();
        }

        private static WindowInsets h() {
            if (!f1798f) {
                try {
                    f1797e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e8);
                }
                f1798f = true;
            }
            Field field = f1797e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e9);
                }
            }
            if (!f1800h) {
                try {
                    f1799g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e10);
                }
                f1800h = true;
            }
            Constructor<WindowInsets> constructor = f1799g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e11);
                }
            }
            return null;
        }

        @Override // androidx.core.view.e0.f
        e0 b() {
            a();
            e0 e0VarU = e0.u(this.f1801c);
            e0VarU.p(this.f1805b);
            e0VarU.s(this.f1802d);
            return e0VarU;
        }

        @Override // androidx.core.view.e0.f
        void d(o.b bVar) {
            this.f1802d = bVar;
        }

        @Override // androidx.core.view.e0.f
        void f(o.b bVar) {
            WindowInsets windowInsets = this.f1801c;
            if (windowInsets != null) {
                this.f1801c = windowInsets.replaceSystemWindowInsets(bVar.f15101a, bVar.f15102b, bVar.f15103c, bVar.f15104d);
            }
        }
    }

    private static class d extends f {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f1803c;

        d() {
            this.f1803c = new WindowInsets.Builder();
        }

        d(e0 e0Var) {
            super(e0Var);
            WindowInsets windowInsetsT = e0Var.t();
            this.f1803c = windowInsetsT != null ? new WindowInsets.Builder(windowInsetsT) : new WindowInsets.Builder();
        }

        @Override // androidx.core.view.e0.f
        e0 b() {
            a();
            e0 e0VarU = e0.u(this.f1803c.build());
            e0VarU.p(this.f1805b);
            return e0VarU;
        }

        @Override // androidx.core.view.e0.f
        void c(o.b bVar) {
            this.f1803c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.e0.f
        void d(o.b bVar) {
            this.f1803c.setStableInsets(bVar.e());
        }

        @Override // androidx.core.view.e0.f
        void e(o.b bVar) {
            this.f1803c.setSystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.e0.f
        void f(o.b bVar) {
            this.f1803c.setSystemWindowInsets(bVar.e());
        }

        @Override // androidx.core.view.e0.f
        void g(o.b bVar) {
            this.f1803c.setTappableElementInsets(bVar.e());
        }
    }

    private static class e extends d {
        e() {
        }

        e(e0 e0Var) {
            super(e0Var);
        }
    }

    private static class f {

        /* renamed from: a, reason: collision with root package name */
        private final e0 f1804a;

        /* renamed from: b, reason: collision with root package name */
        o.b[] f1805b;

        f() {
            this(new e0((e0) null));
        }

        f(e0 e0Var) {
            this.f1804a = e0Var;
        }

        protected final void a() {
            o.b[] bVarArr = this.f1805b;
            if (bVarArr != null) {
                o.b bVarF = bVarArr[m.a(1)];
                o.b bVarF2 = this.f1805b[m.a(2)];
                if (bVarF2 == null) {
                    bVarF2 = this.f1804a.f(2);
                }
                if (bVarF == null) {
                    bVarF = this.f1804a.f(1);
                }
                f(o.b.a(bVarF, bVarF2));
                o.b bVar = this.f1805b[m.a(16)];
                if (bVar != null) {
                    e(bVar);
                }
                o.b bVar2 = this.f1805b[m.a(32)];
                if (bVar2 != null) {
                    c(bVar2);
                }
                o.b bVar3 = this.f1805b[m.a(64)];
                if (bVar3 != null) {
                    g(bVar3);
                }
            }
        }

        e0 b() {
            a();
            return this.f1804a;
        }

        void c(o.b bVar) {
        }

        void d(o.b bVar) {
        }

        void e(o.b bVar) {
        }

        void f(o.b bVar) {
        }

        void g(o.b bVar) {
        }
    }

    private static class g extends l {

        /* renamed from: h, reason: collision with root package name */
        private static boolean f1806h = false;

        /* renamed from: i, reason: collision with root package name */
        private static Method f1807i;

        /* renamed from: j, reason: collision with root package name */
        private static Class<?> f1808j;

        /* renamed from: k, reason: collision with root package name */
        private static Field f1809k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f1810l;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f1811c;

        /* renamed from: d, reason: collision with root package name */
        private o.b[] f1812d;

        /* renamed from: e, reason: collision with root package name */
        private o.b f1813e;

        /* renamed from: f, reason: collision with root package name */
        private e0 f1814f;

        /* renamed from: g, reason: collision with root package name */
        o.b f1815g;

        g(e0 e0Var, WindowInsets windowInsets) {
            super(e0Var);
            this.f1813e = null;
            this.f1811c = windowInsets;
        }

        g(e0 e0Var, g gVar) {
            this(e0Var, new WindowInsets(gVar.f1811c));
        }

        @SuppressLint({"WrongConstant"})
        private o.b t(int i8, boolean z8) {
            o.b bVarA = o.b.f15100e;
            for (int i9 = 1; i9 <= 256; i9 <<= 1) {
                if ((i8 & i9) != 0) {
                    bVarA = o.b.a(bVarA, u(i9, z8));
                }
            }
            return bVarA;
        }

        private o.b v() {
            e0 e0Var = this.f1814f;
            return e0Var != null ? e0Var.g() : o.b.f15100e;
        }

        private o.b w(View view) throws IllegalArgumentException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f1806h) {
                x();
            }
            Method method = f1807i;
            if (method != null && f1808j != null && f1809k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f1809k.get(f1810l.get(objInvoke));
                    if (rect != null) {
                        return o.b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e8) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e8.getMessage(), e8);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                f1807i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f1808j = cls;
                f1809k = cls.getDeclaredField("mVisibleInsets");
                f1810l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f1809k.setAccessible(true);
                f1810l.setAccessible(true);
            } catch (ReflectiveOperationException e8) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e8.getMessage(), e8);
            }
            f1806h = true;
        }

        @Override // androidx.core.view.e0.l
        void d(View view) throws IllegalArgumentException {
            o.b bVarW = w(view);
            if (bVarW == null) {
                bVarW = o.b.f15100e;
            }
            q(bVarW);
        }

        @Override // androidx.core.view.e0.l
        void e(e0 e0Var) {
            e0Var.r(this.f1814f);
            e0Var.q(this.f1815g);
        }

        @Override // androidx.core.view.e0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return f0.a(this.f1815g, ((g) obj).f1815g);
            }
            return false;
        }

        @Override // androidx.core.view.e0.l
        public o.b g(int i8) {
            return t(i8, false);
        }

        @Override // androidx.core.view.e0.l
        final o.b k() {
            if (this.f1813e == null) {
                this.f1813e = o.b.b(this.f1811c.getSystemWindowInsetLeft(), this.f1811c.getSystemWindowInsetTop(), this.f1811c.getSystemWindowInsetRight(), this.f1811c.getSystemWindowInsetBottom());
            }
            return this.f1813e;
        }

        @Override // androidx.core.view.e0.l
        e0 m(int i8, int i9, int i10, int i11) {
            b bVar = new b(e0.u(this.f1811c));
            bVar.c(e0.m(k(), i8, i9, i10, i11));
            bVar.b(e0.m(i(), i8, i9, i10, i11));
            return bVar.a();
        }

        @Override // androidx.core.view.e0.l
        boolean o() {
            return this.f1811c.isRound();
        }

        @Override // androidx.core.view.e0.l
        public void p(o.b[] bVarArr) {
            this.f1812d = bVarArr;
        }

        @Override // androidx.core.view.e0.l
        void q(o.b bVar) {
            this.f1815g = bVar;
        }

        @Override // androidx.core.view.e0.l
        void r(e0 e0Var) {
            this.f1814f = e0Var;
        }

        protected o.b u(int i8, boolean z8) {
            o.b bVarG;
            int i9;
            if (i8 == 1) {
                return z8 ? o.b.b(0, Math.max(v().f15102b, k().f15102b), 0, 0) : o.b.b(0, k().f15102b, 0, 0);
            }
            if (i8 == 2) {
                if (z8) {
                    o.b bVarV = v();
                    o.b bVarI = i();
                    return o.b.b(Math.max(bVarV.f15101a, bVarI.f15101a), 0, Math.max(bVarV.f15103c, bVarI.f15103c), Math.max(bVarV.f15104d, bVarI.f15104d));
                }
                o.b bVarK = k();
                e0 e0Var = this.f1814f;
                bVarG = e0Var != null ? e0Var.g() : null;
                int iMin = bVarK.f15104d;
                if (bVarG != null) {
                    iMin = Math.min(iMin, bVarG.f15104d);
                }
                return o.b.b(bVarK.f15101a, 0, bVarK.f15103c, iMin);
            }
            if (i8 != 8) {
                if (i8 == 16) {
                    return j();
                }
                if (i8 == 32) {
                    return h();
                }
                if (i8 == 64) {
                    return l();
                }
                if (i8 != 128) {
                    return o.b.f15100e;
                }
                e0 e0Var2 = this.f1814f;
                androidx.core.view.d dVarE = e0Var2 != null ? e0Var2.e() : f();
                return dVarE != null ? o.b.b(dVarE.b(), dVarE.d(), dVarE.c(), dVarE.a()) : o.b.f15100e;
            }
            o.b[] bVarArr = this.f1812d;
            bVarG = bVarArr != null ? bVarArr[m.a(8)] : null;
            if (bVarG != null) {
                return bVarG;
            }
            o.b bVarK2 = k();
            o.b bVarV2 = v();
            int i10 = bVarK2.f15104d;
            if (i10 > bVarV2.f15104d) {
                return o.b.b(0, 0, 0, i10);
            }
            o.b bVar = this.f1815g;
            return (bVar == null || bVar.equals(o.b.f15100e) || (i9 = this.f1815g.f15104d) <= bVarV2.f15104d) ? o.b.f15100e : o.b.b(0, 0, 0, i9);
        }
    }

    private static class h extends g {

        /* renamed from: m, reason: collision with root package name */
        private o.b f1816m;

        h(e0 e0Var, WindowInsets windowInsets) {
            super(e0Var, windowInsets);
            this.f1816m = null;
        }

        h(e0 e0Var, h hVar) {
            super(e0Var, hVar);
            this.f1816m = null;
            this.f1816m = hVar.f1816m;
        }

        @Override // androidx.core.view.e0.l
        e0 b() {
            return e0.u(this.f1811c.consumeStableInsets());
        }

        @Override // androidx.core.view.e0.l
        e0 c() {
            return e0.u(this.f1811c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.e0.l
        final o.b i() {
            if (this.f1816m == null) {
                this.f1816m = o.b.b(this.f1811c.getStableInsetLeft(), this.f1811c.getStableInsetTop(), this.f1811c.getStableInsetRight(), this.f1811c.getStableInsetBottom());
            }
            return this.f1816m;
        }

        @Override // androidx.core.view.e0.l
        boolean n() {
            return this.f1811c.isConsumed();
        }

        @Override // androidx.core.view.e0.l
        public void s(o.b bVar) {
            this.f1816m = bVar;
        }
    }

    private static class i extends h {
        i(e0 e0Var, WindowInsets windowInsets) {
            super(e0Var, windowInsets);
        }

        i(e0 e0Var, i iVar) {
            super(e0Var, iVar);
        }

        @Override // androidx.core.view.e0.l
        e0 a() {
            return e0.u(this.f1811c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.e0.g, androidx.core.view.e0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return f0.a(this.f1811c, iVar.f1811c) && f0.a(this.f1815g, iVar.f1815g);
        }

        @Override // androidx.core.view.e0.l
        androidx.core.view.d f() {
            return androidx.core.view.d.e(this.f1811c.getDisplayCutout());
        }

        @Override // androidx.core.view.e0.l
        public int hashCode() {
            return this.f1811c.hashCode();
        }
    }

    private static class j extends i {

        /* renamed from: n, reason: collision with root package name */
        private o.b f1817n;

        /* renamed from: o, reason: collision with root package name */
        private o.b f1818o;

        /* renamed from: p, reason: collision with root package name */
        private o.b f1819p;

        j(e0 e0Var, WindowInsets windowInsets) {
            super(e0Var, windowInsets);
            this.f1817n = null;
            this.f1818o = null;
            this.f1819p = null;
        }

        j(e0 e0Var, j jVar) {
            super(e0Var, jVar);
            this.f1817n = null;
            this.f1818o = null;
            this.f1819p = null;
        }

        @Override // androidx.core.view.e0.l
        o.b h() {
            if (this.f1818o == null) {
                this.f1818o = o.b.d(this.f1811c.getMandatorySystemGestureInsets());
            }
            return this.f1818o;
        }

        @Override // androidx.core.view.e0.l
        o.b j() {
            if (this.f1817n == null) {
                this.f1817n = o.b.d(this.f1811c.getSystemGestureInsets());
            }
            return this.f1817n;
        }

        @Override // androidx.core.view.e0.l
        o.b l() {
            if (this.f1819p == null) {
                this.f1819p = o.b.d(this.f1811c.getTappableElementInsets());
            }
            return this.f1819p;
        }

        @Override // androidx.core.view.e0.g, androidx.core.view.e0.l
        e0 m(int i8, int i9, int i10, int i11) {
            return e0.u(this.f1811c.inset(i8, i9, i10, i11));
        }

        @Override // androidx.core.view.e0.h, androidx.core.view.e0.l
        public void s(o.b bVar) {
        }
    }

    private static class k extends j {

        /* renamed from: q, reason: collision with root package name */
        static final e0 f1820q = e0.u(WindowInsets.CONSUMED);

        k(e0 e0Var, WindowInsets windowInsets) {
            super(e0Var, windowInsets);
        }

        k(e0 e0Var, k kVar) {
            super(e0Var, kVar);
        }

        @Override // androidx.core.view.e0.g, androidx.core.view.e0.l
        final void d(View view) {
        }

        @Override // androidx.core.view.e0.g, androidx.core.view.e0.l
        public o.b g(int i8) {
            return o.b.d(this.f1811c.getInsets(n.a(i8)));
        }
    }

    private static class l {

        /* renamed from: b, reason: collision with root package name */
        static final e0 f1821b = new b().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final e0 f1822a;

        l(e0 e0Var) {
            this.f1822a = e0Var;
        }

        e0 a() {
            return this.f1822a;
        }

        e0 b() {
            return this.f1822a;
        }

        e0 c() {
            return this.f1822a;
        }

        void d(View view) {
        }

        void e(e0 e0Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && w.c.a(k(), lVar.k()) && w.c.a(i(), lVar.i()) && w.c.a(f(), lVar.f());
        }

        androidx.core.view.d f() {
            return null;
        }

        o.b g(int i8) {
            return o.b.f15100e;
        }

        o.b h() {
            return k();
        }

        public int hashCode() {
            return w.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        o.b i() {
            return o.b.f15100e;
        }

        o.b j() {
            return k();
        }

        o.b k() {
            return o.b.f15100e;
        }

        o.b l() {
            return k();
        }

        e0 m(int i8, int i9, int i10, int i11) {
            return f1821b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(o.b[] bVarArr) {
        }

        void q(o.b bVar) {
        }

        void r(e0 e0Var) {
        }

        public void s(o.b bVar) {
        }
    }

    public static final class m {
        static int a(int i8) {
            if (i8 == 1) {
                return 0;
            }
            if (i8 == 2) {
                return 1;
            }
            if (i8 == 4) {
                return 2;
            }
            if (i8 == 8) {
                return 3;
            }
            if (i8 == 16) {
                return 4;
            }
            if (i8 == 32) {
                return 5;
            }
            if (i8 == 64) {
                return 6;
            }
            if (i8 == 128) {
                return 7;
            }
            if (i8 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i8);
        }
    }

    private static final class n {
        static int a(int i8) {
            int iStatusBars;
            int i9 = 0;
            for (int i10 = 1; i10 <= 256; i10 <<= 1) {
                if ((i8 & i10) != 0) {
                    if (i10 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i10 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i10 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i10 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i10 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i10 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i10 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i10 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i9 |= iStatusBars;
                }
            }
            return i9;
        }
    }

    static {
        f1790b = Build.VERSION.SDK_INT >= 30 ? k.f1820q : l.f1821b;
    }

    private e0(WindowInsets windowInsets) {
        l gVar;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            gVar = new k(this, windowInsets);
        } else if (i8 >= 29) {
            gVar = new j(this, windowInsets);
        } else if (i8 >= 28) {
            gVar = new i(this, windowInsets);
        } else if (i8 >= 21) {
            gVar = new h(this, windowInsets);
        } else {
            if (i8 < 20) {
                this.f1791a = new l(this);
                return;
            }
            gVar = new g(this, windowInsets);
        }
        this.f1791a = gVar;
    }

    public e0(e0 e0Var) {
        if (e0Var == null) {
            this.f1791a = new l(this);
            return;
        }
        l lVar = e0Var.f1791a;
        int i8 = Build.VERSION.SDK_INT;
        this.f1791a = (i8 < 30 || !(lVar instanceof k)) ? (i8 < 29 || !(lVar instanceof j)) ? (i8 < 28 || !(lVar instanceof i)) ? (i8 < 21 || !(lVar instanceof h)) ? (i8 < 20 || !(lVar instanceof g)) ? new l(this) : new g(this, (g) lVar) : new h(this, (h) lVar) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
        lVar.e(this);
    }

    static o.b m(o.b bVar, int i8, int i9, int i10, int i11) {
        int iMax = Math.max(0, bVar.f15101a - i8);
        int iMax2 = Math.max(0, bVar.f15102b - i9);
        int iMax3 = Math.max(0, bVar.f15103c - i10);
        int iMax4 = Math.max(0, bVar.f15104d - i11);
        return (iMax == i8 && iMax2 == i9 && iMax3 == i10 && iMax4 == i11) ? bVar : o.b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static e0 u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    public static e0 v(WindowInsets windowInsets, View view) {
        e0 e0Var = new e0((WindowInsets) w.h.d(windowInsets));
        if (view != null && v.D(view)) {
            e0Var.r(v.w(view));
            e0Var.d(view.getRootView());
        }
        return e0Var;
    }

    @Deprecated
    public e0 a() {
        return this.f1791a.a();
    }

    @Deprecated
    public e0 b() {
        return this.f1791a.b();
    }

    @Deprecated
    public e0 c() {
        return this.f1791a.c();
    }

    void d(View view) {
        this.f1791a.d(view);
    }

    public androidx.core.view.d e() {
        return this.f1791a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            return w.c.a(this.f1791a, ((e0) obj).f1791a);
        }
        return false;
    }

    public o.b f(int i8) {
        return this.f1791a.g(i8);
    }

    @Deprecated
    public o.b g() {
        return this.f1791a.i();
    }

    @Deprecated
    public int h() {
        return this.f1791a.k().f15104d;
    }

    public int hashCode() {
        l lVar = this.f1791a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f1791a.k().f15101a;
    }

    @Deprecated
    public int j() {
        return this.f1791a.k().f15103c;
    }

    @Deprecated
    public int k() {
        return this.f1791a.k().f15102b;
    }

    public e0 l(int i8, int i9, int i10, int i11) {
        return this.f1791a.m(i8, i9, i10, i11);
    }

    public boolean n() {
        return this.f1791a.n();
    }

    @Deprecated
    public e0 o(int i8, int i9, int i10, int i11) {
        return new b(this).c(o.b.b(i8, i9, i10, i11)).a();
    }

    void p(o.b[] bVarArr) {
        this.f1791a.p(bVarArr);
    }

    void q(o.b bVar) {
        this.f1791a.q(bVar);
    }

    void r(e0 e0Var) {
        this.f1791a.r(e0Var);
    }

    void s(o.b bVar) {
        this.f1791a.s(bVar);
    }

    public WindowInsets t() {
        l lVar = this.f1791a;
        if (lVar instanceof g) {
            return ((g) lVar).f1811c;
        }
        return null;
    }
}
