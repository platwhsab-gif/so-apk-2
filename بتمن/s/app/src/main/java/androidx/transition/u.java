package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* loaded from: classes.dex */
class u {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2771a = true;

    static t a(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new s(viewGroup) : q.g(viewGroup);
    }

    @SuppressLint({"NewApi"})
    private static void b(ViewGroup viewGroup, boolean z8) {
        if (f2771a) {
            try {
                viewGroup.suppressLayout(z8);
            } catch (NoSuchMethodError unused) {
                f2771a = false;
            }
        }
    }

    static void c(ViewGroup viewGroup, boolean z8) throws SecurityException, IllegalArgumentException {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            viewGroup.suppressLayout(z8);
        } else if (i8 >= 18) {
            b(viewGroup, z8);
        } else {
            v.b(viewGroup, z8);
        }
    }
}
