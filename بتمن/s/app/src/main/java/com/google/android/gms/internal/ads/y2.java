package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.WebSettings;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class y2 implements Callable<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Context f7368a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ WebSettings f7369b;

    y2(zzakt zzaktVar, Context context, WebSettings webSettings) {
        this.f7368a = context;
        this.f7369b = webSettings;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Boolean call() throws Exception {
        if (this.f7368a.getCacheDir() != null) {
            this.f7369b.setAppCachePath(this.f7368a.getCacheDir().getAbsolutePath());
            this.f7369b.setAppCacheMaxSize(0L);
            this.f7369b.setAppCacheEnabled(true);
        }
        this.f7369b.setDatabasePath(this.f7368a.getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath());
        this.f7369b.setDatabaseEnabled(true);
        this.f7369b.setDomStorageEnabled(true);
        this.f7369b.setDisplayZoomControls(false);
        this.f7369b.setBuiltInZoomControls(true);
        this.f7369b.setSupportZoom(true);
        this.f7369b.setAllowContentAccess(false);
        return Boolean.TRUE;
    }
}
