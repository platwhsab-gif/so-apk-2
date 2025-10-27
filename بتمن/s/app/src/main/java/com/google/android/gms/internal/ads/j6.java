package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.zzbo;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzhu;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
final class j6 extends WebView implements ViewTreeObserver.OnGlobalLayoutListener, DownloadListener, zzaqw {
    private boolean A;
    private String B;
    private zzarl C;
    private boolean D;
    private boolean E;
    private zzox F;
    private int G;
    private int H;
    private zznv I;
    private zznv J;
    private zznv K;
    private zznw L;
    private WeakReference<View.OnClickListener> M;
    private com.google.android.gms.ads.internal.overlay.zzd N;
    private boolean O;
    private zzamt P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private Map<String, zzaqh> U;
    private final WindowManager V;
    private final zzhs W;

    /* renamed from: g, reason: collision with root package name */
    private final zzash f6759g;

    /* renamed from: h, reason: collision with root package name */
    private final zzci f6760h;

    /* renamed from: i, reason: collision with root package name */
    private final zzang f6761i;

    /* renamed from: j, reason: collision with root package name */
    private final zzbo f6762j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzw f6763k;

    /* renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f6764l;

    /* renamed from: m, reason: collision with root package name */
    private final float f6765m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6766n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6767o;

    /* renamed from: p, reason: collision with root package name */
    private zzaqx f6768p;

    /* renamed from: q, reason: collision with root package name */
    private com.google.android.gms.ads.internal.overlay.zzd f6769q;

    /* renamed from: r, reason: collision with root package name */
    private zzasi f6770r;

    /* renamed from: s, reason: collision with root package name */
    private String f6771s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f6772t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f6773u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f6774v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f6775w;

    /* renamed from: x, reason: collision with root package name */
    private Boolean f6776x;

    /* renamed from: y, reason: collision with root package name */
    private int f6777y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f6778z;

    @VisibleForTesting
    private j6(zzash zzashVar, zzasi zzasiVar, String str, boolean z8, boolean z9, zzci zzciVar, zzang zzangVar, zznx zznxVar, zzbo zzboVar, com.google.android.gms.ads.internal.zzw zzwVar, zzhs zzhsVar) {
        super(zzashVar);
        this.f6766n = false;
        this.f6767o = false;
        this.f6778z = true;
        this.A = false;
        this.B = "";
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.f6759g = zzashVar;
        this.f6770r = zzasiVar;
        this.f6771s = str;
        this.f6774v = z8;
        this.f6777y = -1;
        this.f6760h = zzciVar;
        this.f6761i = zzangVar;
        this.f6762j = zzboVar;
        this.f6763k = zzwVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.V = windowManager;
        zzbv.f();
        DisplayMetrics displayMetricsB = zzakk.b(windowManager);
        this.f6764l = displayMetricsB;
        this.f6765m = displayMetricsB.density;
        this.W = zzhsVar;
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e8) {
            zzane.d("Unable to enable Javascript.", e8);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        zzbv.f().l(zzashVar, zzangVar.f8152g, settings);
        zzbv.h().j(getContext(), settings);
        setDownloadListener(this);
        E();
        if (PlatformVersion.e()) {
            addJavascriptInterface(zzaro.a(this), "googleAdsJsInterface");
        }
        if (PlatformVersion.a()) {
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        }
        this.P = new zzamt(this.f6759g.a(), this, this, null);
        J();
        zznw zznwVar = new zznw(new zznx(true, "make_wv", this.f6771s));
        this.L = zznwVar;
        zznwVar.c().d(zznxVar);
        zznv zznvVarB = zznq.b(this.L.c());
        this.J = zznvVarB;
        this.L.a("native:view_create", zznvVarB);
        this.K = null;
        this.I = null;
        zzbv.h().l(zzashVar);
        zzbv.j().w();
    }

    private final synchronized void B() {
        Boolean boolR = zzbv.j().r();
        this.f6776x = boolR;
        if (boolR == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                k(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                k(Boolean.FALSE);
            }
        }
    }

    private final void D() {
        zznq.a(this.L.c(), this.J, "aeh2");
    }

