package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.gmsg.zzf;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzt;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
public class zzaqx extends WebViewClient implements zzasc {
    private static final String[] I = {"UNKNOWN", "HOST_LOOKUP", "UNSUPPORTED_AUTH_SCHEME", "AUTHENTICATION", "PROXY_AUTHENTICATION", "CONNECT", "IO", "TIMEOUT", "REDIRECT_LOOP", "UNSUPPORTED_SCHEME", "FAILED_SSL_HANDSHAKE", "BAD_URL", "FILE", "FILE_NOT_FOUND", "TOO_MANY_REQUESTS"};
    private static final String[] J = {"NOT_YET_VALID", "EXPIRED", "ID_MISMATCH", "UNTRUSTED", "DATE_INVALID", "INVALID"};
    private zzaab A;
    private zzaam B;
    private zzasg C;
    protected zzait D;
    private boolean E;
    private boolean F;
    private int G;
    private View.OnAttachStateChangeListener H;

    /* renamed from: g, reason: collision with root package name */
    private zzaqw f8282g;

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<String, List<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>>> f8283h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f8284i;

    /* renamed from: j, reason: collision with root package name */
    private zzjd f8285j;

    /* renamed from: k, reason: collision with root package name */
    private com.google.android.gms.ads.internal.overlay.zzn f8286k;

    /* renamed from: l, reason: collision with root package name */
    private zzasd f8287l;

    /* renamed from: m, reason: collision with root package name */
    private zzase f8288m;

    /* renamed from: n, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzb f8289n;

    /* renamed from: o, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzd f8290o;

    /* renamed from: p, reason: collision with root package name */
    private zzasf f8291p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f8292q;

    /* renamed from: r, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzz f8293r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f8294s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8295t;

    /* renamed from: u, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f8296u;

    /* renamed from: v, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f8297v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8298w;

    /* renamed from: x, reason: collision with root package name */
    private zzt f8299x;

    /* renamed from: y, reason: collision with root package name */
    private final zzaak f8300y;

    /* renamed from: z, reason: collision with root package name */
    private com.google.android.gms.ads.internal.zzx f8301z;

    public zzaqx(zzaqw zzaqwVar, boolean z8) {
        this(zzaqwVar, z8, new zzaak(zzaqwVar, zzaqwVar.r2(), new zzmw(zzaqwVar.getContext())), null);
    }

