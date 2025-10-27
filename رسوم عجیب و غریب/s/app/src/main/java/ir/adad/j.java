package ir.adad;

import android.app.ProgressDialog;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes.dex */
final class j extends WebViewClient {
    final /* synthetic */ AdadActivity a;
    private final /* synthetic */ ProgressDialog b;

    j(AdadActivity adadActivity, ProgressDialog progressDialog) {
        this.a = adadActivity;
        this.b = progressDialog;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.b.hide();
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.b.show();
        webView.loadUrl(str);
        return false;
    }
}
