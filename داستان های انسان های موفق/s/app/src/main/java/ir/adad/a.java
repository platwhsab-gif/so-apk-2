package ir.adad;

import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes.dex */
final class a extends WebViewClient {
    final /* synthetic */ AdView a;

    a(AdView adView) {
        this.a = adView;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (str.equals("about:blank")) {
            return;
        }
        String title = this.a.getTitle();
        if (title == null || !title.equalsIgnoreCase("title")) {
            l.INSTANCE.f();
        } else {
            l.INSTANCE.e();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        webView.loadUrl(str);
        return false;
    }
}
