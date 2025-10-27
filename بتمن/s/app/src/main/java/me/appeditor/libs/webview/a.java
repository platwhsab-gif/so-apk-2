package me.appeditor.libs.webview;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;

/* loaded from: classes.dex */
public class a extends WebView {

    /* renamed from: u, reason: collision with root package name */
    protected static final String[] f14731u = {"org.mozilla.firefox", "com.android.chrome", "com.opera.browser", "org.mozilla.firefox_beta", "com.chrome.beta", "com.opera.browser.beta"};

    /* renamed from: g, reason: collision with root package name */
    protected WeakReference<Activity> f14732g;

    /* renamed from: h, reason: collision with root package name */
    protected WeakReference<Fragment> f14733h;

    /* renamed from: i, reason: collision with root package name */
    protected d f14734i;

    /* renamed from: j, reason: collision with root package name */
    protected final List<String> f14735j;

    /* renamed from: k, reason: collision with root package name */
    protected ValueCallback<Uri> f14736k;

    /* renamed from: l, reason: collision with root package name */
    protected ValueCallback<Uri[]> f14737l;

    /* renamed from: m, reason: collision with root package name */
    protected long f14738m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14739n;

    /* renamed from: o, reason: collision with root package name */
    protected int f14740o;

    /* renamed from: p, reason: collision with root package name */
    protected WebViewClient f14741p;

    /* renamed from: q, reason: collision with root package name */
    protected WebChromeClient f14742q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f14743r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14744s;

    /* renamed from: t, reason: collision with root package name */
    protected final Map<String, String> f14745t;

