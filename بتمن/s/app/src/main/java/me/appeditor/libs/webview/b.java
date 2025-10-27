package me.appeditor.libs.webview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import i5.j;
import i5.k;
import java.util.HashMap;
import me.appeditor.libs.webview.a;

/* loaded from: classes.dex */
public class b implements l5.d, k.c {

    /* renamed from: g, reason: collision with root package name */
    private final me.appeditor.libs.webview.a f14749g;

    /* renamed from: h, reason: collision with root package name */
    private final k f14750h;

    /* renamed from: i, reason: collision with root package name */
    private final Context f14751i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14752j = false;

    /* renamed from: k, reason: collision with root package name */
    private String f14753k = null;

    /* renamed from: l, reason: collision with root package name */
    private h7.a f14754l;

    class a implements DownloadListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f14755g;

        a(Context context) {
            this.f14755g = context;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j8) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            this.f14755g.startActivity(intent);
        }
    }

    /* renamed from: me.appeditor.libs.webview.b$b, reason: collision with other inner class name */
    class C0179b implements a.d {

        /* renamed from: me.appeditor.libs.webview.b$b$a */
        class a extends HashMap<String, Object> {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f14758g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f14759h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ String f14760i;

            a(String str, int i8, String str2) {
                this.f14758g = str;
                this.f14759h = i8;
                this.f14760i = str2;
                put("errorDesc", str);
                put("errorCode", Integer.valueOf(i8));
                put("failingUrl", str2);
            }
        }

        C0179b() {
        }

        @Override // me.appeditor.libs.webview.a.d
        public void a(String str, Bitmap bitmap) {
        }

        @Override // me.appeditor.libs.webview.a.d
        public void b(String str, String str2, String str3, long j8, String str4, String str5) {
        }

        @Override // me.appeditor.libs.webview.a.d
        public void c(int i8, String str, String str2) {
            b.this.f14750h.c("onPageError", new a(str, i8, str2));
        }

        @Override // me.appeditor.libs.webview.a.d
        public void d(String str) {
        }

        @Override // me.appeditor.libs.webview.a.d
        public void e(String str) {
        }
    }

    private class c extends WebChromeClient {

        /* renamed from: a, reason: collision with root package name */
        private View f14762a;

        /* renamed from: b, reason: collision with root package name */
        private WebChromeClient.CustomViewCallback f14763b;

        /* renamed from: c, reason: collision with root package name */
        private int f14764c;

        /* renamed from: d, reason: collision with root package name */
        private int f14765d;

        class a extends HashMap<String, Object> {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ PermissionRequest f14767g;

            a(PermissionRequest permissionRequest) {
                this.f14767g = permissionRequest;
                put("permission1", permissionRequest.getResources()[0]);
                if (permissionRequest.getResources().length > 1) {
                    put("permission2", permissionRequest.getResources()[1]);
                }
                if (permissionRequest.getResources().length > 2) {
                    put("permission3", permissionRequest.getResources()[2]);
                }
            }
        }

        c() {
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            if (this.f14762a == null) {
                return null;
            }
            return BitmapFactory.decodeResource(b.this.f14751i.getResources(), 2130837573);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            ((FrameLayout) b.this.f14754l.f12033k.getWindow().getDecorView()).removeView(this.f14762a);
            this.f14762a = null;
            b.this.f14754l.f12033k.getWindow().getDecorView().setSystemUiVisibility(this.f14765d);
            b.this.f14754l.f12033k.setRequestedOrientation(this.f14764c);
            this.f14763b.onCustomViewHidden();
            this.f14763b = null;
        }

        @Override // android.webkit.WebChromeClient
        @TargetApi(21)
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            Log.d("Test", "onPermissionRequest==============================2");
            Log.d("Test", "onPermissionRequest" + permissionRequest.getResources()[0]);
            if (permissionRequest.getResources().length > 1) {
                Log.d("Test", "onPermissionRequest2" + permissionRequest.getResources()[1]);
            }
            b.this.f14750h.c("onPermissionRequest", new a(permissionRequest));
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            if (this.f14762a != null) {
                onHideCustomView();
                return;
            }
            this.f14762a = view;
            this.f14765d = b.this.f14754l.f12033k.getWindow().getDecorView().getSystemUiVisibility();
            this.f14764c = b.this.f14754l.f12033k.getRequestedOrientation();
            this.f14763b = customViewCallback;
            ((FrameLayout) b.this.f14754l.f12033k.getWindow().getDecorView()).addView(this.f14762a, new FrameLayout.LayoutParams(-1, -1));
            b.this.f14754l.f12033k.getWindow().getDecorView().setSystemUiVisibility(3846);
        }
    }

    class d extends WebViewClient {
        d() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            if (b.this.f14752j && b.this.f14753k != null) {
                if (!uri.getHost().contains(Uri.parse(b.this.f14753k).getHost())) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    intent.setData(Uri.parse(str));
                    b.this.f14751i.startActivity(intent);
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    b(i5.c cVar, Context context, int i8, HashMap<String, Object> map, View view, h7.a aVar) {
        this.f14751i = context;
        this.f14754l = aVar;
        me.appeditor.libs.webview.a aVar2 = new me.appeditor.libs.webview.a(context);
        this.f14749g = aVar2;
        aVar2.setWebViewClient(new d());
        aVar2.getSettings().setJavaScriptEnabled(true);
        aVar2.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        aVar2.getSettings().setAppCacheEnabled(true);
        aVar2.getSettings().setAllowFileAccess(true);
        aVar2.getSettings().setAllowFileAccessFromFileURLs(true);
        aVar2.getSettings().setAllowUniversalAccessFromFileURLs(true);
        aVar2.getSettings().setBuiltInZoomControls(true);
        aVar2.getSettings().setDisplayZoomControls(false);
        aVar2.getSettings().setLoadWithOverviewMode(true);
        aVar2.getSettings().setUseWideViewPort(true);
        aVar2.getSettings().setSaveFormData(true);
        aVar2.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 7.0; SM-N920C) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/85.0.4183.101 Mobile Safari/537.36");
        aVar2.setWebChromeClient(new c());
        aVar2.setDownloadListener(new a(context));
        k kVar = new k(cVar, "me.appeditor.libs/webview" + i8);
        this.f14750h = kVar;
        kVar.e(this);
        aVar2.l(aVar.f12033k, new C0179b());
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        if (this.f14749g == null) {
            dVar.a(Boolean.FALSE);
            return;
        }
        if (jVar.f12313a.equals("goBack")) {
            dVar.a(Boolean.valueOf(!this.f14749g.f()));
        }
        if (jVar.f12313a.equals("loadUrl")) {
            if (this.f14753k == null) {
                this.f14753k = (String) jVar.a("url");
            }
            this.f14749g.loadUrl((String) jVar.a("url"));
            dVar.a(Boolean.TRUE);
        }
        if (jVar.f12313a.equals("loadHtml")) {
            this.f14753k = null;
            this.f14749g.loadDataWithBaseURL("", (String) jVar.a("html"), "text/html", "UTF-8", "");
            this.f14749g.getSettings().setBuiltInZoomControls(jVar.a("zoomable") != null ? ((Boolean) jVar.a("zoomable")).booleanValue() : false);
            dVar.a(Boolean.TRUE);
        }
        if (jVar.f12313a.equals("openExternalUrlInBrowser")) {
            this.f14752j = true;
            dVar.a(Boolean.TRUE);
        }
    }

    @Override // l5.d
    public /* synthetic */ void b(View view) {
        l5.c.a(this, view);
    }

    @Override // l5.d
    public void c() {
        me.appeditor.libs.webview.a aVar = this.f14749g;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // l5.d
    public /* synthetic */ void d() {
        l5.c.b(this);
    }

    @Override // l5.d
    public View getView() {
        return this.f14749g;
    }

    public void i() {
        this.f14749g.destroy();
    }

    public void j(int i8, int i9, Intent intent) {
        me.appeditor.libs.webview.a aVar = this.f14749g;
        if (aVar != null) {
            aVar.e(i8, i9, intent);
        }
    }
}
