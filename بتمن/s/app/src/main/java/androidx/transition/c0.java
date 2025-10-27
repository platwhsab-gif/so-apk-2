package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: classes.dex */
class c0 extends b0 {

    /* renamed from: h, reason: collision with root package name */
    private static boolean f2671h = true;

    c0() {
    }

    @Override // androidx.transition.f0
    @SuppressLint({"NewApi"})
    public void e(View view, int i8, int i9, int i10, int i11) {
        if (f2671h) {
            try {
                view.setLeftTopRightBottom(i8, i9, i10, i11);
            } catch (NoSuchMethodError unused) {
                f2671h = false;
            }
        }
    }
}