    @VisibleForTesting
    private zzaqx(zzaqw zzaqwVar, boolean z8, zzaak zzaakVar, zzaab zzaabVar) {
        this.f8283h = new HashMap<>();
        this.f8284i = new Object();
        this.f8292q = false;
        this.f8282g = zzaqwVar;
        this.f8294s = z8;
        this.f8300y = zzaakVar;
        this.A = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void C(android.content.Context r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r0 = com.google.android.gms.internal.ads.zznk.Y1
            com.google.android.gms.internal.ads.zzni r1 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r0 = r1.c(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L13
            return
        L13:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r0 = "err"
            r5.putString(r0, r9)
            java.lang.String r9 = "code"
            r5.putString(r9, r10)
            boolean r9 = android.text.TextUtils.isEmpty(r11)
            if (r9 != 0) goto L37
            android.net.Uri r9 = android.net.Uri.parse(r11)
            java.lang.String r10 = r9.getHost()
            if (r10 == 0) goto L37
            java.lang.String r9 = r9.getHost()
            goto L39
        L37:
            java.lang.String r9 = ""
        L39:
            java.lang.String r10 = "host"
            r5.putString(r10, r9)
            com.google.android.gms.internal.ads.zzakk r1 = com.google.android.gms.ads.internal.zzbv.f()
            com.google.android.gms.internal.ads.zzaqw r9 = r7.f8282g
            com.google.android.gms.internal.ads.zzang r9 = r9.Z()
            java.lang.String r3 = r9.f8152g
            r6 = 1
            java.lang.String r4 = "gmob-apps"
            r2 = r8
            r1.m(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqx.C(android.content.Context, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d4, code lost:
    
        com.google.android.gms.ads.internal.zzbv.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
    
        return com.google.android.gms.internal.ads.zzakk.L(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.webkit.WebResourceResponse F(java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqx.F(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    private final void G(Uri uri) {
        String path = uri.getPath();
        List<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> list = this.f8283h.get(path);
        if (list == null) {
            String strValueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("No GMSG handler found for GMSG: ");
            sb.append(strValueOf);
            zzakb.l(sb.toString());
            return;
        }
        zzbv.f();
        Map<String, String> mapA0 = zzakk.a0(uri);
        if (zzane.b(2)) {
            String strValueOf2 = String.valueOf(path);
            zzakb.l(strValueOf2.length() != 0 ? "Received GMSG: ".concat(strValueOf2) : new String("Received GMSG: "));
            for (String str : mapA0.keySet()) {
                String str2 = mapA0.get(str);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length());
                sb2.append("  ");
                sb2.append(str);
                sb2.append(": ");
                sb2.append(str2);
                zzakb.l(sb2.toString());
            }
        }
        Iterator<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> it = list.iterator();
        while (it.hasNext()) {
            it.next().zza(this.f8282g, mapA0);
        }
    }

    private final void K() {
        if (this.H == null) {
            return;
        }
        this.f8282g.getView().removeOnAttachStateChangeListener(this.H);
    }

    private final void L() {
        zzasd zzasdVar = this.f8287l;
        if (zzasdVar != null && ((this.E && this.G <= 0) || this.F)) {
            zzasdVar.a(!this.F);
            this.f8287l = null;
        }
        this.f8282g.U3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(View view, zzait zzaitVar, int i8) {
        if (!zzaitVar.d() || i8 <= 0) {
            return;
        }
        zzaitVar.g(view);
        if (zzaitVar.d()) {
            zzakk.f8052h.postDelayed(new d6(this, view, zzaitVar, i8), 100L);
        }
    }

    private final void d(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzaab zzaabVar = this.A;
        boolean zM = zzaabVar != null ? zzaabVar.m() : false;
        zzbv.d();
        com.google.android.gms.ads.internal.overlay.zzl.a(this.f8282g.getContext(), adOverlayInfoParcel, !zM);
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            String str = adOverlayInfoParcel.f5090r;
            if (str == null && (zzcVar = adOverlayInfoParcel.f5079g) != null) {
                str = zzcVar.f5108h;
            }
            zzaitVar.e(str);
        }
    }

    protected final WebResourceResponse A(String str, Map<String, String> map) {
        zzhi zzhiVarD;
        try {
            String strC = zzajb.c(str, this.f8282g.getContext());
            if (!strC.equals(str)) {
                return F(strC, map);
            }
            zzhl zzhlVarR = zzhl.r(str);
            if (zzhlVarR != null && (zzhiVarD = zzbv.l().d(zzhlVarR)) != null && zzhiVarD.r()) {
                return new WebResourceResponse("", "", zzhiVarD.t());
            }
            if (zzamy.a()) {
                if (((Boolean) zzkb.g().c(zznk.N1)).booleanValue()) {
                    return F(str, map);
                }
            }
            return null;
        } catch (Exception | NoClassDefFoundError e8) {
            zzbv.j().g(e8, "AdWebViewClient.interceptRequest");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final zzait B() {
        return this.D;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final com.google.android.gms.ads.internal.zzx D() {
        return this.f8301z;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final boolean E() {
        boolean z8;
        synchronized (this.f8284i) {
            z8 = this.f8294s;
        }
        return z8;
    }

    public final boolean H() {
        boolean z8;
        synchronized (this.f8284i) {
            z8 = this.f8295t;
        }
        return z8;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener I() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        synchronized (this.f8284i) {
            onGlobalLayoutListener = this.f8296u;
        }
        return onGlobalLayoutListener;
    }

    public final ViewTreeObserver.OnScrollChangedListener J() {
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
        synchronized (this.f8284i) {
            onScrollChangedListener = this.f8297v;
        }
        return onScrollChangedListener;
    }

    public final zzasg M() {
        return this.C;
    }

    final /* synthetic */ void N() {
        this.f8282g.T4();
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = this.f8282g.k1();
        if (zzdVarK1 != null) {
            zzdVarK1.r7();
        }
        zzasf zzasfVar = this.f8291p;
        if (zzasfVar != null) {
            zzasfVar.a();
            this.f8291p = null;
        }
    }

    public final void a() {
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            zzaitVar.b();
            this.D = null;
        }
        K();
        synchronized (this.f8284i) {
            this.f8283h.clear();
            this.f8285j = null;
            this.f8286k = null;
            this.f8287l = null;
            this.f8288m = null;
            this.f8289n = null;
            this.f8290o = null;
            this.f8292q = false;
            this.f8294s = false;
            this.f8295t = false;
            this.f8298w = false;
            this.f8299x = null;
            this.f8291p = null;
            zzaab zzaabVar = this.A;
            if (zzaabVar != null) {
                zzaabVar.k(true);
                this.A = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void b(int i8, int i9) {
        zzaab zzaabVar = this.A;
        if (zzaabVar != null) {
            zzaabVar.i(i8, i9);
        }
    }

    public final void e(com.google.android.gms.ads.internal.overlay.zzc zzcVar) {
        boolean zG0 = this.f8282g.g0();
        d(new AdOverlayInfoParcel(zzcVar, (!zG0 || this.f8282g.I0().f()) ? this.f8285j : null, zG0 ? null : this.f8286k, this.f8299x, this.f8282g.Z()));
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void f() {
        this.F = true;
        L();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void g(zzasg zzasgVar) {
        this.C = zzasgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void h(zzjd zzjdVar, com.google.android.gms.ads.internal.gmsg.zzb zzbVar, com.google.android.gms.ads.internal.overlay.zzn zznVar, com.google.android.gms.ads.internal.gmsg.zzd zzdVar, zzt zztVar, boolean z8, com.google.android.gms.ads.internal.gmsg.zzz zzzVar, com.google.android.gms.ads.internal.zzx zzxVar, zzaam zzaamVar, zzait zzaitVar) {
        com.google.android.gms.ads.internal.zzx zzxVar2 = zzxVar == null ? new com.google.android.gms.ads.internal.zzx(this.f8282g.getContext(), zzaitVar, null) : zzxVar;
        this.A = new zzaab(this.f8282g, zzaamVar);
        this.D = zzaitVar;
        if (((Boolean) zzkb.g().c(zznk.f9474f1)).booleanValue()) {
            n("/adMetadata", new com.google.android.gms.ads.internal.gmsg.zza(zzbVar));
        }
        n("/appEvent", new com.google.android.gms.ads.internal.gmsg.zzc(zzdVar));
        n("/backButton", zzf.f5039k);
        n("/refresh", zzf.f5040l);
        n("/canOpenURLs", zzf.f5030b);
        n("/canOpenIntents", zzf.f5031c);
        n("/click", zzf.f5032d);
        n("/close", zzf.f5033e);
        n("/customClose", zzf.f5034f);
        n("/instrument", zzf.f5043o);
        n("/delayPageLoaded", zzf.f5045q);
        n("/delayPageClosed", zzf.f5046r);
        n("/getLocationInfo", zzf.f5047s);
        n("/httpTrack", zzf.f5035g);
        n("/log", zzf.f5036h);
        n("/mraid", new com.google.android.gms.ads.internal.gmsg.zzac(zzxVar2, this.A, zzaamVar));
        n("/mraidLoaded", this.f8300y);
        com.google.android.gms.ads.internal.zzx zzxVar3 = zzxVar2;
        n("/open", new com.google.android.gms.ads.internal.gmsg.zzad(this.f8282g.getContext(), this.f8282g.Z(), this.f8282g.k0(), zztVar, zzjdVar, zzbVar, zzdVar, zznVar, zzxVar2, this.A));
        n("/precache", new zzaql());
        n("/touch", zzf.f5038j);
        n("/video", zzf.f5041m);
        n("/videoMeta", zzf.f5042n);
        if (zzbv.C().v(this.f8282g.getContext())) {
            n("/logScionEvent", new com.google.android.gms.ads.internal.gmsg.zzab(this.f8282g.getContext()));
        }
        if (zzzVar != null) {
            n("/setInterstitialProperties", new com.google.android.gms.ads.internal.gmsg.zzy(zzzVar));
        }
        this.f8285j = zzjdVar;
        this.f8286k = zznVar;
        this.f8289n = zzbVar;
        this.f8290o = zzdVar;
        this.f8299x = zztVar;
        this.f8301z = zzxVar3;
        this.B = zzaamVar;
        this.f8293r = zzzVar;
        this.f8292q = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void i() {
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            WebView webView = this.f8282g.getWebView();
            if (androidx.core.view.v.D(webView)) {
                c(webView, zzaitVar, 10);
                return;
            }
            K();
            this.H = new e6(this, zzaitVar);
            this.f8282g.getView().addOnAttachStateChangeListener(this.H);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void j() {
        synchronized (this.f8284i) {
            this.f8292q = false;
            this.f8294s = true;
            zzaoe.f8157a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.c6

                /* renamed from: g, reason: collision with root package name */
                private final zzaqx f6515g;

                {
                    this.f6515g = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f6515g.N();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void k() {
        this.G--;
        L();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void l(zzasf zzasfVar) {
        this.f8291p = zzasfVar;
    }

    public final void n(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        synchronized (this.f8284i) {
            List<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> copyOnWriteArrayList = this.f8283h.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.f8283h.put(str, copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(zzvVar);
        }
    }

    public final void o(String str, Predicate<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> predicate) {
        synchronized (this.f8284i) {
            List<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> list = this.f8283h.get(str);
            if (list == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar : list) {
                if (predicate.apply(zzvVar)) {
                    arrayList.add(zzvVar);
                }
            }
            list.removeAll(arrayList);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        String strValueOf = String.valueOf(str);
        zzakb.l(strValueOf.length() != 0 ? "Loading resource: ".concat(strValueOf) : new String("Loading resource: "));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            G(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.f8284i) {
            if (this.f8282g.q5()) {
                zzakb.l("Blank page loaded, 1...");
                this.f8282g.J1();
                return;
            }
            this.E = true;
            zzase zzaseVar = this.f8288m;
            if (zzaseVar != null) {
                zzaseVar.a();
                this.f8288m = null;
            }
            L();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceivedError(android.webkit.WebView r4, int r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            if (r5 >= 0) goto Ld
            int r0 = -r5
            int r0 = r0 + (-1)
            java.lang.String[] r1 = com.google.android.gms.internal.ads.zzaqx.I
            int r2 = r1.length
            if (r0 >= r2) goto Ld
            r0 = r1[r0]
            goto L11
        Ld:
            java.lang.String r0 = java.lang.String.valueOf(r5)
        L11:
            com.google.android.gms.internal.ads.zzaqw r1 = r3.f8282g
            android.content.Context r1 = r1.getContext()
            java.lang.String r2 = "http_err"
            r3.C(r1, r2, r0, r7)
            super.onReceivedError(r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqx.onReceivedError(android.webkit.WebView, int, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceivedSslError(android.webkit.WebView r5, android.webkit.SslErrorHandler r6, android.net.http.SslError r7) {
        /*
            r4 = this;
            if (r7 == 0) goto L27
            int r0 = r7.getPrimaryError()
            if (r0 < 0) goto L10
            java.lang.String[] r1 = com.google.android.gms.internal.ads.zzaqx.J
            int r2 = r1.length
            if (r0 >= r2) goto L10
            r0 = r1[r0]
            goto L14
        L10:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L14:
            com.google.android.gms.internal.ads.zzaqw r1 = r4.f8282g
            android.content.Context r1 = r1.getContext()
            com.google.android.gms.internal.ads.zzakq r2 = com.google.android.gms.ads.internal.zzbv.h()
            java.lang.String r2 = r2.g(r7)
            java.lang.String r3 = "ssl_err"
            r4.C(r1, r3, r0, r2)
        L27:
            super.onReceivedSslError(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqx.onReceivedSslError(android.webkit.WebView, android.webkit.SslErrorHandler, android.net.http.SslError):void");
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void p(zzase zzaseVar) {
        this.f8288m = zzaseVar;
    }

    public final void q(boolean z8, int i8) {
        zzjd zzjdVar = (!this.f8282g.g0() || this.f8282g.I0().f()) ? this.f8285j : null;
        com.google.android.gms.ads.internal.overlay.zzn zznVar = this.f8286k;
        zzt zztVar = this.f8299x;
        zzaqw zzaqwVar = this.f8282g;
        d(new AdOverlayInfoParcel(zzjdVar, zznVar, zztVar, zzaqwVar, z8, i8, zzaqwVar.Z()));
    }

    public final void r(boolean z8, int i8, String str) {
        boolean zG0 = this.f8282g.g0();
        zzjd zzjdVar = (!zG0 || this.f8282g.I0().f()) ? this.f8285j : null;
        f6 f6Var = zG0 ? null : new f6(this.f8282g, this.f8286k);
        com.google.android.gms.ads.internal.gmsg.zzb zzbVar = this.f8289n;
        com.google.android.gms.ads.internal.gmsg.zzd zzdVar = this.f8290o;
        zzt zztVar = this.f8299x;
        zzaqw zzaqwVar = this.f8282g;
        d(new AdOverlayInfoParcel(zzjdVar, f6Var, zzbVar, zzdVar, zztVar, zzaqwVar, z8, i8, str, zzaqwVar.Z()));
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void s() {
        synchronized (this.f8284i) {
            this.f8298w = true;
        }
        this.G++;
        L();
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return A(str, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) throws zzcj {
        String strValueOf = String.valueOf(str);
        zzakb.l(strValueOf.length() != 0 ? "AdWebView shouldOverrideUrlLoading: ".concat(strValueOf) : new String("AdWebView shouldOverrideUrlLoading: "));
        Uri uriB = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriB.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriB.getHost())) {
            G(uriB);
        } else {
            if (this.f8292q && webView == this.f8282g.getWebView()) {
                String scheme = uriB.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    if (this.f8285j != null) {
                        if (((Boolean) zzkb.g().c(zznk.F0)).booleanValue()) {
                            this.f8285j.i();
                            zzait zzaitVar = this.D;
                            if (zzaitVar != null) {
                                zzaitVar.e(str);
                            }
                            this.f8285j = null;
                        }
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            if (this.f8282g.getWebView().willNotDraw()) {
                String strValueOf2 = String.valueOf(str);
                zzane.i(strValueOf2.length() != 0 ? "AdWebView unable to handle URL: ".concat(strValueOf2) : new String("AdWebView unable to handle URL: "));
            } else {
                try {
                    zzci zzciVarK0 = this.f8282g.k0();
                    if (zzciVarK0 != null && zzciVarK0.g(uriB)) {
                        uriB = zzciVarK0.b(uriB, this.f8282g.getContext(), this.f8282g.getView(), this.f8282g.C());
                    }
                } catch (zzcj unused) {
                    String strValueOf3 = String.valueOf(str);
                    zzane.i(strValueOf3.length() != 0 ? "Unable to append parameter to URL: ".concat(strValueOf3) : new String("Unable to append parameter to URL: "));
                }
                com.google.android.gms.ads.internal.zzx zzxVar = this.f8301z;
                if (zzxVar == null || zzxVar.c()) {
                    e(new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriB.toString(), null, null, null, null, null));
                } else {
                    this.f8301z.d(str);
                }
            }
        }
        return true;
    }

    public final void t(boolean z8, int i8, String str, String str2) {
        boolean zG0 = this.f8282g.g0();
        zzjd zzjdVar = (!zG0 || this.f8282g.I0().f()) ? this.f8285j : null;
        f6 f6Var = zG0 ? null : new f6(this.f8282g, this.f8286k);
        com.google.android.gms.ads.internal.gmsg.zzb zzbVar = this.f8289n;
        com.google.android.gms.ads.internal.gmsg.zzd zzdVar = this.f8290o;
        zzt zztVar = this.f8299x;
        zzaqw zzaqwVar = this.f8282g;
        d(new AdOverlayInfoParcel(zzjdVar, f6Var, zzbVar, zzdVar, zztVar, zzaqwVar, z8, i8, str, str2, zzaqwVar.Z()));
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final boolean u() {
        boolean z8;
        synchronized (this.f8284i) {
            z8 = this.f8298w;
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void v(int i8, int i9, boolean z8) {
        this.f8300y.g(i8, i9);
        zzaab zzaabVar = this.A;
        if (zzaabVar != null) {
            zzaabVar.h(i8, i9, z8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void w(zzasd zzasdVar) {
        this.f8287l = zzasdVar;
    }

    public final void x(boolean z8) {
        this.f8292q = z8;
    }

    public final void y(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        synchronized (this.f8284i) {
            List<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> list = this.f8283h.get(str);
            if (list == null) {
                return;
            }
            list.remove(zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void z(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        synchronized (this.f8284i) {
            this.f8295t = true;
            this.f8282g.T4();
            this.f8296u = onGlobalLayoutListener;
            this.f8297v = onScrollChangedListener;
        }
    }
}
