package ir.tapsell.sdk.advertiser;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorTypeEnum;
import ir.tapsell.sdk.utils.WebViewDefaultInterface;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private WebViewDefaultInterface f13044a = null;

    /* renamed from: b, reason: collision with root package name */
    private WebView f13045b = null;

    /* renamed from: c, reason: collision with root package name */
    private v5.b f13046c = new v5.b();

    /* renamed from: ir.tapsell.sdk.advertiser.a$a, reason: collision with other inner class name */
    class ViewOnKeyListenerC0144a implements View.OnKeyListener {
        ViewOnKeyListenerC0144a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            if (i8 != 4 || a.this.f13045b == null) {
                return false;
            }
            a.this.t();
            return false;
        }
    }

    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(a.this.f13045b, str);
            a.this.w();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i8, String str, String str2) {
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.g("javascript:window.Controller.start()");
        }
    }

    class d extends WebChromeClient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TapsellAdActivity f13050a;

        d(TapsellAdActivity tapsellAdActivity) {
            this.f13050a = tapsellAdActivity;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            d6.b.a(this.f13050a, "Error Console message:" + consoleMessage.message(), SdkErrorTypeEnum.TAPSELL_BANNER);
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            Log.e("WCC", "Error js alert:" + str2);
            d6.b.a(this.f13050a, "Error js alert:" + str2, SdkErrorTypeEnum.TAPSELL_BANNER);
            return super.onJsAlert(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
            Log.e("WCC", "Error js before unload:" + str2);
            return super.onJsBeforeUnload(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            Log.e("WCC", "Error js confirm:" + str2);
            return super.onJsConfirm(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            Log.e("WCC", "Error js prompt:" + str2);
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsTimeout() {
            Log.e("WCC", "Error js timeout");
            d6.b.a(this.f13050a, "Error js timeout", SdkErrorTypeEnum.TAPSELL_BANNER);
            return super.onJsTimeout();
        }
    }

    private void b() {
        g("javascript:window.Controller.isDisplayed()");
    }

    private void j() {
        this.f13045b.post(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        this.f13046c.e(true);
        if (this.f13046c.c() && this.f13046c.h()) {
            b();
        }
    }

    public void c(Activity activity) {
        this.f13044a = new WebViewDefaultInterface(activity);
    }

    public void d(Context context) {
        WebView webView = new WebView(context);
        this.f13045b = webView;
        webView.setOnKeyListener(new ViewOnKeyListenerC0144a());
    }

    public void e(Bundle bundle) {
        this.f13046c.a(bundle);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    protected void f(TapsellAdActivity tapsellAdActivity) {
        WebView webView = this.f13045b;
        if (webView == null) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        this.f13045b.getSettings().setBuiltInZoomControls(false);
        if (Build.VERSION.SDK_INT >= 17) {
            this.f13045b.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        c(tapsellAdActivity);
        this.f13045b.addJavascriptInterface(this.f13044a, "JSInterface");
        n();
        this.f13045b.setWebChromeClient(new d(tapsellAdActivity));
        this.f13045b.getSettings().setDomStorageEnabled(true);
    }

    public void g(String str) {
        WebView webView = this.f13045b;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void h(boolean z8) {
        this.f13046c.g(z8);
        WebView webView = this.f13045b;
        if (webView != null) {
            webView.setVisibility(0);
            this.f13046c.b(true);
            if (this.f13046c.f() && this.f13046c.h()) {
                b();
            }
            if (this.f13046c.j()) {
                j();
            }
        }
    }

    public Bundle i(Bundle bundle) {
        return this.f13046c.d(bundle);
    }

    public WebView l() {
        return this.f13045b;
    }

    public void m() {
        WebView webView = this.f13045b;
        if (webView != null) {
            webView.setVisibility(8);
        }
    }

    public void n() {
        this.f13045b.setWebViewClient(new b());
    }

    public boolean o() {
        return this.f13045b != null && l().getVisibility() == 0;
    }

    public void p() {
        WebView webView = this.f13045b;
        if (webView != null) {
            webView.setVisibility(4);
        }
    }

    public void q() {
        WebView webView = this.f13045b;
        if (webView != null) {
            webView.setVisibility(0);
        }
    }

    public void r() {
        this.f13046c.i(true);
        if (this.f13046c.c()) {
            j();
        }
    }

    protected void s() {
        if (this.f13046c.c() && this.f13046c.j()) {
            g("javascript:window.Controller.pause()");
        }
    }

    public void t() {
        if (this.f13045b != null && Looper.myLooper() == Looper.getMainLooper()) {
            WebViewDefaultInterface webViewDefaultInterface = this.f13044a;
            if (webViewDefaultInterface != null) {
                webViewDefaultInterface.stopSoundPlayback();
            }
            this.f13045b.loadUrl("about:blank");
            this.f13045b.stopLoading();
            if (this.f13045b.getHandler() != null) {
                this.f13045b.getHandler().removeCallbacksAndMessages(null);
            }
            this.f13045b.removeAllViews();
            this.f13045b.setWebChromeClient(null);
            this.f13045b.setWebViewClient(null);
            this.f13045b.setTag(null);
            this.f13045b.clearHistory();
            this.f13045b.destroy();
            this.f13045b = null;
        }
    }

    protected void u() {
        if (this.f13046c.c() && this.f13046c.j()) {
            g("javascript:window.Controller.resume()");
        }
    }

    public void v() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        WebView webView = this.f13045b;
        if (webView != null) {
            webView.setLayoutParams(layoutParams);
        }
    }
}
