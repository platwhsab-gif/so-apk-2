package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private ViewParent f1836a;

    /* renamed from: b, reason: collision with root package name */
    private ViewParent f1837b;

    /* renamed from: c, reason: collision with root package name */
    private final View f1838c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1839d;

    /* renamed from: e, reason: collision with root package name */
    private int[] f1840e;

    public k(View view) {
        this.f1838c = view;
    }

    private boolean f(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        ViewParent viewParentG;
        int i13;
        int i14;
        int[] iArr3;
        if (!j() || (viewParentG = g(i12)) == null) {
            return false;
        }
        if (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f1838c.getLocationInWindow(iArr);
            i13 = iArr[0];
            i14 = iArr[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr2 == null) {
            int[] iArrH = h();
            iArrH[0] = 0;
            iArrH[1] = 0;
            iArr3 = iArrH;
        } else {
            iArr3 = iArr2;
        }
        z.d(viewParentG, this.f1838c, i8, i9, i10, i11, i12, iArr3);
        if (iArr != null) {
            this.f1838c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i13;
            iArr[1] = iArr[1] - i14;
        }
        return true;
    }

    private ViewParent g(int i8) {
        if (i8 == 0) {
            return this.f1836a;
        }
        if (i8 != 1) {
            return null;
        }
        return this.f1837b;
    }

    private int[] h() {
        if (this.f1840e == null) {
            this.f1840e = new int[2];
        }
        return this.f1840e;
    }

    private void l(int i8, ViewParent viewParent) {
        if (i8 == 0) {
            this.f1836a = viewParent;
        } else {
            if (i8 != 1) {
                return;
            }
            this.f1837b = viewParent;
        }
    }

    public boolean a(float f8, float f9, boolean z8) {
        ViewParent viewParentG;
        if (!j() || (viewParentG = g(0)) == null) {
            return false;
        }
        return z.a(viewParentG, this.f1838c, f8, f9, z8);
    }

    public boolean b(float f8, float f9) {
        ViewParent viewParentG;
        if (!j() || (viewParentG = g(0)) == null) {
            return false;
        }
        return z.b(viewParentG, this.f1838c, f8, f9);
    }

    public boolean c(int i8, int i9, int[] iArr, int[] iArr2, int i10) {
        ViewParent viewParentG;
        int i11;
        int i12;
        if (!j() || (viewParentG = g(i10)) == null) {
            return false;
        }
        if (i8 == 0 && i9 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f1838c.getLocationInWindow(iArr2);
            i11 = iArr2[0];
            i12 = iArr2[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr == null) {
            iArr = h();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        z.c(viewParentG, this.f1838c, i8, i9, iArr, i10);
        if (iArr2 != null) {
            this.f1838c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i11;
            iArr2[1] = iArr2[1] - i12;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public void d(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        f(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    public boolean e(int i8, int i9, int i10, int i11, int[] iArr) {
        return f(i8, i9, i10, i11, iArr, 0, null);
    }

    public boolean i(int i8) {
        return g(i8) != null;
    }

    public boolean j() {
        return this.f1839d;
    }

    public void k(boolean z8) {
        if (this.f1839d) {
            v.g0(this.f1838c);
        }
        this.f1839d = z8;
    }

    public boolean m(int i8, int i9) {
        if (i(i9)) {
            return true;
        }
        if (!j()) {
            return false;
        }
        View view = this.f1838c;
        for (ViewParent parent = this.f1838c.getParent(); parent != null; parent = parent.getParent()) {
            if (z.f(parent, view, this.f1838c, i8, i9)) {
                l(i9, parent);
                z.e(parent, view, this.f1838c, i8, i9);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void n(int i8) {
        ViewParent viewParentG = g(i8);
        if (viewParentG != null) {
            z.g(viewParentG, this.f1838c, i8);
            l(i8, null);
        }
    }
}