    private final synchronized void E() {
        if (!this.f6774v && !this.f6770r.f()) {
            if (Build.VERSION.SDK_INT < 18) {
                zzane.f("Disabling hardware acceleration on an AdView.");
                G();
                return;
            } else {
                zzane.f("Enabling hardware acceleration on an AdView.");
                H();
                return;
            }
        }
        zzane.f("Enabling hardware acceleration on an overlay.");
        H();
    }

    private final synchronized void G() {
        if (!this.f6775w) {
            zzbv.h().x(this);
        }
        this.f6775w = true;
    }

    private final synchronized void H() {
        if (this.f6775w) {
            zzbv.h().w(this);
        }
        this.f6775w = false;
    }

    private final synchronized void I() {
        this.U = null;
    }

    private final void J() {
        zznx zznxVarC;
        zznw zznwVar = this.L;
        if (zznwVar == null || (zznxVarC = zznwVar.c()) == null || zzbv.j().q() == null) {
            return;
        }
        zzbv.j().q().d(zznxVarC);
    }

    @VisibleForTesting
    private final void k(Boolean bool) {
        synchronized (this) {
            this.f6776x = bool;
        }
        zzbv.j().f(bool);
    }

    @TargetApi(19)
    private final synchronized void l(String str, ValueCallback<String> valueCallback) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            evaluateJavascript(str, null);
        }
    }

    private final void m(boolean z8) {
        HashMap map = new HashMap();
        map.put("isVisible", z8 ? "1" : "0");
        d("onAdVisibilityChanged", map);
    }

    static j6 p(Context context, zzasi zzasiVar, String str, boolean z8, boolean z9, zzci zzciVar, zzang zzangVar, zznx zznxVar, zzbo zzboVar, com.google.android.gms.ads.internal.zzw zzwVar, zzhs zzhsVar) {
        return new j6(new zzash(context), zzasiVar, str, z8, z9, zzciVar, zzangVar, zznxVar, zzboVar, zzwVar, zzhsVar);
    }

    private final synchronized void s(String str) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            loadUrl(str);
        }
    }

    private final synchronized void u(String str) {
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError | UnsatisfiedLinkError e8) {
            zzbv.j().g(e8, "AdWebViewImpl.loadUrlUnsafe");
            zzane.e("Could not call loadUrl. ", e8);
        }
    }

    private final void v(String str) {
        if (!PlatformVersion.g()) {
            String strValueOf = String.valueOf(str);
            s(strValueOf.length() != 0 ? "javascript:".concat(strValueOf) : new String("javascript:"));
            return;
        }
        if (w() == null) {
            B();
        }
        if (w().booleanValue()) {
            l(str, null);
        } else {
            String strValueOf2 = String.valueOf(str);
            s(strValueOf2.length() != 0 ? "javascript:".concat(strValueOf2) : new String("javascript:"));
        }
    }

    @VisibleForTesting
    private final synchronized Boolean w() {
        return this.f6776x;
    }

    private final synchronized void x() {
        if (!this.O) {
            this.O = true;
            zzbv.j().x();
        }
    }

    private final boolean z() {
        int i8;
        int iK;
        if (!this.f6768p.E() && !this.f6768p.H()) {
            return false;
        }
        zzkb.b();
        DisplayMetrics displayMetrics = this.f6764l;
        int iK2 = zzamu.k(displayMetrics, displayMetrics.widthPixels);
        zzkb.b();
        DisplayMetrics displayMetrics2 = this.f6764l;
        int iK3 = zzamu.k(displayMetrics2, displayMetrics2.heightPixels);
        Activity activityA = this.f6759g.a();
        if (activityA == null || activityA.getWindow() == null) {
            i8 = iK2;
            iK = iK3;
        } else {
            zzbv.f();
            int[] iArrZ = zzakk.Z(activityA);
            zzkb.b();
            int iK4 = zzamu.k(this.f6764l, iArrZ[0]);
            zzkb.b();
            iK = zzamu.k(this.f6764l, iArrZ[1]);
            i8 = iK4;
        }
        int i9 = this.R;
        if (i9 == iK2 && this.Q == iK3 && this.S == i8 && this.T == iK) {
            return false;
        }
        boolean z8 = (i9 == iK2 && this.Q == iK3) ? false : true;
        this.R = iK2;
        this.Q = iK3;
        this.S = i8;
        this.T = iK;
        new zzaal(this).a(iK2, iK3, i8, iK, this.f6764l.density, this.V.getDefaultDisplay().getRotation());
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final int A0() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final void B0() {
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = k1();
        if (zzdVarK1 != null) {
            zzdVarK1.v7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void B5(com.google.android.gms.ads.internal.overlay.zzd zzdVar) {
        this.f6769q = zzdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzarr
    public final Activity C() {
        return this.f6759g.a();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized com.google.android.gms.ads.internal.overlay.zzd G6() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void H5(zzox zzoxVar) {
        this.F = zzoxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzary
    public final synchronized zzasi I0() {
        return this.f6770r;
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final synchronized void I3() {
        this.A = false;
        zzbo zzboVar = this.f6762j;
        if (zzboVar != null) {
            zzboVar.I3();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void J1() {
        zzakb.l("Destroying WebView!");
        x();
        zzakk.f8052h.post(new l6(this));
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void K5(int i8) {
        if (i8 == 0) {
            zznq.a(this.L.c(), this.J, "aebb2");
        }
        D();
        if (this.L.c() != null) {
            this.L.c().f("close_type", String.valueOf(i8));
        }
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i8));
        map.put("version", this.f6761i.f8152g);
        d("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void N1() {
        D();
        HashMap map = new HashMap(1);
        map.put("version", this.f6761i.f8152g);
        d("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void O(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        zzaqx zzaqxVar = this.f6768p;
        if (zzaqxVar != null) {
            zzaqxVar.y(str, zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void P(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("'");
        sb.append(",");
        sb.append(string);
        sb.append(");");
        String strValueOf = String.valueOf(sb.toString());
        zzane.f(strValueOf.length() != 0 ? "Dispatching AFMA event: ".concat(strValueOf) : new String("Dispatching AFMA event: "));
        v(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Q1(String str, Predicate<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> predicate) {
        zzaqx zzaqxVar = this.f6768p;
        if (zzaqxVar != null) {
            zzaqxVar.o(str, predicate);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void R3(boolean z8) {
        com.google.android.gms.ads.internal.overlay.zzd zzdVar;
        int i8 = this.G + (z8 ? 1 : -1);
        this.G = i8;
        if (i8 <= 0 && (zzdVar = this.f6769q) != null) {
            zzdVar.w7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void S1() {
        if (this.I == null) {
            zznq.a(this.L.c(), this.J, "aes2");
            zznv zznvVarB = zznq.b(this.L.c());
            this.I = zznvVarB;
            this.L.a("native:view_show", zznvVarB);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f6761i.f8152g);
        d("onshow", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void S4(com.google.android.gms.ads.internal.overlay.zzd zzdVar) {
        this.N = zzdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        zzaqx zzaqxVar = this.f6768p;
        if (zzaqxVar != null) {
            zzaqxVar.n(str, zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void T4() {
        this.P.e();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void U3() {
        if (this.K == null) {
            zznv zznvVarB = zznq.b(this.L.c());
            this.K = zznvVarB;
            this.L.a("native:view_load", zznvVarB);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean U6() {
        return this.f6778z;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzasa
    public final zzang Z() {
        return this.f6761i;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void Z2(boolean z8) {
        this.f6778z = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Z6() {
        HashMap map = new HashMap(3);
        map.put("app_muted", String.valueOf(zzbv.E().e()));
        map.put("app_volume", String.valueOf(zzbv.E().d()));
        map.put("device_volume", String.valueOf(zzalb.c(getContext())));
        d("volume", map);
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void a(String str) {
        v(str);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void a1(zzasi zzasiVar) {
        this.f6770r = zzasiVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzft
    public final void b(zzfs zzfsVar) {
        boolean z8;
        synchronized (this) {
            z8 = zzfsVar.f9049m;
            this.D = z8;
        }
        m(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final zznw c0() {
        return this.L;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void d(String str, Map<String, ?> map) {
        try {
            P(str, zzbv.f().g0(map));
        } catch (JSONException unused) {
            zzane.i("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized zzox d3() {
        return this.F;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final synchronized void destroy() {
        J();
        this.P.f();
        com.google.android.gms.ads.internal.overlay.zzd zzdVar = this.f6769q;
        if (zzdVar != null) {
            zzdVar.n7();
            this.f6769q.onDestroy();
            this.f6769q = null;
        }
        this.f6768p.a();
        if (this.f6773u) {
            return;
        }
        zzbv.A();
        zzaqg.c(this);
        I();
        this.f6773u = true;
        zzakb.l("Initiating WebView self destruct sequence in 3...");
        zzakb.l("Loading blank page in WebView, 2...");
        u("about:blank");
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public final synchronized void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!q5()) {
            super.evaluateJavascript(str, valueCallback);
            return;
        }
        zzane.k("#004 The webview is destroyed. Ignoring action.");
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void f(com.google.android.gms.ads.internal.overlay.zzc zzcVar) {
        this.f6768p.e(zzcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final WebViewClient f5() {
        return this.f6768p;
    }

    protected final void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (!this.f6773u) {
                    this.f6768p.a();
                    zzbv.A();
                    zzaqg.c(this);
                    I();
                    x();
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void g(boolean z8, int i8) {
        this.f6768p.q(z8, i8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzars
    public final synchronized boolean g0() {
        return this.f6774v;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final View.OnClickListener getOnClickListener() {
        return this.M.get();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized int getRequestedOrientation() {
        return this.f6777y;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzasb
    public final View getView() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final WebView getWebView() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void h(boolean z8, int i8, String str) {
        this.f6768p.r(z8, i8, str);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void h1() {
        zzakb.l("Cannot add text view to inner AdWebView");
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized String h5() {
        return this.f6771s;
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void i(boolean z8, int i8, String str, String str2) {
        this.f6768p.t(z8, i8, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void j5(Context context) {
        this.f6759g.setBaseContext(context);
        this.P.c(this.f6759g.a());
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzarz
    public final zzci k0() {
        return this.f6760h;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized com.google.android.gms.ads.internal.overlay.zzd k1() {
        return this.f6769q;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void l1(boolean z8) {
        com.google.android.gms.ads.internal.overlay.zzd zzdVar = this.f6769q;
        if (zzdVar != null) {
            zzdVar.p7(this.f6768p.E(), z8);
        } else {
            this.f6772t = z8;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean l4() {
        return this.f6772t;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void l5(String str, String str2, String str3) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        if (((Boolean) zzkb.g().c(zznk.f9444a1)).booleanValue()) {
            str2 = zzarx.a(str2, zzarx.b());
        }
        super.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", str3);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final synchronized void loadData(String str, String str2, String str3) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final synchronized void loadUrl(String str) {
        if (q5()) {
            zzane.i("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e8) {
            zzbv.j().g(e8, "AdWebViewImpl.loadUrl");
            zzane.e("Could not call loadUrl. ", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void o2() {
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected final synchronized void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!q5()) {
            this.P.a();
        }
        boolean z8 = this.D;
        zzaqx zzaqxVar = this.f6768p;
        if (zzaqxVar != null && zzaqxVar.H()) {
            if (!this.E) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListenerI = this.f6768p.I();
                if (onGlobalLayoutListenerI != null) {
                    zzbv.B();
                    zzaor.a(this, onGlobalLayoutListenerI);
                }
                ViewTreeObserver.OnScrollChangedListener onScrollChangedListenerJ = this.f6768p.J();
                if (onScrollChangedListenerJ != null) {
                    zzbv.B();
                    zzaor.b(this, onScrollChangedListenerJ);
                }
                this.E = true;
            }
            z();
            z8 = true;
        }
        m(z8);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        zzaqx zzaqxVar;
        synchronized (this) {
            if (!q5()) {
                this.P.b();
            }
            super.onDetachedFromWindow();
            if (this.E && (zzaqxVar = this.f6768p) != null && zzaqxVar.H() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListenerI = this.f6768p.I();
                if (onGlobalLayoutListenerI != null) {
                    zzbv.h().h(getViewTreeObserver(), onGlobalLayoutListenerI);
                }
                ViewTreeObserver.OnScrollChangedListener onScrollChangedListenerJ = this.f6768p.J();
                if (onScrollChangedListenerJ != null) {
                    getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListenerJ);
                }
                this.E = false;
            }
        }
        m(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j8) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            zzbv.f();
            zzakk.j(getContext(), intent);
        } catch (ActivityNotFoundException unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length());
            sb.append("Couldn't find an Activity to view url/mimetype: ");
            sb.append(str);
            sb.append(" / ");
            sb.append(str4);
            zzane.f(sb.toString());
        }
    }

    @Override // android.webkit.WebView, android.view.View
    @TargetApi(21)
    protected final void onDraw(Canvas canvas) {
        if (q5()) {
            return;
        }
        if (Build.VERSION.SDK_INT == 21 && canvas.isHardwareAccelerated() && !isAttachedToWindow()) {
            return;
        }
        super.onDraw(canvas);
        zzaqx zzaqxVar = this.f6768p;
        if (zzaqxVar == null || zzaqxVar.M() == null) {
            return;
        }
        this.f6768p.M().a();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (((Boolean) zzkb.g().c(zznk.X0)).booleanValue()) {
            float axisValue = motionEvent.getAxisValue(9);
            float axisValue2 = motionEvent.getAxisValue(10);
            if (motionEvent.getActionMasked() == 8) {
                if (axisValue > 0.0f && !canScrollVertically(-1)) {
                    return false;
                }
                if (axisValue < 0.0f && !canScrollVertically(1)) {
                    return false;
                }
                if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                    return false;
                }
                if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                    return false;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z8 = z();
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = k1();
        if (zzdVarK1 == null || !z8) {
            return;
        }
        zzdVarK1.u7();
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected final synchronized void onMeasure(int i8, int i9) {
        if (q5()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.f6774v && !this.f6770r.g()) {
            if (this.f6770r.h()) {
                zzarl zzarlVarR0 = r0();
                float fU1 = zzarlVarR0 != null ? zzarlVarR0.u1() : 0.0f;
                if (fU1 == 0.0f) {
                    super.onMeasure(i8, i9);
                    return;
                }
                int size = View.MeasureSpec.getSize(i8);
                int size2 = View.MeasureSpec.getSize(i9);
                int i10 = (int) (size2 * fU1);
                int i11 = (int) (size / fU1);
                if (size2 == 0 && i11 != 0) {
                    i10 = (int) (i11 * fU1);
                    size2 = i11;
                } else if (size == 0 && i10 != 0) {
                    i11 = (int) (i10 / fU1);
                    size = i10;
                }
                setMeasuredDimension(Math.min(i10, size), Math.min(i11, size2));
                return;
            }
            if (this.f6770r.a()) {
                if (!((Boolean) zzkb.g().c(zznk.f9488h3)).booleanValue() && PlatformVersion.e()) {
                    T("/contentHeight", new k6(this));
                    v("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                    float f8 = this.f6764l.density;
                    int size3 = View.MeasureSpec.getSize(i8);
                    int i12 = this.H;
                    setMeasuredDimension(size3, i12 != -1 ? (int) (i12 * f8) : View.MeasureSpec.getSize(i9));
                    return;
                }
                super.onMeasure(i8, i9);
                return;
            }
            if (this.f6770r.f()) {
                DisplayMetrics displayMetrics = this.f6764l;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i8);
            int size4 = View.MeasureSpec.getSize(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int size5 = View.MeasureSpec.getSize(i9);
            int i13 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i14 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            zzasi zzasiVar = this.f6770r;
            boolean z8 = zzasiVar.f8329c > i13 || zzasiVar.f8328b > i14;
            if (((Boolean) zzkb.g().c(zznk.E4)).booleanValue()) {
                zzasi zzasiVar2 = this.f6770r;
                float f9 = zzasiVar2.f8329c;
                float f10 = this.f6765m;
                boolean z9 = f9 / f10 <= ((float) i13) / f10 && ((float) zzasiVar2.f8328b) / f10 <= ((float) i14) / f10;
                if (z8) {
                    z8 = z9;
                }
            }
            if (z8) {
                float f11 = this.f6770r.f8329c;
                float f12 = this.f6765m;
                StringBuilder sb = new StringBuilder(103);
                sb.append("Not enough space to show ad. Needs ");
                sb.append((int) (f11 / f12));
                sb.append("x");
                sb.append((int) (r2.f8328b / f12));
                sb.append(" dp, but only has ");
                sb.append((int) (size4 / f12));
                sb.append("x");
                sb.append((int) (size5 / f12));
                sb.append(" dp.");
                zzane.i(sb.toString());
                if (getVisibility() != 8) {
                    setVisibility(4);
                }
                setMeasuredDimension(0, 0);
                if (!this.f6766n) {
                    this.W.b(zzhu.zza.zzb.BANNER_SIZE_INVALID);
                    this.f6766n = true;
                    return;
                }
            } else {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.f6767o) {
                    this.W.b(zzhu.zza.zzb.BANNER_SIZE_VALID);
                    this.f6767o = true;
                }
                zzasi zzasiVar3 = this.f6770r;
                setMeasuredDimension(zzasiVar3.f8329c, zzasiVar3.f8328b);
            }
            return;
        }
        super.onMeasure(i8, i9);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void onPause() {
        if (q5()) {
            return;
        }
        try {
            if (PlatformVersion.a()) {
                super.onPause();
            }
        } catch (Exception e8) {
            zzane.d("Could not pause webview.", e8);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void onResume() {
        if (q5()) {
            return;
        }
        try {
            if (PlatformVersion.a()) {
                super.onResume();
            }
        } catch (Exception e8) {
            zzane.d("Could not resume webview.", e8);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f6768p.H()) {
            synchronized (this) {
                zzox zzoxVar = this.F;
                if (zzoxVar != null) {
                    zzoxVar.b(motionEvent);
                }
            }
        } else {
            zzci zzciVar = this.f6760h;
            if (zzciVar != null) {
                zzciVar.d(motionEvent);
            }
        }
        if (q5()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean p6() {
        return this.A;
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void q(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(string).length());
        sb.append(str);
        sb.append("(");
        sb.append(string);
        sb.append(");");
        v(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean q5() {
        return this.f6773u;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final synchronized zzarl r0() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final Context r2() {
        return this.f6759g.b();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void r5(String str) {
        if (str == null) {
            str = "";
        }
        try {
            this.B = str;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final synchronized void s4() {
        this.A = true;
        zzbo zzboVar = this.f6762j;
        if (zzboVar != null) {
            zzboVar.s4();
        }
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzaqw
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.M = new WeakReference<>(onClickListener);
        super.setOnClickListener(onClickListener);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void setRequestedOrientation(int i8) {
        this.f6777y = i8;
        com.google.android.gms.ads.internal.overlay.zzd zzdVar = this.f6769q;
        if (zzdVar != null) {
            zzdVar.setRequestedOrientation(i8);
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof zzaqx) {
            this.f6768p = (zzaqx) webViewClient;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void stopLoading() {
        if (q5()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e8) {
            zzane.d("Could not stop loading webview.", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final synchronized void t0(zzarl zzarlVar) {
        if (this.C != null) {
            zzane.a("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.C = zzarlVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void t5(boolean z8) {
        boolean z9 = z8 != this.f6774v;
        this.f6774v = z8;
        E();
        if (z9) {
            new zzaal(this).e(z8 ? "expanded" : "default");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final com.google.android.gms.ads.internal.zzw u0() {
        return this.f6763k;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final zznv v0() {
        return this.J;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final void w0(boolean z8) {
        this.f6768p.x(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final zzapn x0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final synchronized String y0() {
        return this.B;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final /* synthetic */ zzasc y4() {
        return this.f6768p;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final int z0() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean z5() {
        return this.G > 0;
    }
}
