package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.DownloadManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import com.google.android.gms.ads.internal.zzbv;
import java.io.InputStream;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

@TargetApi(8)
@zzadh
/* loaded from: classes.dex */
public class zzakq {
    private zzakq() {
    }

    public static boolean o(zzaqw zzaqwVar) {
        if (zzaqwVar == null) {
            return false;
        }
        zzaqwVar.onPause();
        return true;
    }

    public static boolean p(zzaqw zzaqwVar) {
        if (zzaqwVar == null) {
            return false;
        }
        zzaqwVar.onResume();
        return true;
    }

    public static boolean u() {
        int iMyUid = Process.myUid();
        return iMyUid == 0 || iMyUid == 1000;
    }

    public String a(Context context) {
        return "";
    }

    public boolean b(View view) {
        return (view.getWindowToken() == null && view.getWindowVisibility() == 8) ? false : true;
    }

    public void c(View view, Drawable drawable) {
        view.setBackgroundDrawable(drawable);
    }

    public Drawable d(Context context, Bitmap bitmap, boolean z8, float f8) {
        return new BitmapDrawable(context.getResources(), bitmap);
    }

    public WebResourceResponse e(String str, String str2, int i8, String str3, Map<String, String> map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, inputStream);
    }

    public zzaqx f(zzaqw zzaqwVar, boolean z8) {
        return new zzaqx(zzaqwVar, z8);
    }

    public String g(SslError sslError) {
        return "";
    }

    public void h(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
    }

    public boolean i(DownloadManager.Request request) {
        return false;
    }

    public boolean j(Context context, WebSettings webSettings) {
        return false;
    }

    public boolean k(Window window) {
        return false;
    }

    public void l(Context context) {
    }

    public CookieManager m(Context context) {
        if (u()) {
            return null;
        }
        try {
            CookieSyncManager.createInstance(context);
            return CookieManager.getInstance();
        } catch (Throwable th) {
            zzane.d("Failed to obtain CookieManager.", th);
            zzbv.j().g(th, "ApiLevelUtil.getCookieManager");
            return null;
        }
    }

    public Set<String> n(Uri uri) {
        String encodedQuery;
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i8 = 0;
            do {
                int iIndexOf = encodedQuery.indexOf(38, i8);
                if (iIndexOf == -1) {
                    iIndexOf = encodedQuery.length();
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i8);
                if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                    iIndexOf2 = iIndexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i8, iIndexOf2)));
                i8 = iIndexOf + 1;
            } while (i8 < encodedQuery.length());
            return Collections.unmodifiableSet(linkedHashSet);
        }
        return Collections.emptySet();
    }

    public int q() {
        return 0;
    }

    public int r() {
        return 1;
    }

    public int s() {
        return 5;
    }

    public ViewGroup.LayoutParams t() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    public int v() {
        return 0;
    }

    public boolean w(View view) {
        return false;
    }

    public boolean x(View view) {
        return false;
    }
}
