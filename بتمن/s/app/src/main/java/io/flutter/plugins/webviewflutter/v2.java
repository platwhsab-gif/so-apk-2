package io.flutter.plugins.webviewflutter;

import android.webkit.WebSettings;
import android.webkit.WebView;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class v2 implements k.u {

    /* renamed from: a, reason: collision with root package name */
    private final i2 f12905a;

    /* renamed from: b, reason: collision with root package name */
    private final a f12906b;

    public static class a {
        public WebSettings a(WebView webView) {
            return webView.getSettings();
        }
    }

    public v2(i2 i2Var, a aVar) {
        this.f12905a = i2Var;
        this.f12906b = aVar;
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void a(Long l8) {
        this.f12905a.k(l8.longValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void b(Long l8, Long l9) {
        this.f12905a.b(this.f12906b.a((WebView) this.f12905a.h(l9.longValue())), l8.longValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void c(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setDomStorageEnabled(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void d(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setDisplayZoomControls(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void e(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setSupportMultipleWindows(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void f(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setAllowFileAccess(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void g(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setLoadWithOverviewMode(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void h(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setUseWideViewPort(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void i(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setJavaScriptEnabled(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void j(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setMediaPlaybackRequiresUserGesture(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void k(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setSupportZoom(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void l(Long l8, String str) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setUserAgentString(str);
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void m(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setJavaScriptCanOpenWindowsAutomatically(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.u
    public void n(Long l8, Boolean bool) {
        ((WebSettings) this.f12905a.h(l8.longValue())).setBuiltInZoomControls(bool.booleanValue());
    }
}
