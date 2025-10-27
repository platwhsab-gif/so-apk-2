package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
class q extends w implements t {
    q(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    static q g(ViewGroup viewGroup) {
        return (q) w.e(viewGroup);
    }

    @Override // androidx.transition.t
    public void c(View view) {
        this.f2777a.b(view);
    }

    @Override // androidx.transition.t
    public void d(View view) {
        this.f2777a.g(view);
    }
}
