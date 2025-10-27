package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes.dex */
class s implements t {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f2770a;

    s(ViewGroup viewGroup) {
        this.f2770a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.y
    public void a(Drawable drawable) {
        this.f2770a.add(drawable);
    }

    @Override // androidx.transition.y
    public void b(Drawable drawable) {
        this.f2770a.remove(drawable);
    }

    @Override // androidx.transition.t
    public void c(View view) {
        this.f2770a.add(view);
    }

    @Override // androidx.transition.t
    public void d(View view) {
        this.f2770a.remove(view);
    }
}
