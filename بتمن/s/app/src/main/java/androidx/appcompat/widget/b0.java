package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* loaded from: classes.dex */
public class b0 extends ToggleButton implements androidx.core.view.t {

    /* renamed from: g, reason: collision with root package name */
    private final e f1299g;

    /* renamed from: h, reason: collision with root package name */
    private final y f1300h;

    public b0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public b0(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        r0.a(this, getContext());
        e eVar = new e(this);
        this.f1299g = eVar;
        eVar.e(attributeSet, i8);
        y yVar = new y(this);
        this.f1300h = yVar;
        yVar.m(attributeSet, i8);
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1299g;
        if (eVar != null) {
            eVar.b();
        }
        y yVar = this.f1300h;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // androidx.core.view.t
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1299g;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.t
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1299g;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1299g;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        e eVar = this.f1299g;
        if (eVar != null) {
            eVar.g(i8);
        }
    }

    @Override // androidx.core.view.t
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f1299g;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.t
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f1299g;
        if (eVar != null) {
            eVar.j(mode);
        }
    }
}
