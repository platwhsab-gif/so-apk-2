package ir.adad;

import android.app.ProgressDialog;
import android.webkit.WebView;

/* loaded from: classes.dex */
final class i implements Runnable {
    final /* synthetic */ AdadActivity a;
    private final /* synthetic */ ProgressDialog b;
    private final /* synthetic */ WebView c;

    i(AdadActivity adadActivity, ProgressDialog progressDialog, WebView webView) {
        this.a = adadActivity;
        this.b = progressDialog;
        this.c = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.show();
        this.c.loadUrl(this.a.a);
    }
}
