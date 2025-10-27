package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
class b0 extends a0 {

    /* renamed from: f, reason: collision with root package name */
    private static boolean f2665f = true;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f2666g = true;

    b0() {
    }

    @Override // androidx.transition.f0
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f2665f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f2665f = false;
            }
        }
    }

    @Override // androidx.transition.f0
    @SuppressLint({"NewApi"})
    public void i(View view, Matrix matrix) {
        if (f2666g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f2666g = false;
            }
        }
    }
}
