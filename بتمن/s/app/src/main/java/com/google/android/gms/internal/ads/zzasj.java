package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.gmsg.zzf;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzt;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
public final class zzasj extends zzus<zzaqw> implements zzasc, zzasx, zzasz, zzata, zzatb {
    private zzaab A;
    private zzaam B;
    private zzasg C;
    private zzait D;
    private boolean E;
    private boolean F;
    private int G;
    private View.OnAttachStateChangeListener H;

    /* renamed from: h, reason: collision with root package name */
    private zzaqw f8330h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f8331i;

    /* renamed from: j, reason: collision with root package name */
    private zzjd f8332j;

    /* renamed from: k, reason: collision with root package name */
    private com.google.android.gms.ads.internal.overlay.zzn f8333k;

    /* renamed from: l, reason: collision with root package name */
    private zzasd f8334l;

    /* renamed from: m, reason: collision with root package name */
    private zzase f8335m;

    /* renamed from: n, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzb f8336n;

    /* renamed from: o, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzd f8337o;

    /* renamed from: p, reason: collision with root package name */
    private zzasf f8338p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f8339q;

    /* renamed from: r, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzz f8340r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f8341s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8342t;

    /* renamed from: u, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f8343u;

    /* renamed from: v, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f8344v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8345w;

    /* renamed from: x, reason: collision with root package name */
    private zzt f8346x;

    /* renamed from: y, reason: collision with root package name */
    private final zzaak f8347y;

    /* renamed from: z, reason: collision with root package name */
    private com.google.android.gms.ads.internal.zzx f8348z;

    public zzasj(zzaqw zzaqwVar, boolean z8) {
        this(zzaqwVar, z8, new zzaak(zzaqwVar, zzaqwVar.r2(), new zzmw(zzaqwVar.getContext())), null);
    }

