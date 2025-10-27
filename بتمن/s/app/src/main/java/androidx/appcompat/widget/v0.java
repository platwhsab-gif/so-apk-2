package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class v0 extends n0 {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference<Context> f1528b;

    public v0(Context context, Resources resources) {
        super(resources);
        this.f1528b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.n0, android.content.res.Resources
    public Drawable getDrawable(int i8) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i8);
        Context context = this.f1528b.get();
        if (drawable != null && context != null) {
            m0.h().x(context, i8, drawable);
        }
        return drawable;
    }
}
