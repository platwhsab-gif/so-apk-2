package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.fragment.R;
import androidx.fragment.app.t;
import t.b;

/* loaded from: classes.dex */
class e {

    class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f2161a;

        a(Fragment fragment) {
            this.f2161a = fragment;
        }

        @Override // t.b.a
        public void a() {
            if (this.f2161a.m() != null) {
                View viewM = this.f2161a.m();
                this.f2161a.C1(null);
                viewM.clearAnimation();
            }
            this.f2161a.E1(null);
        }
    }

    class b implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2162a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f2163b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ t.g f2164c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ t.b f2165d;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f2163b.m() != null) {
                    b.this.f2163b.C1(null);
                    b bVar = b.this;
                    bVar.f2164c.a(bVar.f2163b, bVar.f2165d);
                }
            }
        }

        b(ViewGroup viewGroup, Fragment fragment, t.g gVar, t.b bVar) {
            this.f2162a = viewGroup;
            this.f2163b = fragment;
            this.f2164c = gVar;
            this.f2165d = bVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2162a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2167a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2168b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f2169c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ t.g f2170d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ t.b f2171e;

        c(ViewGroup viewGroup, View view, Fragment fragment, t.g gVar, t.b bVar) {
            this.f2167a = viewGroup;
            this.f2168b = view;
            this.f2169c = fragment;
            this.f2170d = gVar;
            this.f2171e = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2167a.endViewTransition(this.f2168b);
            Animator animatorN = this.f2169c.n();
            this.f2169c.E1(null);
            if (animatorN == null || this.f2167a.indexOfChild(this.f2168b) >= 0) {
                return;
            }
            this.f2170d.a(this.f2169c, this.f2171e);
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f2172a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f2173b;

        d(Animator animator) {
            this.f2172a = null;
            this.f2173b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        d(Animation animation) {
            this.f2172a = animation;
            this.f2173b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* renamed from: androidx.fragment.app.e$e, reason: collision with other inner class name */
    static class RunnableC0033e extends AnimationSet implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final ViewGroup f2174g;

        /* renamed from: h, reason: collision with root package name */
        private final View f2175h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f2176i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f2177j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f2178k;

        RunnableC0033e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f2178k = true;
            this.f2174g = viewGroup;
            this.f2175h = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j8, Transformation transformation) {
            this.f2178k = true;
            if (this.f2176i) {
                return !this.f2177j;
            }
            if (!super.getTransformation(j8, transformation)) {
                this.f2176i = true;
                androidx.core.view.s.a(this.f2174g, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j8, Transformation transformation, float f8) {
            this.f2178k = true;
            if (this.f2176i) {
                return !this.f2177j;
            }
            if (!super.getTransformation(j8, transformation, f8)) {
                this.f2176i = true;
                androidx.core.view.s.a(this.f2174g, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2176i || !this.f2178k) {
                this.f2174g.endViewTransition(this.f2175h);
                this.f2177j = true;
            } else {
                this.f2178k = false;
                this.f2174g.post(this);
            }
        }
    }

    static void a(Fragment fragment, d dVar, t.g gVar) {
        View view = fragment.N;
        ViewGroup viewGroup = fragment.M;
        viewGroup.startViewTransition(view);
        t.b bVar = new t.b();
        bVar.c(new a(fragment));
        gVar.b(fragment, bVar);
        if (dVar.f2172a != null) {
            RunnableC0033e runnableC0033e = new RunnableC0033e(dVar.f2172a, viewGroup, view);
            fragment.C1(fragment.N);
            runnableC0033e.setAnimationListener(new b(viewGroup, fragment, gVar, bVar));
            fragment.N.startAnimation(runnableC0033e);
            return;
        }
        Animator animator = dVar.f2173b;
        fragment.E1(animator);
        animator.addListener(new c(viewGroup, view, fragment, gVar, bVar));
        animator.setTarget(fragment.N);
        animator.start();
    }

    private static int b(Fragment fragment, boolean z8, boolean z9) {
        return z9 ? z8 ? fragment.I() : fragment.J() : z8 ? fragment.s() : fragment.v();
    }

    static d c(Context context, Fragment fragment, boolean z8, boolean z9) {
        int iE = fragment.E();
        int iB = b(fragment, z8, z9);
        boolean z10 = false;
        fragment.D1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.M;
        if (viewGroup != null) {
            int i8 = R.id.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i8) != null) {
                fragment.M.setTag(i8, null);
            }
        }
        ViewGroup viewGroup2 = fragment.M;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationX0 = fragment.x0(iE, z8, iB);
        if (animationX0 != null) {
            return new d(animationX0);
        }
        Animator animatorY0 = fragment.y0(iE, z8, iB);
        if (animatorY0 != null) {
            return new d(animatorY0);
        }
        if (iB == 0 && iE != 0) {
            iB = d(iE, z8);
        }
        if (iB != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iB));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iB);
                    if (animationLoadAnimation != null) {
                        return new d(animationLoadAnimation);
                    }
                    z10 = true;
                } catch (Resources.NotFoundException e8) {
                    throw e8;
                } catch (RuntimeException unused) {
                }
            }
            if (!z10) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iB);
                    if (animatorLoadAnimator != null) {
                        return new d(animatorLoadAnimator);
                    }
                } catch (RuntimeException e9) {
                    if (zEquals) {
                        throw e9;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iB);
                    if (animationLoadAnimation2 != null) {
                        return new d(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    private static int d(int i8, boolean z8) {
        if (i8 == 4097) {
            return z8 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
        }
        if (i8 == 4099) {
            return z8 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
        }
        if (i8 != 8194) {
            return -1;
        }
        return z8 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
    }
}