    @VisibleForTesting
    private zzasj(zzaqw zzaqwVar, boolean z8, zzaak zzaakVar, zzaab zzaabVar) {
        this.f8331i = new Object();
        this.f8339q = false;
        this.f8330h = zzaqwVar;
        this.f8341s = z8;
        this.f8347y = zzaakVar;
        this.A = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(View view, zzait zzaitVar, int i8) {
        if (!zzaitVar.d() || i8 <= 0) {
            return;
        }
        zzaitVar.g(view);
        if (zzaitVar.d()) {
            zzakk.f8052h.postDelayed(new q6(this, view, zzaitVar, i8), 100L);
        }
    }

    private final void L(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzaab zzaabVar = this.A;
        boolean zM = zzaabVar != null ? zzaabVar.m() : false;
        zzbv.d();
        com.google.android.gms.ads.internal.overlay.zzl.a(this.f8330h.getContext(), adOverlayInfoParcel, !zM);
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            String str = adOverlayInfoParcel.f5090r;
            if (str == null && (zzcVar = adOverlayInfoParcel.f5079g) != null) {
                str = zzcVar.f5108h;
            }
            zzaitVar.e(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d8, code lost:
    
        com.google.android.gms.ads.internal.zzbv.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00df, code lost:
    
        return com.google.android.gms.internal.ads.zzakk.L(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.webkit.WebResourceResponse U(com.google.android.gms.internal.ads.zzasu r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzasj.U(com.google.android.gms.internal.ads.zzasu):android.webkit.WebResourceResponse");
    }

    private final void Y() {
        if (this.H == null) {
            return;
        }
        this.f8330h.getView().removeOnAttachStateChangeListener(this.H);
    }

    private final void a0() {
        zzasd zzasdVar = this.f8334l;
        if (zzasdVar != null && ((this.E && this.G <= 0) || this.F)) {
            zzasdVar.a(!this.F);
            this.f8334l = null;
        }
        this.f8330h.U3();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final zzait B() {
        return this.D;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final com.google.android.gms.ads.internal.zzx D() {
        return this.f8348z;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final boolean E() {
        boolean z8;
        synchronized (this.f8331i) {
            z8 = this.f8341s;
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzus
    public final /* synthetic */ zzaqw G() {
        return this.f8330h;
    }

    @Override // com.google.android.gms.internal.ads.zzus
    public final void H() {
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            zzaitVar.b();
            this.D = null;
        }
        Y();
        super.H();
        synchronized (this.f8331i) {
            this.f8332j = null;
            this.f8333k = null;
            this.f8334l = null;
            this.f8335m = null;
            this.f8336n = null;
            this.f8337o = null;
            this.f8339q = false;
            this.f8341s = false;
            this.f8342t = false;
            this.f8345w = false;
            this.f8346x = null;
            this.f8338p = null;
            zzaab zzaabVar = this.A;
            if (zzaabVar != null) {
                zzaabVar.k(true);
                this.A = null;
            }
        }
    }

    public final void M(com.google.android.gms.ads.internal.overlay.zzc zzcVar) {
        boolean zG0 = this.f8330h.g0();
        L(new AdOverlayInfoParcel(zzcVar, (!zG0 || this.f8330h.I0().f()) ? this.f8332j : null, zG0 ? null : this.f8333k, this.f8346x, this.f8330h.Z()));
    }

    public final void Q(boolean z8, int i8) {
        zzjd zzjdVar = (!this.f8330h.g0() || this.f8330h.I0().f()) ? this.f8332j : null;
        com.google.android.gms.ads.internal.overlay.zzn zznVar = this.f8333k;
        zzt zztVar = this.f8346x;
        zzaqw zzaqwVar = this.f8330h;
        L(new AdOverlayInfoParcel(zzjdVar, zznVar, zztVar, zzaqwVar, z8, i8, zzaqwVar.Z()));
    }

    public final void R(boolean z8, int i8, String str) {
        boolean zG0 = this.f8330h.g0();
        zzjd zzjdVar = (!zG0 || this.f8330h.I0().f()) ? this.f8332j : null;
        s6 s6Var = zG0 ? null : new s6(this.f8330h, this.f8333k);
        com.google.android.gms.ads.internal.gmsg.zzb zzbVar = this.f8336n;
        com.google.android.gms.ads.internal.gmsg.zzd zzdVar = this.f8337o;
        zzt zztVar = this.f8346x;
        zzaqw zzaqwVar = this.f8330h;
        L(new AdOverlayInfoParcel(zzjdVar, s6Var, zzbVar, zzdVar, zztVar, zzaqwVar, z8, i8, str, zzaqwVar.Z()));
    }

    public final void S(boolean z8, int i8, String str, String str2) {
        boolean zG0 = this.f8330h.g0();
        zzjd zzjdVar = (!zG0 || this.f8330h.I0().f()) ? this.f8332j : null;
        s6 s6Var = zG0 ? null : new s6(this.f8330h, this.f8333k);
        com.google.android.gms.ads.internal.gmsg.zzb zzbVar = this.f8336n;
        com.google.android.gms.ads.internal.gmsg.zzd zzdVar = this.f8337o;
        zzt zztVar = this.f8346x;
        zzaqw zzaqwVar = this.f8330h;
        L(new AdOverlayInfoParcel(zzjdVar, s6Var, zzbVar, zzdVar, zztVar, zzaqwVar, z8, i8, str, str2, zzaqwVar.Z()));
    }

    public final boolean V() {
        boolean z8;
        synchronized (this.f8331i) {
            z8 = this.f8342t;
        }
        return z8;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener W() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        synchronized (this.f8331i) {
            onGlobalLayoutListener = this.f8343u;
        }
        return onGlobalLayoutListener;
    }

    public final ViewTreeObserver.OnScrollChangedListener X() {
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
        synchronized (this.f8331i) {
            onScrollChangedListener = this.f8344v;
        }
        return onScrollChangedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void b(int i8, int i9) {
        zzaab zzaabVar = this.A;
        if (zzaabVar != null) {
            zzaabVar.i(i8, i9);
        }
    }

    public final zzasg b0() {
        return this.C;
    }

    final /* synthetic */ void d0() {
        this.f8330h.T4();
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = this.f8330h.k1();
        if (zzdVarK1 != null) {
            zzdVarK1.r7();
        }
        zzasf zzasfVar = this.f8338p;
        if (zzasfVar != null) {
            zzasfVar.a();
            this.f8338p = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzatb
    public final WebResourceResponse e(zzasu zzasuVar) {
        WebResourceResponse webResourceResponseX;
        zzhi zzhiVarD;
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            zzaitVar.a(zzasuVar.f8355a, zzasuVar.f8358d, 1);
        }
        if ("mraid.js".equalsIgnoreCase(new File(zzasuVar.f8355a).getName())) {
            j();
            String str = (String) zzkb.g().c(this.f8330h.I0().f() ? zznk.f9467e0 : this.f8330h.g0() ? zznk.f9461d0 : zznk.f9455c0);
            zzbv.f();
            webResourceResponseX = zzakk.X(this.f8330h.getContext(), this.f8330h.Z().f8152g, str);
        } else {
            webResourceResponseX = null;
        }
        if (webResourceResponseX != null) {
            return webResourceResponseX;
        }
        try {
            if (!zzajb.c(zzasuVar.f8355a, this.f8330h.getContext()).equals(zzasuVar.f8355a)) {
                return U(zzasuVar);
            }
            zzhl zzhlVarR = zzhl.r(zzasuVar.f8355a);
            if (zzhlVarR != null && (zzhiVarD = zzbv.l().d(zzhlVarR)) != null && zzhiVarD.r()) {
                return new WebResourceResponse("", "", zzhiVarD.t());
            }
            if (zzamy.a()) {
                if (((Boolean) zzkb.g().c(zznk.N1)).booleanValue()) {
                    return U(zzasuVar);
                }
            }
            return null;
        } catch (Exception | NoClassDefFoundError e8) {
            zzbv.j().g(e8, "AdWebViewClient.interceptRequest");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void f() {
        this.F = true;
        a0();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void g(zzasg zzasgVar) {
        this.C = zzasgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void h(zzjd zzjdVar, com.google.android.gms.ads.internal.gmsg.zzb zzbVar, com.google.android.gms.ads.internal.overlay.zzn zznVar, com.google.android.gms.ads.internal.gmsg.zzd zzdVar, zzt zztVar, boolean z8, com.google.android.gms.ads.internal.gmsg.zzz zzzVar, com.google.android.gms.ads.internal.zzx zzxVar, zzaam zzaamVar, zzait zzaitVar) {
        com.google.android.gms.ads.internal.zzx zzxVar2 = zzxVar == null ? new com.google.android.gms.ads.internal.zzx(this.f8330h.getContext(), zzaitVar, null) : zzxVar;
        this.A = new zzaab(this.f8330h, zzaamVar);
        this.D = zzaitVar;
        if (((Boolean) zzkb.g().c(zznk.f9474f1)).booleanValue()) {
            T("/adMetadata", new com.google.android.gms.ads.internal.gmsg.zza(zzbVar));
        }
        T("/appEvent", new com.google.android.gms.ads.internal.gmsg.zzc(zzdVar));
        T("/backButton", zzf.f5039k);
        T("/refresh", zzf.f5040l);
        T("/canOpenURLs", zzf.f5030b);
        T("/canOpenIntents", zzf.f5031c);
        T("/click", zzf.f5032d);
        T("/close", zzf.f5033e);
        T("/customClose", zzf.f5034f);
        T("/instrument", zzf.f5043o);
        T("/delayPageLoaded", zzf.f5045q);
        T("/delayPageClosed", zzf.f5046r);
        T("/getLocationInfo", zzf.f5047s);
        T("/httpTrack", zzf.f5035g);
        T("/log", zzf.f5036h);
        T("/mraid", new com.google.android.gms.ads.internal.gmsg.zzac(zzxVar2, this.A, zzaamVar));
        T("/mraidLoaded", this.f8347y);
        com.google.android.gms.ads.internal.zzx zzxVar3 = zzxVar2;
        T("/open", new com.google.android.gms.ads.internal.gmsg.zzad(this.f8330h.getContext(), this.f8330h.Z(), this.f8330h.k0(), zztVar, zzjdVar, zzbVar, zzdVar, zznVar, zzxVar2, this.A));
        T("/precache", new zzaql());
        T("/touch", zzf.f5038j);
        T("/video", zzf.f5041m);
        T("/videoMeta", zzf.f5042n);
        if (zzbv.C().v(this.f8330h.getContext())) {
            T("/logScionEvent", new com.google.android.gms.ads.internal.gmsg.zzab(this.f8330h.getContext()));
        }
        if (zzzVar != null) {
            T("/setInterstitialProperties", new com.google.android.gms.ads.internal.gmsg.zzy(zzzVar));
        }
        this.f8332j = zzjdVar;
        this.f8333k = zznVar;
        this.f8336n = zzbVar;
        this.f8337o = zzdVar;
        this.f8346x = zztVar;
        this.f8348z = zzxVar3;
        this.B = zzaamVar;
        this.f8340r = zzzVar;
        this.f8339q = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void i() {
        zzait zzaitVar = this.D;
        if (zzaitVar != null) {
            WebView webView = this.f8330h.getWebView();
            if (androidx.core.view.v.D(webView)) {
                K(webView, zzaitVar, 10);
                return;
            }
            Y();
            this.H = new r6(this, zzaitVar);
            this.f8330h.getView().addOnAttachStateChangeListener(this.H);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void j() {
        synchronized (this.f8331i) {
            this.f8339q = false;
            this.f8341s = true;
            zzaoe.f8157a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.p6

                /* renamed from: g, reason: collision with root package name */
                private final zzasj f6992g;

                {
                    this.f6992g = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f6992g.d0();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void k() {
        this.G--;
        a0();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void l(zzasf zzasfVar) {
        this.f8338p = zzasfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void m(zzasu zzasuVar) {
        this.E = true;
        zzase zzaseVar = this.f8335m;
        if (zzaseVar != null) {
            zzaseVar.a();
            this.f8335m = null;
        }
        a0();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void p(zzase zzaseVar) {
        this.f8335m = zzaseVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasz
    public final void r(zzasu zzasuVar) {
        J(zzasuVar.f8356b);
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void s() {
        synchronized (this.f8331i) {
            this.f8345w = true;
        }
        this.G++;
        a0();
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final boolean u() {
        boolean z8;
        synchronized (this.f8331i) {
            z8 = this.f8345w;
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void v(int i8, int i9, boolean z8) {
        this.f8347y.g(i8, i9);
        zzaab zzaabVar = this.A;
        if (zzaabVar != null) {
            zzaabVar.h(i8, i9, z8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void w(zzasd zzasdVar) {
        this.f8334l = zzasdVar;
    }

    public final void w0(boolean z8) {
        this.f8339q = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzasx
    public final boolean x(zzasu zzasuVar) {
        String strValueOf = String.valueOf(zzasuVar.f8355a);
        zzakb.l(strValueOf.length() != 0 ? "AdWebView shouldOverrideUrlLoading: ".concat(strValueOf) : new String("AdWebView shouldOverrideUrlLoading: "));
        Uri uriB = zzasuVar.f8356b;
        if (J(uriB)) {
            return true;
        }
        if (this.f8339q) {
            String scheme = uriB.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                if (this.f8332j != null) {
                    if (((Boolean) zzkb.g().c(zznk.F0)).booleanValue()) {
                        this.f8332j.i();
                        zzait zzaitVar = this.D;
                        if (zzaitVar != null) {
                            zzaitVar.e(zzasuVar.f8355a);
                        }
                        this.f8332j = null;
                    }
                }
                return false;
            }
        }
        if (this.f8330h.getWebView().willNotDraw()) {
            String strValueOf2 = String.valueOf(zzasuVar.f8355a);
            zzane.i(strValueOf2.length() != 0 ? "AdWebView unable to handle URL: ".concat(strValueOf2) : new String("AdWebView unable to handle URL: "));
        } else {
            try {
                zzci zzciVarK0 = this.f8330h.k0();
                if (zzciVarK0 != null && zzciVarK0.g(uriB)) {
                    uriB = zzciVarK0.b(uriB, this.f8330h.getContext(), this.f8330h.getView(), this.f8330h.C());
                }
            } catch (zzcj unused) {
                String strValueOf3 = String.valueOf(zzasuVar.f8355a);
                zzane.i(strValueOf3.length() != 0 ? "Unable to append parameter to URL: ".concat(strValueOf3) : new String("Unable to append parameter to URL: "));
            }
            com.google.android.gms.ads.internal.zzx zzxVar = this.f8348z;
            if (zzxVar == null || zzxVar.c()) {
                M(new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriB.toString(), null, null, null, null, null));
            } else {
                this.f8348z.d(zzasuVar.f8355a);
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzasc
    public final void z(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        synchronized (this.f8331i) {
            this.f8342t = true;
            this.f8330h.T4();
            this.f8343u = onGlobalLayoutListener;
            this.f8344v = onScrollChangedListener;
        }
    }
}
