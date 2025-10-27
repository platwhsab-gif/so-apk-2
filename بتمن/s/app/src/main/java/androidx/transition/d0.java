package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
class d0 extends c0 {

    /* renamed from: i, reason: collision with root package name */
    private static boolean f2690i = true;

    d0() {
    }

    @Override // androidx.transition.f0
    @SuppressLint({"NewApi"})
    public void g(View view, int i8) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i8);
        } else if (f2690i) {
            try {
                view.setTransitionVisibility(i8);
            } catch (NoSuchMethodError unused) {
                f2690i = false;
            }
        }
    }
}
