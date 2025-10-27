package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* loaded from: classes.dex */
class x implements y {

    /* renamed from: a, reason: collision with root package name */
    private final ViewOverlay f2784a;

    x(View view) {
        this.f2784a = view.getOverlay();
    }

    @Override // androidx.transition.y
    public void a(Drawable drawable) {
        this.f2784a.add(drawable);
    }

    @Override // androidx.transition.y
    public void b(Drawable drawable) {
        this.f2784a.remove(drawable);
    }
}
