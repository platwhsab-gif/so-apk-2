package p;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
class d extends Drawable implements Drawable.Callback, c, b {

    /* renamed from: m, reason: collision with root package name */
    static final PorterDuff.Mode f15781m = PorterDuff.Mode.SRC_IN;

    /* renamed from: g, reason: collision with root package name */
    private int f15782g;

    /* renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f15783h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f15784i;

    /* renamed from: j, reason: collision with root package name */
    f f15785j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15786k;

    /* renamed from: l, reason: collision with root package name */
    Drawable f15787l;

    d(Drawable drawable) {
        this.f15785j = d();
        a(drawable);
    }

    d(f fVar, Resources resources) {
        this.f15785j = fVar;
        e(resources);
    }

    private f d() {
        return new f(this.f15785j);
    }

    private void e(Resources resources) {
        Drawable.ConstantState constantState;
        f fVar = this.f15785j;
        if (fVar == null || (constantState = fVar.f15790b) == null) {
            return;
        }
        a(constantState.newDrawable(resources));
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        f fVar = this.f15785j;
        ColorStateList colorStateList = fVar.f15791c;
        PorterDuff.Mode mode = fVar.f15792d;
        if (colorStateList == null || mode == null) {
            this.f15784i = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f15784i || colorForState != this.f15782g || mode != this.f15783h) {
                setColorFilter(colorForState, mode);
                this.f15782g = colorForState;
                this.f15783h = mode;
                this.f15784i = true;
                return true;
            }
        }
        return false;
    }

    @Override // p.c
    public final void a(Drawable drawable) {
        Drawable drawable2 = this.f15787l;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f15787l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            f fVar = this.f15785j;
            if (fVar != null) {
                fVar.f15790b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // p.c
    public final Drawable b() {
        return this.f15787l;
    }

    protected boolean c() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f15787l.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        f fVar = this.f15785j;
        return changingConfigurations | (fVar != null ? fVar.getChangingConfigurations() : 0) | this.f15787l.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        f fVar = this.f15785j;
        if (fVar == null || !fVar.a()) {
            return null;
        }
        this.f15785j.f15789a = getChangingConfigurations();
        return this.f15785j;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f15787l.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f15787l.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15787l.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return a.e(this.f15787l);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f15787l.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f15787l.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f15787l.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f15787l.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f15787l.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f15787l.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return a.g(this.f15787l);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        f fVar;
        ColorStateList colorStateList = (!c() || (fVar = this.f15785j) == null) ? null : fVar.f15791c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f15787l.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f15787l.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f15786k && super.mutate() == this) {
            this.f15785j = d();
            Drawable drawable = this.f15787l;
            if (drawable != null) {
                drawable.mutate();
            }
            f fVar = this.f15785j;
            if (fVar != null) {
                Drawable drawable2 = this.f15787l;
                fVar.f15790b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f15786k = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15787l;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        return a.l(this.f15787l, i8);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        return this.f15787l.setLevel(i8);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        scheduleSelf(runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f15787l.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z8) {
        a.i(this.f15787l, z8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i8) {
        this.f15787l.setChangingConfigurations(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15787l.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z8) {
        this.f15787l.setDither(z8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z8) {
        this.f15787l.setFilterBitmap(z8);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return f(iArr) || this.f15787l.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTint(int i8) {
        setTintList(ColorStateList.valueOf(i8));
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTintList(ColorStateList colorStateList) {
        this.f15785j.f15791c = colorStateList;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f15785j.f15792d = mode;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        return super.setVisible(z8, z9) || this.f15787l.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
