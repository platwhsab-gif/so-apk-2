package ir.tapsell.sdk.bannerads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import ir.tapsell.sdk.models.requestModels.RequestBannerAdSuggestionJsonParams;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorTypeEnum;
import ir.tapsell.sdk.utils.GsonHelper;
import java.util.HashMap;
import java.util.Map;
import y5.d;

/* loaded from: classes.dex */
class a {

    /* renamed from: ir.tapsell.sdk.bannerads.a$a, reason: collision with other inner class name */
    class C0151a extends WebChromeClient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13202a;

        C0151a(Context context) {
            this.f13202a = context;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (consoleMessage.messageLevel().equals(ConsoleMessage.MessageLevel.ERROR)) {
                d6.b.a(this.f13202a, consoleMessage.message(), SdkErrorTypeEnum.TAPSELL_STANDARD);
            }
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return super.onJsAlert(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
            return super.onJsBeforeUnload(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            return super.onJsConfirm(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsTimeout() {
            d6.b.a(this.f13202a, "Error js timeout", SdkErrorTypeEnum.TAPSELL_STANDARD);
            return super.onJsTimeout();
        }
    }

    class b extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13203a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TapsellBannerWebView f13204b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f13205c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f13206d;

        b(Context context, TapsellBannerWebView tapsellBannerWebView, String str, String str2) {
            this.f13203a = context;
            this.f13204b = tapsellBannerWebView;
            this.f13205c = str;
            this.f13206d = str2;
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            super.onFormResubmission(webView, message, message2);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            super.onPageCommitVisible(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if ("https://play.tapsell.ir/standard-banner/index.html?os=android".equalsIgnoreCase(str)) {
                if (Build.VERSION.SDK_INT >= 19) {
                    this.f13204b.evaluateJavascript("initialize(" + this.f13205c + ",'" + this.f13206d + "');", null);
                } else {
                    this.f13204b.loadUrl("javascript:initialize(" + this.f13205c + ",'" + this.f13206d + "');");
                }
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i8, String str, String str2) {
            super.onReceivedError(webView, i8, str, str2);
            if ("https://play.tapsell.ir/standard-banner/index.html?os=android".equalsIgnoreCase(str2)) {
                d6.b.a(this.f13203a, "ReceivedError: , errorCode: " + i8 + ", description: " + str + ", failingUrl: " + str2, SdkErrorTypeEnum.TAPSELL_STANDARD);
                this.f13204b.onError(str);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            TapsellBannerWebView tapsellBannerWebView;
            String string;
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (Build.VERSION.SDK_INT >= 23) {
                if (!"https://play.tapsell.ir/standard-banner/index.html?os=android".equalsIgnoreCase(webResourceRequest.getUrl().toString())) {
                    return;
                }
                d6.b.a(this.f13203a, "Error ReceivedError: url:" + webResourceRequest.getUrl().toString() + ", error: " + ((Object) webResourceError.getDescription()), SdkErrorTypeEnum.TAPSELL_STANDARD);
                tapsellBannerWebView = this.f13204b;
                string = webResourceError.getDescription().toString();
            } else {
                if (!"https://play.tapsell.ir/standard-banner/index.html?os=android".equalsIgnoreCase(webResourceRequest.getUrl().toString())) {
                    return;
                }
                d6.b.a(this.f13203a, "Error ReceivedError: url:" + webResourceRequest.getUrl().toString() + ", error: " + webResourceError.toString(), SdkErrorTypeEnum.TAPSELL_STANDARD);
                tapsellBannerWebView = this.f13204b;
                string = webResourceError.toString();
            }
            tapsellBannerWebView.onError(string);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if ("https://play.tapsell.ir/standard-banner/index.html?os=android".equalsIgnoreCase(webResourceRequest.getUrl().toString())) {
                d6.b.a(this.f13203a, "Error ReceivedHttpError: url:" + webResourceRequest.getUrl().toString() + ", error: " + webResourceResponse.getReasonPhrase(), SdkErrorTypeEnum.TAPSELL_STANDARD);
                this.f13204b.onError(webResourceResponse.getReasonPhrase());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            if ("https://play.tapsell.ir/standard-banner/index.html?os=android".equalsIgnoreCase(webView.getUrl())) {
                d6.b.a(this.f13203a, "Error ReceivedSSLError: , error: " + sslError.toString(), SdkErrorTypeEnum.TAPSELL_STANDARD);
                this.f13204b.onError("SSL Error");
            }
        }

        @Override // android.webkit.WebViewClient
        public void onTooManyRedirects(WebView webView, Message message, Message message2) {
            super.onTooManyRedirects(webView, message, message2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return null;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    static void a(Context context, TapsellBannerWebView tapsellBannerWebView, String str, int i8, SdkPlatformEnum sdkPlatformEnum, HashMap<String, String> map) {
        Map<String, String> mapC = d.c();
        mapC.put("sdk-platform", sdkPlatformEnum.name());
        String strR = GsonHelper.getCustomGson().r(mapC);
        RequestBannerAdSuggestionJsonParams requestBannerAdSuggestionJsonParams = new RequestBannerAdSuggestionJsonParams(str, i8);
        requestBannerAdSuggestionJsonParams.setUserExtraInfo(y5.b.I().h());
        requestBannerAdSuggestionJsonParams.setExtraParams(map);
        b6.b.s(true, "bannerUrl: https://play.tapsell.ir/standard-banner/index.html?os=android");
        b6.b.s(true, "headers: " + strR);
        String strR2 = GsonHelper.getCustomGson().r(requestBannerAdSuggestionJsonParams);
        b6.b.s(true, "body: " + strR2);
        tapsellBannerWebView.loadUrl("https://play.tapsell.ir/standard-banner/index.html?os=android");
        tapsellBannerWebView.getSettings().setJavaScriptEnabled(true);
        tapsellBannerWebView.addJavascriptInterface(new TapsellBannerViewInterface(context, tapsellBannerWebView), "JSInterface");
        tapsellBannerWebView.setWebChromeClient(new C0151a(context));
        tapsellBannerWebView.setWebViewClient(new b(context, tapsellBannerWebView, strR, strR2));
        tapsellBannerWebView.clearCache(true);
        if (Build.VERSION.SDK_INT >= 21) {
            tapsellBannerWebView.getSettings().setMixedContentMode(0);
        }
    }
}
