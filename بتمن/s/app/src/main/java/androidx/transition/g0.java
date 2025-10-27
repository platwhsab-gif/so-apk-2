package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.a;
import androidx.transition.j;

/* loaded from: classes.dex */
public abstract class g0 extends j {
    private static final String[] Q = {"android:visibility:visibility", "android:visibility:parent"};
    private int P = 3;

    class a extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2701a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2702b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f2703c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f2701a = viewGroup;
            this.f2702b = view;
            this.f2703c = view2;
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void b(j jVar) {
            u.a(this.f2701a).d(this.f2702b);
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            this.f2703c.setTag(R.id.save_overlay_view, null);
            u.a(this.f2701a).d(this.f2702b);
            jVar.Y(this);
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void e(j jVar) {
            if (this.f2702b.getParent() == null) {
                u.a(this.f2701a).c(this.f2702b);
            } else {
                g0.this.cancel();
            }
        }
    }

    private static class b extends AnimatorListenerAdapter implements j.f, a.InterfaceC0041a {

        /* renamed from: a, reason: collision with root package name */
        private final View f2705a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2706b;

        /* renamed from: c, reason: collision with root package name */
        private final ViewGroup f2707c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f2708d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2709e;

        /* renamed from: f, reason: collision with root package name */
        boolean f2710f = false;

        b(View view, int i8, boolean z8) throws SecurityException, IllegalArgumentException {
            this.f2705a = view;
            this.f2706b = i8;
            this.f2707c = (ViewGroup) view.getParent();
            this.f2708d = z8;
            g(true);
        }

