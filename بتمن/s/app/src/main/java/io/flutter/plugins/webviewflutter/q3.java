package io.flutter.plugins.webviewflutter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.View;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.flutter.plugins.webviewflutter.e;
import io.flutter.plugins.webviewflutter.k;
import io.flutter.plugins.webviewflutter.s2;
import io.flutter.plugins.webviewflutter.y2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class q3 implements k.c0 {

    /* renamed from: a, reason: collision with root package name */
    private final i2 f12872a;

    /* renamed from: b, reason: collision with root package name */
    private final d f12873b;

    /* renamed from: c, reason: collision with root package name */
    private final View f12874c;

    /* renamed from: d, reason: collision with root package name */
    private Context f12875d;

    @SuppressLint({"ViewConstructor"})
    public static class a extends g2 implements l5.d, p2 {

        /* renamed from: j, reason: collision with root package name */
        private final b<y2.a> f12876j;

        /* renamed from: k, reason: collision with root package name */
        private final b<e.b> f12877k;

        /* renamed from: l, reason: collision with root package name */
        private final b<s2.b> f12878l;

        /* renamed from: m, reason: collision with root package name */
        private final Map<String, b<m2>> f12879m;

        public a(Context context, View view) {
            super(context, view);
            this.f12876j = new b<>();
            this.f12877k = new b<>();
            this.f12878l = new b<>();
            this.f12879m = new HashMap();
        }

        @Override // io.flutter.plugins.webviewflutter.p2
        public void a() {
            this.f12876j.b();
            this.f12877k.b();
            this.f12878l.b();
            Iterator<b<m2>> it = this.f12879m.values().iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f12879m.clear();
        }

        @Override // android.webkit.WebView
        @SuppressLint({"JavascriptInterface"})
        public void addJavascriptInterface(Object obj, String str) {
            super.addJavascriptInterface(obj, str);
            if (obj instanceof m2) {
                b<m2> bVar = this.f12879m.get(str);
                if (bVar != null && bVar.a() != obj) {
                    bVar.b();
                }
                this.f12879m.put(str, new b<>((m2) obj));
            }
        }

        @Override // l5.d
        public void b(View view) {
            setContainerView(view);
        }

        @Override // io.flutter.plugins.webviewflutter.g2, l5.d
        public void c() {
            super.c();
            destroy();
        }

        @Override // io.flutter.plugins.webviewflutter.g2, android.view.View
        public /* bridge */ /* synthetic */ boolean checkInputConnectionProxy(View view) {
            return super.checkInputConnectionProxy(view);
        }

        @Override // io.flutter.plugins.webviewflutter.g2, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ void clearFocus() {
            super.clearFocus();
        }

        @Override // l5.d
        public void d() {
            setContainerView(null);
        }

        @Override // l5.d
        public View getView() {
            return this;
        }

        @Override // android.webkit.WebView
        public void removeJavascriptInterface(String str) {
            super.removeJavascriptInterface(str);
            this.f12879m.get(str).b();
            this.f12879m.remove(str);
        }

        @Override // android.webkit.WebView
        public void setDownloadListener(DownloadListener downloadListener) {
            super.setDownloadListener(downloadListener);
            this.f12877k.c((e.b) downloadListener);
        }

        @Override // android.webkit.WebView
        public void setWebChromeClient(WebChromeClient webChromeClient) {
            super.setWebChromeClient(webChromeClient);
            this.f12878l.c((s2.b) webChromeClient);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.webkit.WebView
        public void setWebViewClient(WebViewClient webViewClient) {
            super.setWebViewClient(webViewClient);
            this.f12876j.c((y2.a) webViewClient);
            s2.b bVar = (s2.b) this.f12878l.a();
            if (bVar != null) {
                bVar.h(webViewClient);
            }
        }
    }

    private static class b<T extends p2> {

        /* renamed from: a, reason: collision with root package name */
        private T f12880a;

        b() {
        }

        b(T t8) {
            this.f12880a = t8;
        }

        T a() {
            return this.f12880a;
        }

        void b() {
            T t8 = this.f12880a;
            if (t8 != null) {
                t8.a();
            }
            this.f12880a = null;
        }

        void c(T t8) {
            b();
            this.f12880a = t8;
        }
    }

    public static class c extends WebView implements l5.d, p2 {

        /* renamed from: g, reason: collision with root package name */
        private final b<y2.a> f12881g;

        /* renamed from: h, reason: collision with root package name */
        private final b<e.b> f12882h;

        /* renamed from: i, reason: collision with root package name */
        private final b<s2.b> f12883i;

        /* renamed from: j, reason: collision with root package name */
        private final Map<String, b<m2>> f12884j;

        public c(Context context) {
            super(context);
            this.f12881g = new b<>();
            this.f12882h = new b<>();
            this.f12883i = new b<>();
            this.f12884j = new HashMap();
        }

        @Override // io.flutter.plugins.webviewflutter.p2
        public void a() {
            this.f12881g.b();
            this.f12882h.b();
            this.f12883i.b();
            Iterator<b<m2>> it = this.f12884j.values().iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f12884j.clear();
        }

        @Override // android.webkit.WebView
        @SuppressLint({"JavascriptInterface"})
        public void addJavascriptInterface(Object obj, String str) {
            super.addJavascriptInterface(obj, str);
            if (obj instanceof m2) {
                b<m2> bVar = this.f12884j.get(str);
                if (bVar != null && bVar.a() != obj) {
                    bVar.b();
                }
                this.f12884j.put(str, new b<>((m2) obj));
            }
        }

        @Override // l5.d
        public /* synthetic */ void b(View view) {
            l5.c.a(this, view);
        }

        @Override // l5.d
        public void c() {
            destroy();
        }

        @Override // l5.d
        public /* synthetic */ void d() {
            l5.c.b(this);
        }

        @Override // l5.d
        public View getView() {
            return this;
        }

        @Override // android.webkit.WebView
        public void removeJavascriptInterface(String str) {
            super.removeJavascriptInterface(str);
            this.f12884j.get(str).b();
            this.f12884j.remove(str);
        }

        @Override // android.webkit.WebView
        public void setDownloadListener(DownloadListener downloadListener) {
            super.setDownloadListener(downloadListener);
            this.f12882h.c((e.b) downloadListener);
        }

        @Override // android.webkit.WebView
        public void setWebChromeClient(WebChromeClient webChromeClient) {
            super.setWebChromeClient(webChromeClient);
            this.f12883i.c((s2.b) webChromeClient);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.webkit.WebView
        public void setWebViewClient(WebViewClient webViewClient) {
            super.setWebViewClient(webViewClient);
            this.f12881g.c((y2.a) webViewClient);
            s2.b bVar = (s2.b) this.f12883i.a();
            if (bVar != null) {
                bVar.h(webViewClient);
            }
        }
    }

    public static class d {
        public a a(Context context, View view) {
            return new a(context, view);
        }

        public c b(Context context) {
            return new c(context);
        }

        public void c(boolean z8) {
            WebView.setWebContentsDebuggingEnabled(z8);
        }
    }

    public q3(i2 i2Var, d dVar, Context context, View view) {
        this.f12872a = i2Var;
        this.f12873b = dVar;
        this.f12875d = context;
        this.f12874c = view;
    }

    public void A(Context context) {
        this.f12875d = context;
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void a(Long l8) {
        ViewParent viewParent = (WebView) this.f12872a.h(l8.longValue());
        if (viewParent != null) {
            ((p2) viewParent).a();
            this.f12872a.k(l8.longValue());
        }
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void b(Long l8, Boolean bool) {
        io.flutter.plugins.webviewflutter.c cVar = new io.flutter.plugins.webviewflutter.c();
        DisplayManager displayManager = (DisplayManager) this.f12875d.getSystemService("display");
        cVar.b(displayManager);
        Object objB = bool.booleanValue() ? this.f12873b.b(this.f12875d) : this.f12873b.a(this.f12875d, this.f12874c);
        cVar.a(displayManager);
        this.f12872a.b(objB, l8.longValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public Long c(Long l8) {
        return Long.valueOf(((WebView) this.f12872a.h(l8.longValue())).getScrollX());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void d(Long l8, String str, String str2, String str3) {
        ((WebView) this.f12872a.h(l8.longValue())).loadData(str, str2, str3);
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void e(Long l8, Long l9) {
        WebView webView = (WebView) this.f12872a.h(l8.longValue());
        m2 m2Var = (m2) this.f12872a.h(l9.longValue());
        webView.addJavascriptInterface(m2Var, m2Var.f12837h);
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void f(Boolean bool) {
        this.f12873b.c(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void g(Long l8, Long l9) {
        ((WebView) this.f12872a.h(l8.longValue())).setWebChromeClient((WebChromeClient) this.f12872a.h(l9.longValue()));
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void h(Long l8) {
        ((WebView) this.f12872a.h(l8.longValue())).goForward();
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void i(Long l8, String str, Map<String, String> map) {
        ((WebView) this.f12872a.h(l8.longValue())).loadUrl(str, map);
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void j(Long l8, Boolean bool) {
        ((WebView) this.f12872a.h(l8.longValue())).clearCache(bool.booleanValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void k(Long l8, String str, final k.n<String> nVar) {
        WebView webView = (WebView) this.f12872a.h(l8.longValue());
        nVar.getClass();
        webView.evaluateJavascript(str, new ValueCallback() { // from class: io.flutter.plugins.webviewflutter.p3
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                nVar.a((String) obj);
            }
        });
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void l(Long l8, Long l9, Long l10) {
        ((WebView) this.f12872a.h(l8.longValue())).scrollTo(l9.intValue(), l10.intValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void m(Long l8, Long l9) {
        ((WebView) this.f12872a.h(l8.longValue())).removeJavascriptInterface(((m2) this.f12872a.h(l9.longValue())).f12837h);
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public Long n(Long l8) {
        return Long.valueOf(((WebView) this.f12872a.h(l8.longValue())).getScrollY());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public String o(Long l8) {
        return ((WebView) this.f12872a.h(l8.longValue())).getTitle();
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void p(Long l8) {
        ((WebView) this.f12872a.h(l8.longValue())).reload();
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public Boolean q(Long l8) {
        return Boolean.valueOf(((WebView) this.f12872a.h(l8.longValue())).canGoForward());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void r(Long l8, String str, String str2, String str3, String str4, String str5) {
        ((WebView) this.f12872a.h(l8.longValue())).loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void s(Long l8) {
        ((WebView) this.f12872a.h(l8.longValue())).goBack();
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void t(Long l8, Long l9) {
        ((WebView) this.f12872a.h(l8.longValue())).setBackgroundColor(l9.intValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void u(Long l8, Long l9) {
        ((WebView) this.f12872a.h(l8.longValue())).setDownloadListener((DownloadListener) this.f12872a.h(l9.longValue()));
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public Boolean v(Long l8) {
        return Boolean.valueOf(((WebView) this.f12872a.h(l8.longValue())).canGoBack());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public String w(Long l8) {
        return ((WebView) this.f12872a.h(l8.longValue())).getUrl();
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void x(Long l8, String str, byte[] bArr) {
        ((WebView) this.f12872a.h(l8.longValue())).postUrl(str, bArr);
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void y(Long l8, Long l9, Long l10) {
        ((WebView) this.f12872a.h(l8.longValue())).scrollBy(l9.intValue(), l10.intValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.c0
    public void z(Long l8, Long l9) {
        ((WebView) this.f12872a.h(l8.longValue())).setWebViewClient((WebViewClient) this.f12872a.h(l9.longValue()));
    }
}
