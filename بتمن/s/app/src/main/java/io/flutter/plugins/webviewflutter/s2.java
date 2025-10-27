package io.flutter.plugins.webviewflutter;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.flutter.plugins.webviewflutter.k;
import io.flutter.plugins.webviewflutter.s2;

/* loaded from: classes.dex */
public class s2 implements k.q {

    /* renamed from: a, reason: collision with root package name */
    private final i2 f12889a;

    /* renamed from: b, reason: collision with root package name */
    private final a f12890b;

    /* renamed from: c, reason: collision with root package name */
    private final r2 f12891c;

    public static class a {
        public b a(r2 r2Var, WebViewClient webViewClient) {
            return new b(r2Var, webViewClient);
        }
    }

    public static class b extends WebChromeClient implements p2 {

        /* renamed from: g, reason: collision with root package name */
        private r2 f12892g;

        /* renamed from: h, reason: collision with root package name */
        private WebViewClient f12893h;

        class a extends WebViewClient {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ WebView f12894a;

            a(WebView webView) {
                this.f12894a = webView;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                if (b.this.f12893h.shouldOverrideUrlLoading(this.f12894a, webResourceRequest)) {
                    return true;
                }
                this.f12894a.loadUrl(webResourceRequest.getUrl().toString());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (b.this.f12893h.shouldOverrideUrlLoading(this.f12894a, str)) {
                    return true;
                }
                this.f12894a.loadUrl(str);
                return true;
            }
        }

        public b(r2 r2Var, WebViewClient webViewClient) {
            this.f12892g = r2Var;
            this.f12893h = webViewClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Void r02) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(Void r02) {
        }

        @Override // io.flutter.plugins.webviewflutter.p2
        public void a() {
            r2 r2Var = this.f12892g;
            if (r2Var != null) {
                r2Var.h(this, new k.o.a() { // from class: io.flutter.plugins.webviewflutter.u2
                    @Override // io.flutter.plugins.webviewflutter.k.o.a
                    public final void a(Object obj) {
                        s2.b.f((Void) obj);
                    }
                });
            }
            this.f12892g = null;
        }

        boolean g(WebView webView, Message message, WebView webView2) {
            a aVar = new a(webView);
            if (webView2 == null) {
                webView2 = new WebView(webView.getContext());
            }
            webView2.setWebViewClient(aVar);
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }

        public void h(WebViewClient webViewClient) {
            this.f12893h = webViewClient;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
            return g(webView, message, new WebView(webView.getContext()));
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i8) {
            r2 r2Var = this.f12892g;
            if (r2Var != null) {
                r2Var.j(this, webView, Long.valueOf(i8), new k.o.a() { // from class: io.flutter.plugins.webviewflutter.t2
                    @Override // io.flutter.plugins.webviewflutter.k.o.a
                    public final void a(Object obj) {
                        s2.b.e((Void) obj);
                    }
                });
            }
        }
    }

    public s2(i2 i2Var, a aVar, r2 r2Var) {
        this.f12889a = i2Var;
        this.f12890b = aVar;
        this.f12891c = r2Var;
    }

    @Override // io.flutter.plugins.webviewflutter.k.q
    public void b(Long l8, Long l9) {
        this.f12889a.b(this.f12890b.a(this.f12891c, (WebViewClient) this.f12889a.h(l9.longValue())), l8.longValue());
    }
}
