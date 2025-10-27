package io.flutter.plugins.urllauncher;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* renamed from: k, reason: collision with root package name */
    public static String f12711k = "close action";

    /* renamed from: l, reason: collision with root package name */
    private static String f12712l = "url";

    /* renamed from: m, reason: collision with root package name */
    private static String f12713m = "enableJavaScript";

    /* renamed from: n, reason: collision with root package name */
    private static String f12714n = "enableDomStorage";

    /* renamed from: i, reason: collision with root package name */
    private WebView f12717i;

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f12715g = new a();

    /* renamed from: h, reason: collision with root package name */
    private final WebViewClient f12716h = new b();

    /* renamed from: j, reason: collision with root package name */
    private IntentFilter f12718j = new IntentFilter(f12711k);

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (WebViewActivity.f12711k.equals(intent.getAction())) {
                WebViewActivity.this.finish();
            }
        }
    }

    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (Build.VERSION.SDK_INT < 21) {
                return false;
            }
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return false;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (Build.VERSION.SDK_INT >= 21) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            webView.loadUrl(str);
            return false;
        }
    }

    private class c extends WebChromeClient {

        class a extends WebViewClient {
            a() {
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(21)
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                WebViewActivity.this.f12717i.loadUrl(webResourceRequest.getUrl().toString());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                WebViewActivity.this.f12717i.loadUrl(str);
                return true;
            }
        }

        private c() {
        }

        /* synthetic */ c(WebViewActivity webViewActivity, a aVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
            a aVar = new a();
            WebView webView2 = new WebView(WebViewActivity.this.f12717i.getContext());
            webView2.setWebViewClient(aVar);
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
    }

    public static Intent b(Context context, String str, boolean z8, boolean z9, Bundle bundle) {
        return new Intent(context, (Class<?>) WebViewActivity.class).putExtra(f12712l, str).putExtra(f12713m, z8).putExtra(f12714n, z9).putExtra("com.android.browser.headers", bundle);
    }

    public static Map<String, String> c(Bundle bundle) {
        if (bundle == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            map.put(str, bundle.getString(str));
        }
        return map;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f12717i = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(f12712l);
        boolean booleanExtra = intent.getBooleanExtra(f12713m, false);
        boolean booleanExtra2 = intent.getBooleanExtra(f12714n, false);
        this.f12717i.loadUrl(stringExtra, c(intent.getBundleExtra("com.android.browser.headers")));
        this.f12717i.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f12717i.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f12717i.setWebViewClient(this.f12716h);
        this.f12717i.getSettings().setSupportMultipleWindows(true);
        this.f12717i.setWebChromeClient(new c(this, null));
        registerReceiver(this.f12715g, this.f12718j);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f12715g);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (i8 != 4 || !this.f12717i.canGoBack()) {
            return super.onKeyDown(i8, keyEvent);
        }
        this.f12717i.goBack();
        return true;
    }
}
