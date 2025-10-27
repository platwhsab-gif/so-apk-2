package io.flutter.plugins.webviewflutter;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class r2 extends k.o {

    /* renamed from: b, reason: collision with root package name */
    private final i2 f12887b;

    public r2(i5.c cVar, i2 i2Var) {
        super(cVar);
        this.f12887b = i2Var;
    }

    private long i(WebChromeClient webChromeClient) {
        Long lG = this.f12887b.g(webChromeClient);
        if (lG != null) {
            return lG.longValue();
        }
        throw new IllegalStateException("Could not find identifier for WebChromeClient.");
    }

    public void h(WebChromeClient webChromeClient, k.o.a<Void> aVar) {
        if (this.f12887b.f(webChromeClient)) {
            c(Long.valueOf(i(webChromeClient)), aVar);
        } else {
            aVar.a(null);
        }
    }

    public void j(WebChromeClient webChromeClient, WebView webView, Long l8, k.o.a<Void> aVar) {
        Long lG = this.f12887b.g(webView);
        if (lG == null) {
            throw new IllegalStateException("Could not find identifier for WebView.");
        }
        super.g(Long.valueOf(i(webChromeClient)), lG, l8, aVar);
    }
}
