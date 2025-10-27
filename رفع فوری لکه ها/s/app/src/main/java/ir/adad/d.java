package ir.adad;

/* loaded from: classes.dex */
final class d implements Runnable {
    final /* synthetic */ AdView a;
    private final /* synthetic */ boolean b;

    d(AdView adView, boolean z) {
        this.a = adView;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setVisibility(this.b ? 0 : 8);
    }
}
