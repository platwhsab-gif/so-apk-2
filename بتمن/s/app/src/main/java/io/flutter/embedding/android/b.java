package io.flutter.embedding.android;

import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

@Deprecated
/* loaded from: classes.dex */
public final class b implements q {

    /* renamed from: a, reason: collision with root package name */
    private final Drawable f12349a;

    /* renamed from: b, reason: collision with root package name */
    private final ImageView.ScaleType f12350b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12351c;

    /* renamed from: d, reason: collision with root package name */
    private C0134b f12352d;

    class a implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f12353a;

        a(Runnable runnable) {
            this.f12353a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12353a.run();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12353a.run();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: io.flutter.embedding.android.b$b, reason: collision with other inner class name */
    public static class C0134b extends ImageView {
        public C0134b(Context context) {
            this(context, null, 0);
        }

        public C0134b(Context context, AttributeSet attributeSet, int i8) {
            super(context, attributeSet, i8);
        }

        public void a(Drawable drawable, ImageView.ScaleType scaleType) {
            setScaleType(scaleType);
            setImageDrawable(drawable);
        }

        public void setSplashDrawable(Drawable drawable) {
            a(drawable, ImageView.ScaleType.FIT_XY);
        }
    }

    public b(Drawable drawable) {
        this(drawable, ImageView.ScaleType.FIT_XY, 500L);
    }

    public b(Drawable drawable, ImageView.ScaleType scaleType, long j8) {
        this.f12349a = drawable;
        this.f12350b = scaleType;
        this.f12351c = j8;
    }

    @Override // io.flutter.embedding.android.q
    public void a(Runnable runnable) {
        C0134b c0134b = this.f12352d;
        if (c0134b == null) {
            runnable.run();
        } else {
            c0134b.animate().alpha(0.0f).setDuration(this.f12351c).setListener(new a(runnable));
        }
    }

    @Override // io.flutter.embedding.android.q
    public /* synthetic */ boolean b() {
        return p.a(this);
    }

    @Override // io.flutter.embedding.android.q
    public View c(Context context, Bundle bundle) {
        C0134b c0134b = new C0134b(context);
        this.f12352d = c0134b;
        c0134b.a(this.f12349a, this.f12350b);
        return this.f12352d;
    }

    @Override // io.flutter.embedding.android.q
    public /* synthetic */ Bundle d() {
        return p.b(this);
    }
}
