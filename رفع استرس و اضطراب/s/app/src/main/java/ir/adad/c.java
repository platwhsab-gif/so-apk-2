package ir.adad;

/* loaded from: classes.dex */
final class c implements Runnable {
    final /* synthetic */ AdView a;

    c(AdView adView) {
        this.a = adView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.loadUrl(l.INSTANCE.b());
    }
}
