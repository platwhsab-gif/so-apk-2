package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private int f1841a;

    /* renamed from: b, reason: collision with root package name */
    private int f1842b;

    public o(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f1841a | this.f1842b;
    }

    public void b(View view, View view2, int i8) {
        c(view, view2, i8, 0);
    }

    public void c(View view, View view2, int i8, int i9) {
        if (i9 == 1) {
            this.f1842b = i8;
        } else {
            this.f1841a = i8;
        }
    }

    public void d(View view, int i8) {
        if (i8 == 1) {
            this.f1842b = 0;
        } else {
            this.f1841a = 0;
        }
    }
}
