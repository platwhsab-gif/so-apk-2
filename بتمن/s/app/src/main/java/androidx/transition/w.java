package androidx.transition;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
class w implements y {

    /* renamed from: a, reason: collision with root package name */
    protected a f2777a;

    static class a extends ViewGroup {

        /* renamed from: l, reason: collision with root package name */
        static Method f2778l;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f2779g;

        /* renamed from: h, reason: collision with root package name */
        View f2780h;

        /* renamed from: i, reason: collision with root package name */
        ArrayList<Drawable> f2781i;

        /* renamed from: j, reason: collision with root package name */
        w f2782j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f2783k;

        static {
            try {
                Class cls = Integer.TYPE;
                f2778l = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        a(Context context, ViewGroup viewGroup, View view, w wVar) {
            super(context);
            this.f2781i = null;
            this.f2779g = viewGroup;
            this.f2780h = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f2782j = wVar;
        }

        private void c() {
            if (this.f2783k) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        private void d() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f2781i;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f2783k = true;
                    this.f2779g.removeView(this);
                }
            }
        }

        private void e(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f2779g.getLocationOnScreen(iArr2);
            this.f2780h.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        public void a(Drawable drawable) {
            c();
            if (this.f2781i == null) {
                this.f2781i = new ArrayList<>();
            }
            if (this.f2781i.contains(drawable)) {
                return;
            }
            this.f2781i.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        public void b(View view) {
            c();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.f2779g && viewGroup.getParent() != null && androidx.core.view.v.D(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f2779g.getLocationOnScreen(iArr2);
                    androidx.core.view.v.I(view, iArr[0] - iArr2[0]);
                    androidx.core.view.v.J(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            this.f2779g.getLocationOnScreen(new int[2]);
            this.f2780h.getLocationOnScreen(new int[2]);
            canvas.translate(r0[0] - r1[0], r0[1] - r1[1]);
            canvas.clipRect(new Rect(0, 0, this.f2780h.getWidth(), this.f2780h.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f2781i;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f2781i.get(i8).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        public void f(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f2781i;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                d();
            }
        }

        public void g(View view) {
            super.removeView(view);
            d();
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f2779g == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f2779g == null) {
                invalidate(rect);
                return null;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            int[] iArr2 = new int[2];
            e(iArr2);
            rect.offset(iArr2[0], iArr2[1]);
            return super.invalidateChildInParent(iArr, rect);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f2781i) != null && arrayList.contains(drawable));
        }
    }

    w(Context context, ViewGroup viewGroup, View view) {
        this.f2777a = new a(context, viewGroup, view, this);
    }

    static w e(View view) {
        ViewGroup viewGroupF = f(view);
        if (viewGroupF == null) {
            return null;
        }
        int childCount = viewGroupF.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroupF.getChildAt(i8);
            if (childAt instanceof a) {
                return ((a) childAt).f2782j;
            }
        }
        return new q(viewGroupF.getContext(), viewGroupF, view);
    }

    static ViewGroup f(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && (view instanceof ViewGroup)) {
                return (ViewGroup) view;
            }
            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup) view.getParent();
            }
        }
        return null;
    }

    @Override // androidx.transition.y
    public void a(Drawable drawable) {
        this.f2777a.a(drawable);
    }

    @Override // androidx.transition.y
    public void b(Drawable drawable) {
        this.f2777a.f(drawable);
    }
}
