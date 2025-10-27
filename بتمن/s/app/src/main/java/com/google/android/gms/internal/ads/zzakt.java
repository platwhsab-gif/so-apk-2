package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.webkit.WebSettings;
import java.util.Set;

@TargetApi(11)
/* loaded from: classes.dex */
public class zzakt extends zzaks {
    @Override // com.google.android.gms.internal.ads.zzakq
    public zzaqx f(zzaqw zzaqwVar, boolean z8) {
        return new zzart(zzaqwVar, z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaks, com.google.android.gms.internal.ads.zzakq
    public final boolean i(DownloadManager.Request request) {
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public boolean j(Context context, WebSettings webSettings) {
        super.j(context, webSettings);
        return ((Boolean) zzaml.a(context, new y2(this, context, webSettings))).booleanValue();
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final boolean k(Window window) {
        window.setFlags(16777216, 16777216);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final Set<String> n(Uri uri) {
        return uri.getQueryParameterNames();
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final boolean w(View view) {
        view.setLayerType(0, null);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakq
    public final boolean x(View view) {
        view.setLayerType(1, null);
        return true;
    }
}
