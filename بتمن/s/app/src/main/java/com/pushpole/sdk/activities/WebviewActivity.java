package com.pushpole.sdk.activities;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.R;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import g4.o;
import w3.c;

/* loaded from: classes.dex */
public class WebviewActivity extends Activity {

    /* renamed from: g, reason: collision with root package name */
    private String f10856g;

    /* renamed from: h, reason: collision with root package name */
    private String f10857h;

    /* renamed from: i, reason: collision with root package name */
    private WebView f10858i;

    class a extends WebViewClient {
        private a() {
        }

        /* synthetic */ a(WebviewActivity webviewActivity, byte b8) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        private Context f10860a;

        public b(Context context) {
            this.f10860a = context;
        }

        @JavascriptInterface
        public final void sendResult(String str) {
            f.h("Data from javascript is : ".concat(String.valueOf(str)), new Object[0]);
            String strSubstring = str.substring(1, str.length() - 1);
            j jVar = new j();
            if (strSubstring.contains(":")) {
                String[] strArrSplit = strSubstring.split(":");
                jVar.put(strArrSplit[0].substring(1, strArrSplit[0].length() - 1), strArrSplit[1].substring(1, strArrSplit[1].length() - 1));
            }
            jVar.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), WebviewActivity.this.f10857h);
            jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
            c.a(this.f10860a).e(Constants.a("\u0087EE"), jVar.i().toString());
            WebviewActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10856g = getIntent().getStringExtra(Constants.a("\u0088\u0085\u007f"));
        this.f10857h = getIntent().getStringExtra(Constants.a("\u008axu\u0089|x\u008ar\u0082\u0085|z|\u0081t\u007fr\u0080\u0086z\\w"));
        setContentView(R.layout.pushpole_webview_layout);
        this.f10858i = (WebView) findViewById(R.id.pushpole_webview);
        if (Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAf[bjrjXUi\\Xj").equals(getIntent().getAction())) {
            if (!o.b(this.f10856g)) {
                this.f10856g = "abcd";
            }
            byte b8 = 0;
            try {
                this.f10858i.getSettings().setLoadsImagesAutomatically(true);
                this.f10858i.getSettings().setJavaScriptEnabled(true);
                this.f10858i.setScrollBarStyle(0);
                this.f10858i.setWebViewClient(new a(this, b8));
                this.f10858i.getSettings().setJavaScriptEnabled(true);
                this.f10858i.addJavascriptInterface(new b(this), "app");
                this.f10858i.loadUrl(this.f10856g);
            } catch (Exception e8) {
                f.p("Show Webview has error", new com.pushpole.sdk.internal.log.c("error", e8.getMessage()));
            }
        }
    }
}
