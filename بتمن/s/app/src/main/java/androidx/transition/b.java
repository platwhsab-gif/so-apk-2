package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* loaded from: classes.dex */
public class b extends androidx.transition.j {
    private static final String[] S = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> T = new C0042b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> U = new c(PointF.class, "topLeft");
    private static final Property<k, PointF> V = new d(PointF.class, "bottomRight");
    private static final Property<View, PointF> W = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> X = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> Y = new g(PointF.class, "position");
    private static androidx.transition.h Z = new androidx.transition.h();
    private int[] P = new int[2];
    private boolean Q = false;
    private boolean R = false;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2639a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f2640b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f2641c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f2642d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f8) {
            this.f2639a = viewGroup;
            this.f2640b = bitmapDrawable;
            this.f2641c = view;
            this.f2642d = f8;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            z.b(this.f2639a).b(this.f2640b);
            z.g(this.f2641c, this.f2642d);
        }
    }

    /* renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    class C0042b extends Property<Drawable, PointF> {

        /* renamed from: a, reason: collision with root package name */
        private Rect f2644a;

        C0042b(Class cls, String str) {
            super(cls, str);
            this.f2644a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f2644a);
            Rect rect = this.f2644a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f2644a);
            this.f2644a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f2644a);
        }
    }

    class c extends Property<k, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) throws SecurityException, IllegalArgumentException {
            kVar.c(pointF);
        }
    }

    class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) throws SecurityException, IllegalArgumentException {
            kVar.a(pointF);
        }
    }

    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) throws SecurityException, IllegalArgumentException {
            z.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) throws SecurityException, IllegalArgumentException {
            z.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) throws SecurityException, IllegalArgumentException {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            z.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f2645a;
        private k mViewBounds;

        h(k kVar) {
            this.f2645a = kVar;
            this.mViewBounds = kVar;
        }
    }

    class i extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2647a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2648b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f2649c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f2650d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f2651e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f2652f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f2653g;

        i(View view, Rect rect, int i8, int i9, int i10, int i11) {
            this.f2648b = view;
            this.f2649c = rect;
            this.f2650d = i8;
            this.f2651e = i9;
            this.f2652f = i10;
            this.f2653g = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2647a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws SecurityException, IllegalArgumentException {
            if (this.f2647a) {
                return;
            }
            androidx.core.view.v.X(this.f2648b, this.f2649c);
            z.f(this.f2648b, this.f2650d, this.f2651e, this.f2652f, this.f2653g);
        }
    }

    class j extends androidx.transition.k {

        /* renamed from: a, reason: collision with root package name */
        boolean f2655a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2656b;

        j(ViewGroup viewGroup) {
            this.f2656b = viewGroup;
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void b(androidx.transition.j jVar) throws SecurityException, IllegalArgumentException {
            u.c(this.f2656b, false);
        }

        @Override // androidx.transition.j.f
        public void c(androidx.transition.j jVar) throws SecurityException, IllegalArgumentException {
            if (!this.f2655a) {
                u.c(this.f2656b, false);
            }
            jVar.Y(this);
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void d(androidx.transition.j jVar) throws SecurityException, IllegalArgumentException {
            u.c(this.f2656b, false);
            this.f2655a = true;
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void e(androidx.transition.j jVar) throws SecurityException, IllegalArgumentException {
            u.c(this.f2656b, true);
        }
    }

    private static class k {

        /* renamed from: a, reason: collision with root package name */
        private int f2658a;

        /* renamed from: b, reason: collision with root package name */
        private int f2659b;

        /* renamed from: c, reason: collision with root package name */
        private int f2660c;

        /* renamed from: d, reason: collision with root package name */
        private int f2661d;

        /* renamed from: e, reason: collision with root package name */
        private View f2662e;

        /* renamed from: f, reason: collision with root package name */
        private int f2663f;

        /* renamed from: g, reason: collision with root package name */
        private int f2664g;

        k(View view) {
            this.f2662e = view;
        }

        private void b() throws SecurityException, IllegalArgumentException {
            z.f(this.f2662e, this.f2658a, this.f2659b, this.f2660c, this.f2661d);
            this.f2663f = 0;
            this.f2664g = 0;
        }

        void a(PointF pointF) throws SecurityException, IllegalArgumentException {
            this.f2660c = Math.round(pointF.x);
            this.f2661d = Math.round(pointF.y);
            int i8 = this.f2664g + 1;
            this.f2664g = i8;
            if (this.f2663f == i8) {
                b();
            }
        }

        void c(PointF pointF) throws SecurityException, IllegalArgumentException {
            this.f2658a = Math.round(pointF.x);
            this.f2659b = Math.round(pointF.y);
            int i8 = this.f2663f + 1;
            this.f2663f = i8;
            if (i8 == this.f2664g) {
                b();
            }
        }
    }

    private void l0(o oVar) {
        View view = oVar.f2764b;
        if (!androidx.core.view.v.E(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        oVar.f2763a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        oVar.f2763a.put("android:changeBounds:parent", oVar.f2764b.getParent());
        if (this.R) {
            oVar.f2764b.getLocationInWindow(this.P);
            oVar.f2763a.put("android:changeBounds:windowX", Integer.valueOf(this.P[0]));
            oVar.f2763a.put("android:changeBounds:windowY", Integer.valueOf(this.P[1]));
        }
        if (this.Q) {
            oVar.f2763a.put("android:changeBounds:clip", androidx.core.view.v.p(view));
        }
    }

    private boolean m0(View view, View view2) {
        if (!this.R) {
            return true;
        }
        o oVarA = A(view, true);
        if (oVarA == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == oVarA.f2764b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.j
    public String[] K() {
        return S;
    }

    @Override // androidx.transition.j
    public void i(o oVar) {
        l0(oVar);
    }

    @Override // androidx.transition.j
    public void m(o oVar) {
        l0(oVar);
    }

    @Override // androidx.transition.j
    public Animator s(ViewGroup viewGroup, o oVar, o oVar2) throws SecurityException, IllegalArgumentException {
        int i8;
        View view;
        int i9;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        Path pathA;
        Property<View, PointF> property;
        if (oVar == null || oVar2 == null) {
            return null;
        }
        Map<String, Object> map = oVar.f2763a;
        Map<String, Object> map2 = oVar2.f2763a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = oVar2.f2764b;
        if (!m0(viewGroup2, viewGroup3)) {
            int iIntValue = ((Integer) oVar.f2763a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) oVar.f2763a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) oVar2.f2763a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) oVar2.f2763a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.P);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fC = z.c(view2);
            z.g(view2, 0.0f);
            z.b(viewGroup).a(bitmapDrawable);
            h0.b bVarC = C();
            int[] iArr = this.P;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, androidx.transition.g.a(T, bVarC.a(iIntValue - iArr[0], iIntValue2 - iArr[1], iIntValue3 - iArr[0], iIntValue4 - iArr[1])));
            objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect2 = (Rect) oVar.f2763a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) oVar2.f2763a.get("android:changeBounds:bounds");
        int i10 = rect2.left;
        int i11 = rect3.left;
        int i12 = rect2.top;
        int i13 = rect3.top;
        int i14 = rect2.right;
        int i15 = rect3.right;
        int i16 = rect2.bottom;
        int i17 = rect3.bottom;
        int i18 = i14 - i10;
        int i19 = i16 - i12;
        int i20 = i15 - i11;
        int i21 = i17 - i13;
        Rect rect4 = (Rect) oVar.f2763a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) oVar2.f2763a.get("android:changeBounds:clip");
        if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
            i8 = 0;
        } else {
            i8 = (i10 == i11 && i12 == i13) ? 0 : 1;
            if (i14 != i15 || i16 != i17) {
                i8++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i8++;
        }
        if (i8 <= 0) {
            return null;
        }
        if (this.Q) {
            view = view2;
            z.f(view, i10, i12, Math.max(i18, i20) + i10, Math.max(i19, i21) + i12);
            ObjectAnimator objectAnimatorA = (i10 == i11 && i12 == i13) ? null : androidx.transition.e.a(view, Y, C().a(i10, i12, i11, i13));
            if (rect4 == null) {
                i9 = 0;
                rect = new Rect(0, 0, i18, i19);
            } else {
                i9 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i9, i9, i20, i21) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                androidx.core.view.v.X(view, rect);
                androidx.transition.h hVar = Z;
                Object[] objArr = new Object[2];
                objArr[i9] = rect;
                objArr[1] = rect6;
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", hVar, objArr);
                objectAnimatorOfObject.addListener(new i(view, rect5, i11, i13, i15, i17));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorC = n.c(objectAnimatorA, objectAnimator);
        } else {
            view = view2;
            z.f(view, i10, i12, i14, i16);
            if (i8 == 2) {
                if (i18 == i20 && i19 == i21) {
                    pathA = C().a(i10, i12, i11, i13);
                    property = Y;
                } else {
                    k kVar = new k(view);
                    ObjectAnimator objectAnimatorA2 = androidx.transition.e.a(kVar, U, C().a(i10, i12, i11, i13));
                    ObjectAnimator objectAnimatorA3 = androidx.transition.e.a(kVar, V, C().a(i14, i16, i15, i17));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                    animatorSet.addListener(new h(kVar));
                    animatorC = animatorSet;
                }
            } else if (i10 == i11 && i12 == i13) {
                pathA = C().a(i14, i16, i15, i17);
                property = W;
            } else {
                pathA = C().a(i10, i12, i11, i13);
                property = X;
            }
            animatorC = androidx.transition.e.a(view, property, pathA);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            u.c(viewGroup4, true);
            c(new j(viewGroup4));
        }
        return animatorC;
    }
}