    /* renamed from: me.appeditor.libs.webview.a$a, reason: collision with other inner class name */
    class C0178a extends WebViewClient {
        C0178a() {
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z8) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.doUpdateVisitedHistory(webView, str, z8);
            } else {
                super.doUpdateVisitedHistory(webView, str, z8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onFormResubmission(webView, message, message2);
            } else {
                super.onFormResubmission(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onLoadResource(webView, str);
            } else {
                super.onLoadResource(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            d dVar;
            if (!a.this.b() && (dVar = a.this.f14734i) != null) {
                dVar.e(str);
            }
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            d dVar;
            if (!a.this.b() && (dVar = a.this.f14734i) != null) {
                dVar.a(str, bitmap);
            }
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            if (Build.VERSION.SDK_INT >= 21) {
                WebViewClient webViewClient = a.this.f14741p;
                if (webViewClient != null) {
                    webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
                } else {
                    super.onReceivedClientCertRequest(webView, clientCertRequest);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i8, String str, String str2) {
            a.this.k();
            d dVar = a.this.f14734i;
            if (dVar != null) {
                dVar.c(i8, str, str2);
            }
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, i8, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } else {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            if (Build.VERSION.SDK_INT >= 12) {
                WebViewClient webViewClient = a.this.f14741p;
                if (webViewClient != null) {
                    webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
                } else {
                    super.onReceivedLoginRequest(webView, str, str2, str3);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f8, float f9) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onScaleChanged(webView, f8, f9);
            } else {
                super.onScaleChanged(webView, f8, f9);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null) {
                webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            } else {
                super.onUnhandledKeyEvent(webView, keyEvent);
            }
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            WebViewClient webViewClient = a.this.f14741p;
            return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, webResourceRequest) : super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (Build.VERSION.SDK_INT < 11) {
                return null;
            }
            WebViewClient webViewClient = a.this.f14741p;
            return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, str) : super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = a.this.f14741p;
            return webViewClient != null ? webViewClient.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Intent intent;
            if (!a.this.d(str)) {
                d dVar = a.this.f14734i;
                if (dVar != null) {
                    dVar.d(str);
                }
                return true;
            }
            WebViewClient webViewClient = a.this.f14741p;
            if (webViewClient != null && webViewClient.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme != null) {
                if (scheme.equals("tel")) {
                    intent = new Intent("android.intent.action.DIAL", uri);
                } else if (scheme.equals("sms") || scheme.equals("mailto")) {
                    intent = new Intent("android.intent.action.SENDTO", uri);
                } else if (scheme.equals("whatsapp")) {
                    intent = new Intent("android.intent.action.SENDTO", uri);
                    intent.setPackage("com.whatsapp");
                } else {
                    intent = null;
                }
                if (intent != null) {
                    intent.addFlags(268435456);
                    try {
                        WeakReference<Activity> weakReference = a.this.f14732g;
                        if (weakReference == null || weakReference.get() == null) {
                            a.this.getContext().startActivity(intent);
                        } else {
                            a.this.f14732g.get().startActivity(intent);
                        }
                    } catch (ActivityNotFoundException unused) {
                    }
                    return true;
                }
            }
            String queryParameter = uri.getQueryParameter("externalBrowser");
            if (queryParameter == null || !queryParameter.equals("1")) {
                webView.loadUrl(str);
                return true;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(str));
            a.this.getContext().startActivity(intent2);
            return true;
        }
    }

    class b extends WebChromeClient {
        b() {
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.getDefaultVideoPoster() : super.getDefaultVideoPoster();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.getVideoLoadingProgressView() : super.getVideoLoadingProgressView();
        }

        @Override // android.webkit.WebChromeClient
        public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.getVisitedHistory(valueCallback);
            } else {
                super.getVisitedHistory(valueCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView webView) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onCloseWindow(webView);
            } else {
                super.onCloseWindow(webView);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onConsoleMessage(String str, int i8, String str2) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onConsoleMessage(str, i8, str2);
            } else {
                super.onConsoleMessage(str, i8, str2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onCreateWindow(webView, z8, z9, message) : super.onCreateWindow(webView, z8, z9, message);
        }

        @Override // android.webkit.WebChromeClient
        public void onExceededDatabaseQuota(String str, String str2, long j8, long j9, long j10, WebStorage.QuotaUpdater quotaUpdater) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onExceededDatabaseQuota(str, str2, j8, j9, j10, quotaUpdater);
            } else {
                super.onExceededDatabaseQuota(str, str2, j8, j9, j10, quotaUpdater);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onGeolocationPermissionsHidePrompt();
            } else {
                super.onGeolocationPermissionsHidePrompt();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            a aVar = a.this;
            if (aVar.f14743r) {
                callback.invoke(str, true, false);
                return;
            }
            WebChromeClient webChromeClient = aVar.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
            } else {
                super.onGeolocationPermissionsShowPrompt(str, callback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onHideCustomView();
            } else {
                super.onHideCustomView();
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onJsAlert(webView, str, str2, jsResult) : super.onJsAlert(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult) : super.onJsBeforeUnload(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onJsConfirm(webView, str, str2, jsResult) : super.onJsConfirm(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult) : super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsTimeout() {
            WebChromeClient webChromeClient = a.this.f14742q;
            return webChromeClient != null ? webChromeClient.onJsTimeout() : super.onJsTimeout();
        }

        @Override // android.webkit.WebChromeClient
        @SuppressLint({"NewApi"})
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            if (Build.VERSION.SDK_INT >= 21) {
                WebChromeClient webChromeClient = a.this.f14742q;
                if (webChromeClient != null) {
                    webChromeClient.onPermissionRequest(permissionRequest);
                } else {
                    super.onPermissionRequest(permissionRequest);
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        @SuppressLint({"NewApi"})
        public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
            if (Build.VERSION.SDK_INT >= 21) {
                WebChromeClient webChromeClient = a.this.f14742q;
                if (webChromeClient != null) {
                    webChromeClient.onPermissionRequestCanceled(permissionRequest);
                } else {
                    super.onPermissionRequestCanceled(permissionRequest);
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i8) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onProgressChanged(webView, i8);
            } else {
                super.onProgressChanged(webView, i8);
            }
        }

        public void onReachedMaxAppCacheSize(long j8, long j9, WebStorage.QuotaUpdater quotaUpdater) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onReachedMaxAppCacheSize(j8, j9, quotaUpdater);
            } else {
                super.onReachedMaxAppCacheSize(j8, j9, quotaUpdater);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onReceivedIcon(webView, bitmap);
            } else {
                super.onReceivedIcon(webView, bitmap);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onReceivedTitle(webView, str);
            } else {
                super.onReceivedTitle(webView, str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTouchIconUrl(WebView webView, String str, boolean z8) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onReceivedTouchIconUrl(webView, str, z8);
            } else {
                super.onReceivedTouchIconUrl(webView, str, z8);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onRequestFocus(WebView webView) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onRequestFocus(webView);
            } else {
                super.onRequestFocus(webView);
            }
        }

        @Override // android.webkit.WebChromeClient
        @SuppressLint({"NewApi"})
        public void onShowCustomView(View view, int i8, WebChromeClient.CustomViewCallback customViewCallback) {
            if (Build.VERSION.SDK_INT >= 14) {
                WebChromeClient webChromeClient = a.this.f14742q;
                if (webChromeClient != null) {
                    webChromeClient.onShowCustomView(view, i8, customViewCallback);
                } else {
                    super.onShowCustomView(view, i8, customViewCallback);
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient webChromeClient = a.this.f14742q;
            if (webChromeClient != null) {
                webChromeClient.onShowCustomView(view, customViewCallback);
            } else {
                super.onShowCustomView(view, customViewCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (Build.VERSION.SDK_INT < 21) {
                return false;
            }
            a.this.h(null, valueCallback, fileChooserParams.getMode() == 1);
            return true;
        }
    }

    class c implements DownloadListener {
        c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j8) {
            String strGuessFileName = URLUtil.guessFileName(str, str3, str4);
            d dVar = a.this.f14734i;
            if (dVar != null) {
                dVar.b(str, strGuessFileName, str4, j8, str3, str2);
            }
        }
    }

    public interface d {
        void a(String str, Bitmap bitmap);

        void b(String str, String str2, String str3, long j8, String str4, String str5);

        void c(int i8, String str, String str2);

        void d(String str);

        void e(String str);
    }

    public a(Context context) {
        super(context);
        this.f14735j = new LinkedList();
        this.f14740o = 51426;
        this.f14744s = "*/*";
        this.f14745t = new HashMap();
        c(context);
    }

    protected static String a(String str) throws IllegalArgumentException, UnsupportedEncodingException {
        return new String(Base64.decode(str, 0), "UTF-8");
    }

    protected static String getLanguageIso3() {
        try {
            return Locale.getDefault().getISO3Language().toLowerCase(Locale.US);
        } catch (MissingResourceException unused) {
            return "eng";
        }
    }

    @SuppressLint({"NewApi"})
    protected static void i(WebSettings webSettings, boolean z8) {
        if (Build.VERSION.SDK_INT >= 16) {
            webSettings.setAllowFileAccessFromFileURLs(z8);
            webSettings.setAllowUniversalAccessFromFileURLs(z8);
        }
    }

    protected boolean b() {
        return this.f14738m + 500 >= System.currentTimeMillis();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void c(Context context) {
        if (isInEditMode()) {
            return;
        }
        if (context instanceof Activity) {
            this.f14732g = new WeakReference<>((Activity) context);
        }
        this.f14739n = getLanguageIso3();
        setFocusable(true);
        setFocusableInTouchMode(true);
        setSaveEnabled(true);
        String path = context.getFilesDir().getPath();
        String str = path.substring(0, path.lastIndexOf("/")) + "/databases";
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        i(settings, false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 18) {
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        }
        settings.setDatabaseEnabled(true);
        if (i8 < 19) {
            settings.setDatabasePath(str);
        }
        o(settings, true);
        setThirdPartyCookiesEnabled(true);
        super.setWebViewClient(new C0178a());
        super.setWebChromeClient(new b());
        setDownloadListener(new c());
    }

    public boolean d(String str) {
        if (this.f14735j.size() == 0) {
            return true;
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (host == null || !host.matches("^[a-zA-Z0-9._!~*')(;:&=+$,%\\[\\]-]*$")) {
            return false;
        }
        String userInfo = uri.getUserInfo();
        if (userInfo != null && !userInfo.matches("^[a-zA-Z0-9._!~*')(;:&=+$,%-]*$")) {
            return false;
        }
        for (String str2 : this.f14735j) {
            if (!host.equals(str2)) {
                if (host.endsWith("." + str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public void e(int i8, int i9, Intent intent) {
        Uri[] uriArr;
        Uri[] uriArr2;
        int i10;
        if (i8 == this.f14740o) {
            if (i9 != -1) {
                ValueCallback<Uri> valueCallback = this.f14736k;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                    this.f14736k = null;
                    return;
                }
                ValueCallback<Uri[]> valueCallback2 = this.f14737l;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                    this.f14737l = null;
                }
                return;
            }
            if (intent != null) {
                ValueCallback<Uri> valueCallback3 = this.f14736k;
                if (valueCallback3 != null) {
                    valueCallback3.onReceiveValue(intent.getData());
                    this.f14736k = null;
                    return;
                }
                if (this.f14737l != null) {
                    try {
                    } catch (Exception unused) {
                        uriArr = null;
                    }
                    if (intent.getDataString() != null) {
                        uriArr2 = new Uri[]{Uri.parse(intent.getDataString())};
                    } else if (Build.VERSION.SDK_INT < 16 || intent.getClipData() == null) {
                        uriArr2 = null;
                    } else {
                        int itemCount = intent.getClipData().getItemCount();
                        uriArr = new Uri[itemCount];
                        for (i10 = 0; i10 < itemCount; i10++) {
                            try {
                                uriArr[i10] = intent.getClipData().getItemAt(i10).getUri();
                            } catch (Exception unused2) {
                            }
                        }
                        uriArr2 = uriArr;
                    }
                    this.f14737l.onReceiveValue(uriArr2);
                    this.f14737l = null;
                }
            }
        }
    }

    public boolean f() {
        if (!canGoBack()) {
            return true;
        }
        goBack();
        return false;
    }

    public void g() {
        try {
            ((ViewGroup) getParent()).removeView(this);
        } catch (Exception unused) {
        }
        try {
            removeAllViews();
        } catch (Exception unused2) {
        }
        destroy();
    }

    protected String getFileUploadPromptLabel() {
        try {
            return this.f14739n.equals("zho") ? a("6YCJ5oup5LiA5Liq5paH5Lu2") : this.f14739n.equals("spa") ? a("RWxpamEgdW4gYXJjaGl2bw==") : this.f14739n.equals("hin") ? a("4KSP4KSVIOCkq+CkvOCkvuCkh+CksiDgpJrgpYHgpKjgpYfgpII=") : this.f14739n.equals("ben") ? a("4KaP4KaV4Kaf4Ka/IOCmq+CmvuCmh+CmsiDgpqjgpr/gprDgp43gpqzgpr7gpprgpqg=") : this.f14739n.equals("ara") ? a("2KfYrtiq2YrYp9ixINmF2YTZgSDZiNin2K3Yrw==") : this.f14739n.equals("por") ? a("RXNjb2xoYSB1bSBhcnF1aXZv") : this.f14739n.equals("rus") ? a("0JLRi9Cx0LXRgNC40YLQtSDQvtC00LjQvSDRhNCw0LnQuw==") : this.f14739n.equals("jpn") ? a("MeODleOCoeOCpOODq+OCkumBuOaKnuOBl+OBpuOBj+OBoOOBleOBhA==") : this.f14739n.equals("pan") ? a("4KiH4Kmx4KiVIOCoq+CovuCoh+CosiDgqJrgqYHgqKPgqYs=") : this.f14739n.equals("deu") ? a("V8OkaGxlIGVpbmUgRGF0ZWk=") : this.f14739n.equals("jav") ? a("UGlsaWggc2lqaSBiZXJrYXM=") : this.f14739n.equals("msa") ? a("UGlsaWggc2F0dSBmYWls") : this.f14739n.equals("tel") ? a("4LCS4LCVIOCwq+CxhuCxluCwsuCxjeCwqOCxgSDgsI7gsILgsJrgsYHgsJXgsYvgsILgsKHgsL8=") : this.f14739n.equals("vie") ? a("Q2jhu41uIG3hu5l0IHThuq1wIHRpbg==") : this.f14739n.equals("kor") ? a("7ZWY64KY7J2YIO2MjOydvOydhCDshKDtg50=") : this.f14739n.equals("fra") ? a("Q2hvaXNpc3NleiB1biBmaWNoaWVy") : this.f14739n.equals("mar") ? a("4KSr4KS+4KSH4KSyIOCkqOCkv+CkteCkoeCkvg==") : this.f14739n.equals("tam") ? a("4K6S4K6w4K+BIOCuleCvh+CuvuCuquCvjeCuquCviCDgrqTgr4fgrrDgr43grrXgr4E=") : this.f14739n.equals("urd") ? a("2KfbjNqpINmB2KfYptmEINmF24zauiDYs9uSINin2YbYqtiu2KfYqCDaqdix24zaug==") : this.f14739n.equals("fas") ? a("2LHYpyDYp9mG2KrYrtin2Kgg2qnZhtuM2K8g24zaqSDZgdin24zZhA==") : this.f14739n.equals("tur") ? a("QmlyIGRvc3lhIHNlw6dpbg==") : this.f14739n.equals("ita") ? a("U2NlZ2xpIHVuIGZpbGU=") : this.f14739n.equals("tha") ? a("4LmA4Lil4Li34Lit4LiB4LmE4Lif4Lil4LmM4Lir4LiZ4Li24LmI4LiH") : this.f14739n.equals("guj") ? a("4KqP4KqVIOCqq+CqvuCqh+CqsuCqqOCrhyDgqqrgqrjgqoLgqqY=") : "Choose a file";
        } catch (Exception unused) {
            return "Choose a file";
        }
    }

    public List<String> getPermittedHostnames() {
        return this.f14735j;
    }

    @SuppressLint({"NewApi"})
    protected void h(ValueCallback<Uri> valueCallback, ValueCallback<Uri[]> valueCallback2, boolean z8) {
        ValueCallback<Uri> valueCallback3 = this.f14736k;
        if (valueCallback3 != null) {
            valueCallback3.onReceiveValue(null);
        }
        this.f14736k = valueCallback;
        ValueCallback<Uri[]> valueCallback4 = this.f14737l;
        if (valueCallback4 != null) {
            valueCallback4.onReceiveValue(null);
        }
        this.f14737l = valueCallback2;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        if (z8 && Build.VERSION.SDK_INT >= 18) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        intent.setType(this.f14744s);
        WeakReference<Fragment> weakReference = this.f14733h;
        if (weakReference != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 11) {
            this.f14733h.get().startActivityForResult(Intent.createChooser(intent, getFileUploadPromptLabel()), this.f14740o);
            return;
        }
        WeakReference<Activity> weakReference2 = this.f14732g;
        if (weakReference2 == null || weakReference2.get() == null) {
            return;
        }
        this.f14732g.get().startActivityForResult(Intent.createChooser(intent, getFileUploadPromptLabel()), this.f14740o);
    }

    @SuppressLint({"NewApi"})
    protected void j() {
        Activity activity;
        WeakReference<Fragment> weakReference = this.f14733h;
        if (weakReference == null || weakReference.get() == null || Build.VERSION.SDK_INT < 11 || this.f14733h.get().getActivity() == null) {
            WeakReference<Activity> weakReference2 = this.f14732g;
            if (weakReference2 == null || weakReference2.get() == null) {
                return;
            } else {
                activity = this.f14732g.get();
            }
        } else {
            activity = this.f14733h.get().getActivity();
        }
        getSettings().setGeolocationDatabasePath(activity.getFilesDir().getPath());
    }

    protected void k() {
        this.f14738m = System.currentTimeMillis();
    }

    public void l(Activity activity, d dVar) {
        m(activity, dVar, 51426);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.f14745t.size() > 0) {
            super.loadUrl(str, this.f14745t);
        } else {
            super.loadUrl(str);
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (map == null) {
            map = this.f14745t;
        } else if (this.f14745t.size() > 0) {
            map.putAll(this.f14745t);
        }
        super.loadUrl(str, map);
    }

    public void m(Activity activity, d dVar, int i8) {
        if (activity != null) {
            this.f14732g = new WeakReference<>(activity);
        } else {
            this.f14732g = null;
        }
        n(dVar, i8);
    }

    protected void n(d dVar, int i8) {
        this.f14734i = dVar;
        this.f14740o = i8;
    }

    @SuppressLint({"NewApi"})
    protected void o(WebSettings webSettings, boolean z8) {
        if (Build.VERSION.SDK_INT >= 21) {
            webSettings.setMixedContentMode(!z8 ? 1 : 0);
        }
    }

    @Override // android.webkit.WebView
    @SuppressLint({"NewApi"})
    public void onPause() {
        pauseTimers();
        if (Build.VERSION.SDK_INT >= 11) {
            super.onPause();
        }
    }

    @Override // android.webkit.WebView
    @SuppressLint({"NewApi"})
    public void onResume() {
        if (Build.VERSION.SDK_INT >= 11) {
            super.onResume();
        }
        resumeTimers();
    }

    public void setCookiesEnabled(boolean z8) {
        CookieManager.getInstance().setAcceptCookie(z8);
    }

    public void setDesktopMode(boolean z8) {
        WebSettings settings = getSettings();
        String userAgentString = settings.getUserAgentString();
        settings.setUserAgentString(z8 ? userAgentString.replace("Mobile", "eliboM").replace("Android", "diordnA") : userAgentString.replace("eliboM", "Mobile").replace("diordnA", "Android"));
        settings.setUseWideViewPort(z8);
        settings.setLoadWithOverviewMode(z8);
        settings.setSupportZoom(z8);
        settings.setBuiltInZoomControls(z8);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void setGeolocationEnabled(boolean z8) {
        if (z8) {
            getSettings().setJavaScriptEnabled(true);
            getSettings().setGeolocationEnabled(true);
            j();
        }
        this.f14743r = z8;
    }

    public void setMixedContentAllowed(boolean z8) {
        o(getSettings(), z8);
    }

    @SuppressLint({"NewApi"})
    public void setThirdPartyCookiesEnabled(boolean z8) {
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, z8);
        }
    }

    public void setUploadableFileTypes(String str) {
        this.f14744s = str;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f14742q = webChromeClient;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.f14741p = webViewClient;
    }
}
