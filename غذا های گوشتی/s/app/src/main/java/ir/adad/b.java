package ir.adad;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
final class b implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ AdView a;

    b(AdView adView) {
        this.a = adView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.refresh();
        this.a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }
}
