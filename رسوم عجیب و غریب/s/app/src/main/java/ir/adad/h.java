package ir.adad;

import android.webkit.WebView;

/* loaded from: classes.dex */
final class h implements Runnable {
    final /* synthetic */ AdadActivity a;
    private final /* synthetic */ WebView b;

    h(AdadActivity adadActivity, WebView webView) {
        this.a = adadActivity;
        this.b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.loadDataWithBaseURL(this.a.d, this.a.b, "text/html", "utf-8", "");
    }
}
