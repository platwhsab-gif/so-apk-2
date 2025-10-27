package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import g.b;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0017a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f740a;

        public C0017a(int i8, int i9) {
            super(i8, i9);
            this.f740a = 0;
            this.f740a = 8388627;
        }

        public C0017a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f740a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActionBarLayout);
            this.f740a = typedArrayObtainStyledAttributes.getInt(R.styleable.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0017a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f740a = 0;
        }

        public C0017a(C0017a c0017a) {
            super((ViewGroup.MarginLayoutParams) c0017a);
            this.f740a = 0;
            this.f740a = c0017a.f740a;
        }
    }

    public interface b {
        void a(boolean z8);
    }

    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract void h(boolean z8);

    public abstract int i();

    public abstract Context j();

    public boolean k() {
        return false;
    }

    public void l(Configuration configuration) {
    }

    void m() {
    }

    public abstract boolean n(int i8, KeyEvent keyEvent);

    public boolean o(KeyEvent keyEvent) {
        return false;
    }

    public boolean p() {
        return false;
    }

    public abstract void q(boolean z8);

    public abstract void r(boolean z8);

    public abstract void s(boolean z8);

    public abstract void t(CharSequence charSequence);

    public g.b u(b.a aVar) {
        return null;
    }
}
