package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final e f1829a;

    private static class a extends e {

        /* renamed from: a, reason: collision with root package name */
        protected final Window f1830a;

        /* renamed from: b, reason: collision with root package name */
        private final View f1831b;

        a(Window window, View view) {
            this.f1830a = window;
            this.f1831b = view;
        }

        protected void c(int i8) {
            View decorView = this.f1830a.getDecorView();
            decorView.setSystemUiVisibility(i8 | decorView.getSystemUiVisibility());
        }

        protected void d(int i8) {
            this.f1830a.addFlags(i8);
        }

        protected void e(int i8) {
            View decorView = this.f1830a.getDecorView();
            decorView.setSystemUiVisibility((i8 ^ (-1)) & decorView.getSystemUiVisibility());
        }

        protected void f(int i8) {
            this.f1830a.clearFlags(i8);
        }
    }

    private static class b extends a {
        b(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.g0.e
        public void b(boolean z8) {
            if (!z8) {
                e(8192);
                return;
            }
            f(67108864);
            d(Integer.MIN_VALUE);
            c(8192);
        }
    }

    private static class c extends b {
        c(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.g0.e
        public void a(boolean z8) {
            if (!z8) {
                e(16);
                return;
            }
            f(134217728);
            d(Integer.MIN_VALUE);
            c(16);
        }
    }

    private static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final g0 f1832a;

        /* renamed from: b, reason: collision with root package name */
        final WindowInsetsController f1833b;

        /* renamed from: c, reason: collision with root package name */
        private final m.g<Object, WindowInsetsController.OnControllableInsetsChangedListener> f1834c;

        /* renamed from: d, reason: collision with root package name */
        protected Window f1835d;

        d(Window window, g0 g0Var) {
            this(window.getInsetsController(), g0Var);
            this.f1835d = window;
        }

        d(WindowInsetsController windowInsetsController, g0 g0Var) {
            this.f1834c = new m.g<>();
            this.f1833b = windowInsetsController;
            this.f1832a = g0Var;
        }

        @Override // androidx.core.view.g0.e
        public void a(boolean z8) {
            if (z8) {
                this.f1833b.setSystemBarsAppearance(16, 16);
            } else {
                this.f1833b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.g0.e
        public void b(boolean z8) {
            if (!z8) {
                this.f1833b.setSystemBarsAppearance(0, 8);
                return;
            }
            if (this.f1835d != null) {
                c(8192);
            }
            this.f1833b.setSystemBarsAppearance(8, 8);
        }

        protected void c(int i8) {
            View decorView = this.f1835d.getDecorView();
            decorView.setSystemUiVisibility((i8 ^ (-1)) & decorView.getSystemUiVisibility());
        }
    }

    private static class e {
        e() {
        }

        public void a(boolean z8) {
        }

        public void b(boolean z8) {
        }
    }

    public g0(Window window, View view) {
        e aVar;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            this.f1829a = new d(window, this);
            return;
        }
        if (i8 >= 26) {
            aVar = new c(window, view);
        } else if (i8 >= 23) {
            aVar = new b(window, view);
        } else {
            if (i8 < 20) {
                this.f1829a = new e();
                return;
            }
            aVar = new a(window, view);
        }
        this.f1829a = aVar;
    }

    public void a(boolean z8) {
        this.f1829a.a(z8);
    }

    public void b(boolean z8) {
        this.f1829a.b(z8);
    }
}
