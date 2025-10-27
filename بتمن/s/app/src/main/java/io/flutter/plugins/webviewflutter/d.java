package io.flutter.plugins.webviewflutter;

import android.webkit.DownloadListener;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class d extends k.d {

    /* renamed from: b, reason: collision with root package name */
    private final i2 f12740b;

    public d(i5.c cVar, i2 i2Var) {
        super(cVar);
        this.f12740b = i2Var;
    }

    private long i(DownloadListener downloadListener) {
        Long lG = this.f12740b.g(downloadListener);
        if (lG != null) {
            return lG.longValue();
        }
        throw new IllegalStateException("Could not find identifier for DownloadListener.");
    }

    public void h(DownloadListener downloadListener, k.d.a<Void> aVar) {
        if (this.f12740b.f(downloadListener)) {
            c(Long.valueOf(i(downloadListener)), aVar);
        } else {
            aVar.a(null);
        }
    }

    public void j(DownloadListener downloadListener, String str, String str2, String str3, String str4, long j8, k.d.a<Void> aVar) {
        g(Long.valueOf(i(downloadListener)), str, str2, str3, str4, Long.valueOf(j8), aVar);
    }
}
