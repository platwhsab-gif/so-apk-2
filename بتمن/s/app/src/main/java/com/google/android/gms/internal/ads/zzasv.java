package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public class zzasv extends zzass {

    /* renamed from: m, reason: collision with root package name */
    private boolean f8359m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f8360n;

    public zzasv(zzash zzashVar) {
        super(zzashVar);
        zzbv.j().w();
    }

    private final synchronized void v() {
        if (!this.f8360n) {
            this.f8360n = true;
            zzbv.j().x();
        }
    }

    public final synchronized void J1() {
        zzakb.l("Destroying WebView!");
        v();
        zzaoe.f8157a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.x6

            /* renamed from: g, reason: collision with root package name */
            private final zzasv f7318g;

            {
                this.f7318g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7318g.w();
            }
        });
    }

    @Override // android.webkit.WebView
    public synchronized void destroy() {
        if (this.f8359m) {
            return;
        }
        this.f8359m = true;
        u(false);
        zzakb.l("Initiating WebView self destruct sequence in 3...");
        zzakb.l("Loading blank page in WebView, 2...");
        try {
            super.loadUrl("about:blank");
        } catch (UnsatisfiedLinkError e8) {
            zzbv.j().g(e8, "AdWebViewImpl.loadUrlUnsafe");
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public synchronized void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!q5()) {
            super.evaluateJavascript(str, valueCallback);
            return;
        }
        zzane.i("#004 The webview is destroyed. Ignoring action.");
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (!q5()) {
                    u(true);
                }
                v();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.webkit.WebView
    public synchronized void loadData(String str, String str2, String str3) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView
    public synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzass, android.webkit.WebView
    public synchronized void loadUrl(String str) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadUrl(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzass, com.google.android.gms.internal.ads.zzata
    public final synchronized void m(zzasu zzasuVar) {
        if (!q5()) {
            super.m(zzasuVar);
        } else {
            zzakb.l("Blank page loaded, 1...");
            J1();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    @TargetApi(21)
    protected void onDraw(Canvas canvas) {
        if (q5()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public void onPause() {
        if (q5()) {
            return;
        }
        super.onPause();
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public void onResume() {
        if (q5()) {
            return;
        }
        super.onResume();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return !q5() && super.onTouchEvent(motionEvent);
    }

    public final synchronized boolean q5() {
        return this.f8359m;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public void stopLoading() {
        if (q5()) {
            return;
        }
        super.stopLoading();
    }

    protected void u(boolean z8) {
    }

    final /* synthetic */ void w() {
        super.destroy();
    }
}
