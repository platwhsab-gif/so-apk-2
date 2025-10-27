package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* loaded from: classes.dex */
class z {

    /* renamed from: a, reason: collision with root package name */
    private static final f0 f2785a;

    /* renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f2786b;

    /* renamed from: c, reason: collision with root package name */
    static final Property<View, Rect> f2787c;

    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(z.c(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f8) {
            z.g(view, f8.floatValue());
        }
    }

    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return androidx.core.view.v.p(view);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            androidx.core.view.v.X(view, rect);
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        f2785a = i8 >= 29 ? new e0() : i8 >= 23 ? new d0() : i8 >= 22 ? new c0() : i8 >= 21 ? new b0() : i8 >= 19 ? new a0() : new f0();
        f2786b = new a(Float.class, "translationAlpha");
        f2787c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f2785a.a(view);
    }

    static y b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new x(view) : w.e(view);
    }

    static float c(View view) {
        return f2785a.c(view);
    }

    static j0 d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new i0(view) : new h0(view.getWindowToken());
    }

    static void e(View view) {
        f2785a.d(view);
    }

    static void f(View view, int i8, int i9, int i10, int i11) throws SecurityException, IllegalArgumentException {
        f2785a.e(view, i8, i9, i10, i11);
    }

    static void g(View view, float f8) {
        f2785a.f(view, f8);
    }

    static void h(View view, int i8) throws IllegalArgumentException {
        f2785a.g(view, i8);
    }

    static void i(View view, Matrix matrix) {
        f2785a.h(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f2785a.i(view, matrix);
    }
}
