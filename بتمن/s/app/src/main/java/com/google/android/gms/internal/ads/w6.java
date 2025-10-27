package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.net.http.SslError;
import android.view.KeyEvent;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

@zzadh
/* loaded from: classes.dex */
final class w6 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    private final zzasx f7280a;

    /* renamed from: b, reason: collision with root package name */
    private final zzatb f7281b;

    /* renamed from: c, reason: collision with root package name */
    private final zzasz f7282c;

    /* renamed from: d, reason: collision with root package name */
    private final zzata f7283d;

    /* renamed from: e, reason: collision with root package name */
    private final z6 f7284e = new z6();

    w6(zzasx zzasxVar, zzatb zzatbVar, zzasz zzaszVar, zzata zzataVar) {
        this.f7280a = zzasxVar;
        this.f7281b = zzatbVar;
        this.f7282c = zzaszVar;
        this.f7283d = zzataVar;
    }

    private final boolean a(zzasu zzasuVar) {
        return this.f7280a.x(zzasuVar);
    }

    private final WebResourceResponse b(zzasu zzasuVar) {
        return this.f7281b.e(zzasuVar);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        if (str == null) {
            return;
        }
        zzakb.l(str.length() != 0 ? "Loading resource: ".concat(str) : new String("Loading resource: "));
        this.f7282c.r(new zzasu(str));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (str == null) {
            return;
        }
        this.f7283d.m(new zzasu(str));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i8, String str, String str2) {
        this.f7284e.c(i8, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f7284e.a(sslError);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(24)
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return null;
        }
        return b(new zzasu(webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str == null) {
            return null;
        }
        return b(new zzasu(str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(24)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            return false;
        }
        return a(new zzasu(webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str == null) {
            return false;
        }
        return a(new zzasu(str));
    }
}
