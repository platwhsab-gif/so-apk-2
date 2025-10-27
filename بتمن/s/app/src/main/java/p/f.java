package p;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* loaded from: classes.dex */
final class f extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    int f15789a;

    /* renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f15790b;

    /* renamed from: c, reason: collision with root package name */
    ColorStateList f15791c;

    /* renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f15792d;

    f(f fVar) {
        this.f15791c = null;
        this.f15792d = d.f15781m;
        if (fVar != null) {
            this.f15789a = fVar.f15789a;
            this.f15790b = fVar.f15790b;
            this.f15791c = fVar.f15791c;
            this.f15792d = fVar.f15792d;
        }
    }

    boolean a() {
        return this.f15790b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i8 = this.f15789a;
        Drawable.ConstantState constantState = this.f15790b;
        return i8 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new e(this, resources) : new d(this, resources);
    }
}
