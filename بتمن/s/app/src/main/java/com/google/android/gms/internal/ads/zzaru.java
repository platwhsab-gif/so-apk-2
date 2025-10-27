package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.zzbv;
import java.io.File;
import java.util.Collections;
import java.util.Map;

@TargetApi(11)
@zzadh
/* loaded from: classes.dex */
public class zzaru extends zzaqx {
    public zzaru(zzaqw zzaqwVar, boolean z8) {
        super(zzaqwVar, z8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final WebResourceResponse O(WebView webView, String str, Map<String, String> map) {
        if (!(webView instanceof zzaqw)) {
            zzane.i("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzaqw zzaqwVar = (zzaqw) webView;
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            zzaitVar.a(str, map, 1);
        }
        if (!"mraid.js".equalsIgnoreCase(new File(str).getName())) {
            if (map == null) {
                map = Collections.emptyMap();
            }
            return super.A(str, map);
        }
        if (zzaqwVar.y4() != null) {
            zzaqwVar.y4().j();
        }
        String str2 = (String) zzkb.g().c(zzaqwVar.I0().f() ? zznk.f9467e0 : zzaqwVar.g0() ? zznk.f9461d0 : zznk.f9455c0);
        zzbv.f();
        return zzakk.X(zzaqwVar.getContext(), zzaqwVar.Z().f8152g, str2);
    }
}
