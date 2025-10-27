package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class c extends g0 {

    class a extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2667a;

        a(View view) {
            this.f2667a = view;
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            z.g(this.f2667a, 1.0f);
            z.a(this.f2667a);
            jVar.Y(this);
        }
    }

    private static class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private final View f2669a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f2670b = false;

        b(View view) {
            this.f2669a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            z.g(this.f2669a, 1.0f);
            if (this.f2670b) {
                this.f2669a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (androidx.core.view.v.B(this.f2669a) && this.f2669a.getLayerType() == 0) {
                this.f2670b = true;
                this.f2669a.setLayerType(2, null);
            }
        }
    }

    public c(int i8) {
        r0(i8);
    }

    private Animator s0(View view, float f8, float f9) {
        if (f8 == f9) {
            return null;
        }
        z.g(view, f8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, z.f2786b, f9);
        objectAnimatorOfFloat.addListener(new b(view));
        c(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float t0(o oVar, float f8) {
        Float f9;
        return (oVar == null || (f9 = (Float) oVar.f2763a.get("android:fade:transitionAlpha")) == null) ? f8 : f9.floatValue();
    }

    @Override // androidx.transition.g0, androidx.transition.j
    public void m(o oVar) {
        super.m(oVar);
        oVar.f2763a.put("android:fade:transitionAlpha", Float.valueOf(z.c(oVar.f2764b)));
    }

    @Override // androidx.transition.g0
    public Animator n0(ViewGroup viewGroup, View view, o oVar, o oVar2) {
        float fT0 = t0(oVar, 0.0f);
        return s0(view, fT0 != 1.0f ? fT0 : 0.0f, 1.0f);
    }

    @Override // androidx.transition.g0
    public Animator p0(ViewGroup viewGroup, View view, o oVar, o oVar2) {
        z.e(view);
        return s0(view, t0(oVar, 1.0f), 0.0f);
    }
}
