package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
class e0 extends d0 {
    e0() {
    }

    @Override // androidx.transition.a0, androidx.transition.f0
    public float c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.c0, androidx.transition.f0
    public void e(View view, int i8, int i9, int i10, int i11) {
        view.setLeftTopRightBottom(i8, i9, i10, i11);
    }

    @Override // androidx.transition.a0, androidx.transition.f0
    public void f(View view, float f8) {
        view.setTransitionAlpha(f8);
    }

    @Override // androidx.transition.d0, androidx.transition.f0
    public void g(View view, int i8) {
        view.setTransitionVisibility(i8);
    }

    @Override // androidx.transition.b0, androidx.transition.f0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.b0, androidx.transition.f0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
