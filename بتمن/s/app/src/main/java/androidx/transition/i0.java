package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
class i0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    private final WindowId f2721a;

    i0(View view) {
        this.f2721a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof i0) && ((i0) obj).f2721a.equals(this.f2721a);
    }

    public int hashCode() {
        return this.f2721a.hashCode();
    }
}
