package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* loaded from: classes.dex */
final class vf implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private ValueCallback<String> f7260g = new wf(this);

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzge f7261h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ WebView f7262i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f7263j;

    /* renamed from: k, reason: collision with root package name */
    final /* synthetic */ zzgk f7264k;

    vf(zzgk zzgkVar, zzge zzgeVar, WebView webView, boolean z8) {
        this.f7264k = zzgkVar;
        this.f7261h = zzgeVar;
        this.f7262i = webView;
        this.f7263j = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7262i.getSettings().getJavaScriptEnabled()) {
            try {
                this.f7262i.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.f7260g);
            } catch (Throwable unused) {
                this.f7260g.onReceiveValue("");
            }
        }
    }
}
