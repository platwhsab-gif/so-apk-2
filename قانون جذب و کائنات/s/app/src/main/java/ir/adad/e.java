package ir.adad;

import android.view.animation.Animation;

/* loaded from: classes.dex */
final class e implements Animation.AnimationListener {
    final /* synthetic */ AdadActivity a;

    e(AdadActivity adadActivity) {
        this.a = adadActivity;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.finish();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
