package io.flutter.plugins.webviewflutter;

import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
class b implements k.b {
    b() {
    }

    @Override // io.flutter.plugins.webviewflutter.k.b
    public void a(String str, String str2) {
        CookieManager.getInstance().setCookie(str, str2);
    }

    @Override // io.flutter.plugins.webviewflutter.k.b
    public void b(final k.n<Boolean> nVar) {
        CookieManager cookieManager = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT >= 21) {
            nVar.getClass();
            cookieManager.removeAllCookies(new ValueCallback() { // from class: io.flutter.plugins.webviewflutter.a
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    nVar.a((Boolean) obj);
                }
            });
        } else {
            boolean zHasCookies = cookieManager.hasCookies();
            if (zHasCookies) {
                cookieManager.removeAllCookie();
            }
            nVar.a(Boolean.valueOf(zHasCookies));
        }
    }
}
