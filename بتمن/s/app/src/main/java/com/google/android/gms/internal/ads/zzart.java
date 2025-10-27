package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

@TargetApi(11)
@zzadh
/* loaded from: classes.dex */
public final class zzart extends zzaru {
    public zzart(zzaqw zzaqwVar, boolean z8) {
        super(zzaqwVar, z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqx, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return O(webView, str, null);
    }
}
