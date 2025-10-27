package com.google.android.gms.internal.ads;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import com.google.android.gms.ads.internal.zzbv;
import java.io.InputStream;
import java.util.Map;

@TargetApi(21)
/* loaded from: classes.dex */
public final class zzala extends zzakz {
    @Override // com.google.android.gms.internal.ads.zzakq
    public final WebResourceResponse e(String str, String str2, int i8, String str3, Map<String, String> map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, i8, str3, map, inputStream);
    }

    @Override // com.google.android.gms.internal.ads.zzakt, com.google.android.gms.internal.ads.zzakq
    public final zzaqx f(zzaqw zzaqwVar, boolean z8) {
        return new zzarv(zzaqwVar, z8);
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final CookieManager m(Context context) {
        if (zzakq.u()) {
            return null;
        }
        try {
            return CookieManager.getInstance();
        } catch (Throwable th) {
            zzane.d("Failed to obtain CookieManager.", th);
            zzbv.j().g(th, "ApiLevelUtil.getCookieManager");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzakv, com.google.android.gms.internal.ads.zzakq
    public final int v() {
        return R.style.Theme.Material.Dialog.Alert;
    }
}
