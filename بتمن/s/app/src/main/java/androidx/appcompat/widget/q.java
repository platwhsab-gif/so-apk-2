package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R;

/* loaded from: classes.dex */
class q extends PopupWindow {

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f1485b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f1486a;

    static {
        f1485b = Build.VERSION.SDK_INT < 21;
    }

    public q(Context context, AttributeSet attributeSet, int i8, int i9) throws IllegalArgumentException {
        super(context, attributeSet, i8, i9);
        a(context, attributeSet, i8, i9);
    }

    private void a(Context context, AttributeSet attributeSet, int i8, int i9) throws IllegalArgumentException {
        w0 w0VarU = w0.u(context, attributeSet, R.styleable.PopupWindow, i8, i9);
        int i10 = R.styleable.PopupWindow_overlapAnchor;
        if (w0VarU.r(i10)) {
            b(w0VarU.a(i10, false));
        }
        setBackgroundDrawable(w0VarU.f(R.styleable.PopupWindow_android_popupBackground));
        w0VarU.v();
    }

    private void b(boolean z8) throws IllegalArgumentException {
        if (f1485b) {
            this.f1486a = z8;
        } else {
            androidx.core.widget.h.a(this, z8);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i8, int i9) {
        if (f1485b && this.f1486a) {
            i9 -= view.getHeight();
        }
        super.showAsDropDown(view, i8, i9);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i8, int i9, int i10) {
        if (f1485b && this.f1486a) {
            i9 -= view.getHeight();
        }
        super.showAsDropDown(view, i8, i9, i10);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i8, int i9, int i10, int i11) {
        if (f1485b && this.f1486a) {
            i9 -= view.getHeight();
        }
        super.update(view, i8, i9, i10, i11);
    }
}
