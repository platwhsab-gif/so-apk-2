package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@zzadh
/* loaded from: classes.dex */
public class zzass extends WebView implements zzasx, zzasz, zzata, zzatb {

    /* renamed from: g, reason: collision with root package name */
    private final List<zzasx> f8349g;

    /* renamed from: h, reason: collision with root package name */
    private final List<zzatb> f8350h;

    /* renamed from: i, reason: collision with root package name */
    private final List<zzasz> f8351i;

    /* renamed from: j, reason: collision with root package name */
    private final List<zzata> f8352j;

    /* renamed from: k, reason: collision with root package name */
    private final zzash f8353k;

    /* renamed from: l, reason: collision with root package name */
    protected final WebViewClient f8354l;

    public zzass(zzash zzashVar) {
        super(zzashVar);
        this.f8349g = new CopyOnWriteArrayList();
        this.f8350h = new CopyOnWriteArrayList();
        this.f8351i = new CopyOnWriteArrayList();
        this.f8352j = new CopyOnWriteArrayList();
        this.f8353k = zzashVar;
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        zzbv.h().j(getContext(), settings);
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        try {
            getSettings().setJavaScriptEnabled(true);
        } catch (NullPointerException e8) {
            zzane.d("Unable to enable Javascript.", e8);
        }
        setLayerType(1, null);
        w6 w6Var = new w6(this, this, this, this);
        this.f8354l = w6Var;
        super.setWebViewClient(w6Var);
    }

    public void a(String str) {
        y6.a(this, str);
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.addJavascriptInterface(obj, str);
        } else {
            zzakb.l("Ignore addJavascriptInterface due to low Android version.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzatb
    public final WebResourceResponse e(zzasu zzasuVar) {
        Iterator<zzatb> it = this.f8350h.iterator();
        while (it.hasNext()) {
            WebResourceResponse webResourceResponseE = it.next().e(zzasuVar);
            if (webResourceResponseE != null) {
                return webResourceResponseE;
            }
        }
        return null;
    }

    public final void j(zzasx zzasxVar) {
        this.f8349g.add(zzasxVar);
    }

    public final void k(zzasz zzaszVar) {
        this.f8351i.add(zzaszVar);
    }

    public final void l(zzata zzataVar) {
        this.f8352j.add(zzataVar);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e8) {
            zzbv.j().g(e8, "CoreWebView.loadUrl");
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public void m(zzasu zzasuVar) {
        Iterator<zzata> it = this.f8352j.iterator();
        while (it.hasNext()) {
            it.next().m(zzasuVar);
        }
    }

    public final void p(zzatb zzatbVar) {
        this.f8350h.add(zzatbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzasz
    public final void r(zzasu zzasuVar) {
        Iterator<zzasz> it = this.f8351i.iterator();
        while (it.hasNext()) {
            it.next().r(zzasuVar);
        }
    }

    protected final zzash s() {
        return this.f8353k;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
    }

    @Override // com.google.android.gms.internal.ads.zzasx
    public final boolean x(zzasu zzasuVar) {
        Iterator<zzasx> it = this.f8349g.iterator();
        while (it.hasNext()) {
            if (it.next().x(zzasuVar)) {
                return true;
            }
        }
        return false;
    }
}