        private void f() throws SecurityException, IllegalArgumentException {
            if (!this.f2710f) {
                z.h(this.f2705a, this.f2706b);
                ViewGroup viewGroup = this.f2707c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z8) throws SecurityException, IllegalArgumentException {
            ViewGroup viewGroup;
            if (!this.f2708d || this.f2709e == z8 || (viewGroup = this.f2707c) == null) {
                return;
            }
            this.f2709e = z8;
            u.c(viewGroup, z8);
        }

        @Override // androidx.transition.j.f
        public void a(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void b(j jVar) throws SecurityException, IllegalArgumentException {
            g(false);
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) throws SecurityException, IllegalArgumentException {
            f();
            jVar.Y(this);
        }

        @Override // androidx.transition.j.f
        public void d(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void e(j jVar) throws SecurityException, IllegalArgumentException {
            g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2710f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws SecurityException, IllegalArgumentException {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0041a
        public void onAnimationPause(Animator animator) throws IllegalArgumentException {
            if (this.f2710f) {
                return;
            }
            z.h(this.f2705a, this.f2706b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0041a
        public void onAnimationResume(Animator animator) throws IllegalArgumentException {
            if (this.f2710f) {
                return;
            }
            z.h(this.f2705a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        boolean f2711a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2712b;

        /* renamed from: c, reason: collision with root package name */
        int f2713c;

        /* renamed from: d, reason: collision with root package name */
        int f2714d;

        /* renamed from: e, reason: collision with root package name */
        ViewGroup f2715e;

        /* renamed from: f, reason: collision with root package name */
        ViewGroup f2716f;

        c() {
        }
    }

    private void l0(o oVar) {
        oVar.f2763a.put("android:visibility:visibility", Integer.valueOf(oVar.f2764b.getVisibility()));
        oVar.f2763a.put("android:visibility:parent", oVar.f2764b.getParent());
        int[] iArr = new int[2];
        oVar.f2764b.getLocationOnScreen(iArr);
        oVar.f2763a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r0.f2715e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r0.f2713c == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.transition.g0.c m0(androidx.transition.o r8, androidx.transition.o r9) {
        /*
            r7 = this;
            androidx.transition.g0$c r0 = new androidx.transition.g0$c
            r0.<init>()
            r1 = 0
            r0.f2711a = r1
            r0.f2712b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L33
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f2763a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L33
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f2763a
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0.f2713c = r6
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f2763a
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f2715e = r6
            goto L37
        L33:
            r0.f2713c = r4
            r0.f2715e = r3
        L37:
            if (r9 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.f2763a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f2763a
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f2714d = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f2763a
            java.lang.Object r2 = r3.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f2716f = r2
            goto L5e
        L5a:
            r0.f2714d = r4
            r0.f2716f = r3
        L5e:
            r2 = 1
            if (r8 == 0) goto L82
            if (r9 == 0) goto L82
            int r8 = r0.f2713c
            int r9 = r0.f2714d
            if (r8 != r9) goto L70
            android.view.ViewGroup r3 = r0.f2715e
            android.view.ViewGroup r4 = r0.f2716f
            if (r3 != r4) goto L70
            return r0
        L70:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L75
            goto L93
        L75:
            if (r9 != 0) goto L96
            goto L88
        L78:
            android.view.ViewGroup r8 = r0.f2716f
            if (r8 != 0) goto L7d
            goto L93
        L7d:
            android.view.ViewGroup r8 = r0.f2715e
            if (r8 != 0) goto L96
            goto L88
        L82:
            if (r8 != 0) goto L8d
            int r8 = r0.f2714d
            if (r8 != 0) goto L8d
        L88:
            r0.f2712b = r2
        L8a:
            r0.f2711a = r2
            goto L96
        L8d:
            if (r9 != 0) goto L96
            int r8 = r0.f2713c
            if (r8 != 0) goto L96
        L93:
            r0.f2712b = r1
            goto L8a
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.g0.m0(androidx.transition.o, androidx.transition.o):androidx.transition.g0$c");
    }

    @Override // androidx.transition.j
    public String[] K() {
        return Q;
    }

    @Override // androidx.transition.j
    public boolean N(o oVar, o oVar2) {
        if (oVar == null && oVar2 == null) {
            return false;
        }
        if (oVar != null && oVar2 != null && oVar2.f2763a.containsKey("android:visibility:visibility") != oVar.f2763a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM0 = m0(oVar, oVar2);
        if (cVarM0.f2711a) {
            return cVarM0.f2713c == 0 || cVarM0.f2714d == 0;
        }
        return false;
    }

    @Override // androidx.transition.j
    public void i(o oVar) {
        l0(oVar);
    }

    @Override // androidx.transition.j
    public void m(o oVar) {
        l0(oVar);
    }

    public abstract Animator n0(ViewGroup viewGroup, View view, o oVar, o oVar2);

    public Animator o0(ViewGroup viewGroup, o oVar, int i8, o oVar2, int i9) {
        if ((this.P & 1) != 1 || oVar2 == null) {
            return null;
        }
        if (oVar == null) {
            View view = (View) oVar2.f2764b.getParent();
            if (m0(A(view, false), M(view, false)).f2711a) {
                return null;
            }
        }
        return n0(viewGroup, oVar2.f2764b, oVar, oVar2);
    }

    public abstract Animator p0(ViewGroup viewGroup, View view, o oVar, o oVar2);

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f A[PHI: r8
  0x008f: PHI (r8v3 android.view.View) = 
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v6 android.view.View)
 binds: [B:26:0x0048, B:31:0x0057, B:36:0x007c, B:38:0x007f, B:40:0x0085, B:42:0x0089, B:34:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator q0(android.view.ViewGroup r18, androidx.transition.o r19, int r20, androidx.transition.o r21, int r22) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.g0.q0(android.view.ViewGroup, androidx.transition.o, int, androidx.transition.o, int):android.animation.Animator");
    }

    public void r0(int i8) {
        if ((i8 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.P = i8;
    }

    @Override // androidx.transition.j
    public Animator s(ViewGroup viewGroup, o oVar, o oVar2) {
        c cVarM0 = m0(oVar, oVar2);
        if (!cVarM0.f2711a) {
            return null;
        }
        if (cVarM0.f2715e == null && cVarM0.f2716f == null) {
            return null;
        }
        return cVarM0.f2712b ? o0(viewGroup, oVar, cVarM0.f2713c, oVar2, cVarM0.f2714d) : q0(viewGroup, oVar, cVarM0.f2713c, oVar2, cVarM0.f2714d);
    }
}
