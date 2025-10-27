package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.webkit.WebView;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
final class y6 {

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private static Boolean f7375a;

    private y6() {
    }

    @TargetApi(19)
    static void a(WebView webView, String str) {
        if (PlatformVersion.g() && b(webView)) {
            webView.evaluateJavascript(str, null);
        } else {
            String strValueOf = String.valueOf(str);
            webView.loadUrl(strValueOf.length() != 0 ? "javascript:".concat(strValueOf) : new String("javascript:"));
        }
    }

    @TargetApi(19)
    private static boolean b(WebView webView) {
        boolean zBooleanValue;
        synchronized (y6.class) {
            if (f7375a == null) {
                try {
                    webView.evaluateJavascript("(function(){})()", null);
                    f7375a = Boolean.TRUE;
                } catch (IllegalStateException unused) {
                    f7375a = Boolean.FALSE;
                }
                zBooleanValue = f7375a.booleanValue();
            } else {
                zBooleanValue = f7375a.booleanValue();
            }
        }
        return zBooleanValue;
    }
}
