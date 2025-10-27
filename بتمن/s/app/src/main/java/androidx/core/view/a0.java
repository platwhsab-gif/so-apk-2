package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<View> f1760a;

    /* renamed from: b, reason: collision with root package name */
    Runnable f1761b = null;

    /* renamed from: c, reason: collision with root package name */
    Runnable f1762c = null;

    /* renamed from: d, reason: collision with root package name */
    int f1763d = -1;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f1764a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1765b;

        a(b0 b0Var, View view) {
            this.f1764a = b0Var;
            this.f1765b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1764a.a(this.f1765b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1764a.b(this.f1765b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f1764a.c(this.f1765b);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0 f1767a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1768b;

        b(d0 d0Var, View view) {
            this.f1767a = d0Var;
            this.f1768b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f1767a.a(this.f1768b);
        }
    }

    static class c implements b0 {

        /* renamed from: a, reason: collision with root package name */
        a0 f1770a;

        /* renamed from: b, reason: collision with root package name */
        boolean f1771b;

        c(a0 a0Var) {
            this.f1770a = a0Var;
        }

        @Override // androidx.core.view.b0
        public void a(View view) {
            Object tag = view.getTag(2113929216);
            b0 b0Var = tag instanceof b0 ? (b0) tag : null;
            if (b0Var != null) {
                b0Var.a(view);
            }
        }

        @Override // androidx.core.view.b0
        @SuppressLint({"WrongConstant"})
        public void b(View view) {
            int i8 = this.f1770a.f1763d;
            if (i8 > -1) {
                view.setLayerType(i8, null);
                this.f1770a.f1763d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f1771b) {
                a0 a0Var = this.f1770a;
                Runnable runnable = a0Var.f1762c;
                if (runnable != null) {
                    a0Var.f1762c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                b0 b0Var = tag instanceof b0 ? (b0) tag : null;
                if (b0Var != null) {
                    b0Var.b(view);
                }
                this.f1771b = true;
            }
        }

        @Override // androidx.core.view.b0
        public void c(View view) {
            this.f1771b = false;
            if (this.f1770a.f1763d > -1) {
                view.setLayerType(2, null);
            }
            a0 a0Var = this.f1770a;
            Runnable runnable = a0Var.f1761b;
            if (runnable != null) {
                a0Var.f1761b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            b0 b0Var = tag instanceof b0 ? (b0) tag : null;
            if (b0Var != null) {
                b0Var.c(view);
            }
        }
    }

    a0(View view) {
        this.f1760a = new WeakReference<>(view);
    }

    private void g(View view, b0 b0Var) {
        if (b0Var != null) {
            view.animate().setListener(new a(b0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public a0 a(float f8) {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().alpha(f8);
        }
        return this;
    }

    public void b() {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = this.f1760a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public a0 d(long j8) {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().setDuration(j8);
        }
        return this;
    }

    public a0 e(Interpolator interpolator) {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public a0 f(b0 b0Var) {
        View view = this.f1760a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setTag(2113929216, b0Var);
                b0Var = new c(this);
            }
            g(view, b0Var);
        }
        return this;
    }

    public a0 h(long j8) {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().setStartDelay(j8);
        }
        return this;
    }

    public a0 i(d0 d0Var) {
        View view = this.f1760a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(d0Var != null ? new b(d0Var, view) : null);
        }
        return this;
    }

    public void j() {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public a0 k(float f8) {
        View view = this.f1760a.get();
        if (view != null) {
            view.animate().translationY(f8);
        }
        return this;
    }
}
