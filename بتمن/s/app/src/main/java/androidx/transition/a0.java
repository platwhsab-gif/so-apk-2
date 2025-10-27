package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: classes.dex */
class a0 extends f0 {

    /* renamed from: e, reason: collision with root package name */
    private static boolean f2638e = true;

    a0() {
    }

    @Override // androidx.transition.f0
    public void a(View view) {
    }

    @Override // androidx.transition.f0
    @SuppressLint({"NewApi"})
    public float c(View view) {
        if (f2638e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f2638e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.f0
    public void d(View view) {
    }

    @Override // androidx.transition.f0
    @SuppressLint({"NewApi"})
    public void f(View view, float f8) {
        if (f2638e) {
            try {
                view.setTransitionAlpha(f8);
                return;
            } catch (NoSuchMethodError unused) {
                f2638e = false;
            }
        }
        view.setAlpha(f8);
    }
}
