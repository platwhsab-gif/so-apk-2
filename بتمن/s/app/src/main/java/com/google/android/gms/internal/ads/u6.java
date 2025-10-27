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
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.zzbo;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
final class u6 extends zzasv implements ViewTreeObserver.OnGlobalLayoutListener, DownloadListener, zzaqw, zzuo {
    private boolean A;
    private boolean B;
    private String C;
    private zzarl D;
    private boolean E;
    private boolean F;
    private zzox G;
    private int H;
    private int I;
    private zznv J;
    private zznv K;
    private zznv L;
    private zznw M;
    private WeakReference<View.OnClickListener> N;
    private com.google.android.gms.ads.internal.overlay.zzd O;
    private zzamt P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private float U;
    private Map<String, zzaqh> V;
    private final WindowManager W;

    /* renamed from: o, reason: collision with root package name */
    private final zzci f7192o;

    /* renamed from: p, reason: collision with root package name */
    private final zzang f7193p;

    /* renamed from: q, reason: collision with root package name */
    private final zzbo f7194q;

    /* renamed from: r, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzw f7195r;

    /* renamed from: s, reason: collision with root package name */
    private zzasj f7196s;

    /* renamed from: t, reason: collision with root package name */
    private com.google.android.gms.ads.internal.overlay.zzd f7197t;

    /* renamed from: u, reason: collision with root package name */
    private zzasi f7198u;

    /* renamed from: v, reason: collision with root package name */
    private String f7199v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7200w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f7201x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7202y;

    /* renamed from: z, reason: collision with root package name */
    private int f7203z;

    @VisibleForTesting
    private u6(zzash zzashVar, zzasi zzasiVar, String str, boolean z8, boolean z9, zzci zzciVar, zzang zzangVar, zznx zznxVar, zzbo zzboVar, com.google.android.gms.ads.internal.zzw zzwVar, zzhs zzhsVar) {
        super(zzashVar);
        this.A = true;
        this.B = false;
        this.C = "";
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.f7198u = zzasiVar;
        this.f7199v = str;
        this.f7201x = z8;
        this.f7203z = -1;
        this.f7192o = zzciVar;
        this.f7193p = zzangVar;
        this.f7194q = zzboVar;
        this.f7195r = zzwVar;
        this.W = (WindowManager) getContext().getSystemService("window");
        this.P = new zzamt(s().a(), this, this, null);
        zzbv.f().l(zzashVar, zzangVar.f8152g, getSettings());
        setDownloadListener(this);
        this.U = s().getResources().getDisplayMetrics().density;
        J();
        if (PlatformVersion.e()) {
            addJavascriptInterface(zzaro.a(this), "googleAdsJsInterface");
        }
        N();
        zznw zznwVar = new zznw(new zznx(true, "make_wv", this.f7199v));
        this.M = zznwVar;
        zznwVar.c().d(zznxVar);
        zznv zznvVarB = zznq.b(this.M.c());
        this.K = zznvVarB;
        this.M.a("native:view_create", zznvVarB);
        this.L = null;
        this.J = null;
        zzbv.h().l(zzashVar);
    }

    private final void E(boolean z8) {
        HashMap map = new HashMap();
        map.put("isVisible", z8 ? "1" : "0");
        zzup.b(this, "onAdVisibilityChanged", map);
    }

    static u6 G(Context context, zzasi zzasiVar, String str, boolean z8, boolean z9, zzci zzciVar, zzang zzangVar, zznx zznxVar, zzbo zzboVar, com.google.android.gms.ads.internal.zzw zzwVar, zzhs zzhsVar) {
        return new u6(new zzash(context), zzasiVar, str, z8, z9, zzciVar, zzangVar, zznxVar, zzboVar, zzwVar, zzhsVar);
    }

    private final boolean H() {
        int iK;
        int iK2;
        if (!this.f7196s.E() && !this.f7196s.V()) {
            return false;
        }
        zzbv.f();
        DisplayMetrics displayMetricsB = zzakk.b(this.W);
        zzkb.b();
        int iK3 = zzamu.k(displayMetricsB, displayMetricsB.widthPixels);
        zzkb.b();
        int iK4 = zzamu.k(displayMetricsB, displayMetricsB.heightPixels);
        Activity activityA = s().a();
        if (activityA == null || activityA.getWindow() == null) {
            iK = iK3;
            iK2 = iK4;
        } else {
            zzbv.f();
            int[] iArrZ = zzakk.Z(activityA);
            zzkb.b();
            iK = zzamu.k(displayMetricsB, iArrZ[0]);
            zzkb.b();
            iK2 = zzamu.k(displayMetricsB, iArrZ[1]);
        }
        int i8 = this.R;
        if (i8 == iK3 && this.Q == iK4 && this.S == iK && this.T == iK2) {
            return false;
        }
        boolean z8 = (i8 == iK3 && this.Q == iK4) ? false : true;
        this.R = iK3;
        this.Q = iK4;
        this.S = iK;
        this.T = iK2;
        new zzaal(this).a(iK3, iK4, iK, iK2, displayMetricsB.density, this.W.getDefaultDisplay().getRotation());
        return z8;
    }

    private final void I() {
        zznq.a(this.M.c(), this.K, "aeh2");
    }

    private final synchronized void J() {
        if (!this.f7201x && !this.f7198u.f()) {
            if (Build.VERSION.SDK_INT < 18) {
                zzane.f("Disabling hardware acceleration on an AdView.");
                K();
                return;
            } else {
                zzane.f("Enabling hardware acceleration on an AdView.");
                L();
                return;
            }
        }
        zzane.f("Enabling hardware acceleration on an overlay.");
        L();
    }

    private final synchronized void K() {
        if (!this.f7202y) {
            zzbv.h().x(this);
        }
        this.f7202y = true;
    }

    private final synchronized void L() {
        if (this.f7202y) {
            zzbv.h().w(this);
        }
        this.f7202y = false;
    }

    private final synchronized void M() {
        this.V = null;
    }

    private final void N() {
        zznx zznxVarC;
        zznw zznwVar = this.M;
        if (zznwVar == null || (zznxVarC = zznwVar.c()) == null || zzbv.j().q() == null) {
            return;
        }
        zzbv.j().q().d(zznxVarC);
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
        this.f7197t = zzdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzarr
    public final Activity C() {
        return s().a();
    }

    public final void D(zzasj zzasjVar) {
        this.f7196s = zzasjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized com.google.android.gms.ads.internal.overlay.zzd G6() {
        return this.O;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void H5(zzox zzoxVar) {
        this.G = zzoxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzary
    public final synchronized zzasi I0() {
        return this.f7198u;
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final synchronized void I3() {
        this.B = false;
        zzbo zzboVar = this.f7194q;
        if (zzboVar != null) {
            zzboVar.I3();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void K5(int i8) {
        if (i8 == 0) {
            zznq.a(this.M.c(), this.K, "aebb2");
        }
        I();
        if (this.M.c() != null) {
            this.M.c().f("close_type", String.valueOf(i8));
        }
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i8));
        map.put("version", this.f7193p.f8152g);
        zzup.b(this, "onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void N1() {
        I();
        HashMap map = new HashMap(1);
        map.put("version", this.f7193p.f8152g);
        zzup.b(this, "onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void O(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        zzasj zzasjVar = this.f7196s;
        if (zzasjVar != null) {
            zzasjVar.O(str, zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void P(String str, JSONObject jSONObject) {
        zzup.d(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Q1(String str, Predicate<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> predicate) {
        zzasj zzasjVar = this.f7196s;
        if (zzasjVar != null) {
            zzasjVar.Q1(str, predicate);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void R3(boolean z8) {
        com.google.android.gms.ads.internal.overlay.zzd zzdVar;
        int i8 = this.H + (z8 ? 1 : -1);
        this.H = i8;
        if (i8 <= 0 && (zzdVar = this.f7197t) != null) {
            zzdVar.w7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void S1() {
        if (this.J == null) {
            zznq.a(this.M.c(), this.K, "aes2");
            zznv zznvVarB = zznq.b(this.M.c());
            this.J = zznvVarB;
            this.M.a("native:view_show", zznvVarB);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f7193p.f8152g);
        zzup.b(this, "onshow", map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void S4(com.google.android.gms.ads.internal.overlay.zzd zzdVar) {
        this.O = zzdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        zzasj zzasjVar = this.f7196s;
        if (zzasjVar != null) {
            zzasjVar.T(str, zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void T4() {
        this.P.e();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void U3() {
        if (this.L == null) {
            zznv zznvVarB = zznq.b(this.M.c());
            this.L = zznvVarB;
            this.M.a("native:view_load", zznvVarB);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean U6() {
        return this.A;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzasa
    public final zzang Z() {
        return this.f7193p;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void Z2(boolean z8) {
        this.A = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Z6() {
        HashMap map = new HashMap(3);
        map.put("app_muted", String.valueOf(zzbv.E().e()));
        map.put("app_volume", String.valueOf(zzbv.E().d()));
        map.put("device_volume", String.valueOf(zzalb.c(getContext())));
        zzup.b(this, "volume", map);
    }

    @Override // com.google.android.gms.internal.ads.zzass, com.google.android.gms.internal.ads.zzve
    public final synchronized void a(String str) {
        if (q5()) {
            zzane.i("The webview is destroyed. Ignoring action.");
        } else {
            super.a(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void a1(zzasi zzasiVar) {
        this.f7198u = zzasiVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzft
    public final void b(zzfs zzfsVar) {
        boolean z8;
        synchronized (this) {
            z8 = zzfsVar.f9049m;
            this.E = z8;
        }
        E(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final zznw c0() {
        return this.M;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void d(String str, Map map) {
        zzup.b(this, str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized zzox d3() {
        return this.G;
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void f(com.google.android.gms.ads.internal.overlay.zzc zzcVar) {
        this.f7196s.M(zzcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final WebViewClient f5() {
        return this.f8354l;
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void g(boolean z8, int i8) {
        this.f7196s.Q(z8, i8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzars
    public final synchronized boolean g0() {
        return this.f7201x;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final View.OnClickListener getOnClickListener() {
        return this.N.get();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized int getRequestedOrientation() {
        return this.f7203z;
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
        this.f7196s.R(z8, i8, str);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void h1() {
        zzakb.l("Cannot add text view to inner AdWebView");
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized String h5() {
        return this.f7199v;
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void i(boolean z8, int i8, String str, String str2) {
        this.f7196s.S(z8, i8, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void j5(Context context) {
        s().setBaseContext(context);
        this.P.c(s().a());
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzarz
    public final zzci k0() {
        return this.f7192o;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized com.google.android.gms.ads.internal.overlay.zzd k1() {
        return this.f7197t;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void l1(boolean z8) {
        com.google.android.gms.ads.internal.overlay.zzd zzdVar = this.f7197t;
        if (zzdVar != null) {
            zzdVar.p7(this.f7196s.E(), z8);
        } else {
            this.f7200w = z8;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean l4() {
        return this.f7200w;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void l5(String str, String str2, String str3) {
        if (((Boolean) zzkb.g().c(zznk.f9444a1)).booleanValue()) {
            str2 = zzarx.a(str2, zzarx.b());
        }
        super.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", str3);
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    public final void n(String str, String str2) {
        zzup.a(this, str, str2);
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
        boolean z8 = this.E;
        zzasj zzasjVar = this.f7196s;
        if (zzasjVar != null && zzasjVar.V()) {
            if (!this.F) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListenerW = this.f7196s.W();
                if (onGlobalLayoutListenerW != null) {
                    zzbv.B();
                    zzaor.a(this, onGlobalLayoutListenerW);
                }
                ViewTreeObserver.OnScrollChangedListener onScrollChangedListenerX = this.f7196s.X();
                if (onScrollChangedListenerX != null) {
                    zzbv.B();
                    zzaor.b(this, onScrollChangedListenerX);
                }
                this.F = true;
            }
            H();
            z8 = true;
        }
        E(z8);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        zzasj zzasjVar;
        synchronized (this) {
            if (!q5()) {
                this.P.b();
            }
            super.onDetachedFromWindow();
            if (this.F && (zzasjVar = this.f7196s) != null && zzasjVar.V() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListenerW = this.f7196s.W();
                if (onGlobalLayoutListenerW != null) {
                    zzbv.h().h(getViewTreeObserver(), onGlobalLayoutListenerW);
                }
                ViewTreeObserver.OnScrollChangedListener onScrollChangedListenerX = this.f7196s.X();
                if (onScrollChangedListenerX != null) {
                    getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListenerX);
                }
                this.F = false;
            }
        }
        E(false);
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

    @Override // com.google.android.gms.internal.ads.zzasv, android.webkit.WebView, android.view.View
    @TargetApi(21)
    protected final void onDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT == 21 && canvas.isHardwareAccelerated() && !isAttachedToWindow()) {
            return;
        }
        super.onDraw(canvas);
        zzasj zzasjVar = this.f7196s;
        if (zzasjVar == null || zzasjVar.b0() == null) {
            return;
        }
        this.f7196s.b0().a();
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
        boolean zH = H();
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = k1();
        if (zzdVarK1 == null || !zH) {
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
        if (!isInEditMode() && !this.f7201x && !this.f7198u.g()) {
            if (this.f7198u.h()) {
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
            if (this.f7198u.a()) {
                if (!((Boolean) zzkb.g().c(zznk.f9488h3)).booleanValue() && PlatformVersion.e()) {
                    T("/contentHeight", new v6(this));
                    a("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                    int size3 = View.MeasureSpec.getSize(i8);
                    int i12 = this.I;
                    setMeasuredDimension(size3, i12 != -1 ? (int) (i12 * this.U) : View.MeasureSpec.getSize(i9));
                    return;
                }
                super.onMeasure(i8, i9);
                return;
            }
            if (this.f7198u.f()) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                this.W.getDefaultDisplay().getMetrics(displayMetrics);
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i8);
            int size4 = View.MeasureSpec.getSize(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int size5 = View.MeasureSpec.getSize(i9);
            int i13 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i14 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            zzasi zzasiVar = this.f7198u;
            boolean z8 = true;
            boolean z9 = zzasiVar.f8329c > i13 || zzasiVar.f8328b > i14;
            if (((Boolean) zzkb.g().c(zznk.E4)).booleanValue()) {
                float f8 = this.f7198u.f8329c;
                float f9 = this.U;
                if (f8 / f9 > i13 / f9 || r3.f8328b / f9 > i14 / f9) {
                    z8 = false;
                }
                if (z9) {
                    z9 = z8;
                }
            }
            if (!z9) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                zzasi zzasiVar2 = this.f7198u;
                setMeasuredDimension(zzasiVar2.f8329c, zzasiVar2.f8328b);
                return;
            }
            float f10 = this.f7198u.f8329c;
            float f11 = this.U;
            StringBuilder sb = new StringBuilder(103);
            sb.append("Not enough space to show ad. Needs ");
            sb.append((int) (f10 / f11));
            sb.append("x");
            sb.append((int) (r2.f8328b / f11));
            sb.append(" dp, but only has ");
            sb.append((int) (size4 / f11));
            sb.append("x");
            sb.append((int) (size5 / f11));
            sb.append(" dp.");
            zzane.i(sb.toString());
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzasv, android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void onPause() {
        try {
            if (PlatformVersion.a()) {
                super.onPause();
            }
        } catch (Exception e8) {
            zzane.d("Could not pause webview.", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasv, android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void onResume() {
        try {
            if (PlatformVersion.a()) {
                super.onResume();
            }
        } catch (Exception e8) {
            zzane.d("Could not resume webview.", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasv, android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f7196s.V()) {
            synchronized (this) {
                zzox zzoxVar = this.G;
                if (zzoxVar != null) {
                    zzoxVar.b(motionEvent);
                }
            }
        } else {
            zzci zzciVar = this.f7192o;
            if (zzciVar != null) {
                zzciVar.d(motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean p6() {
        return this.B;
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void q(String str, JSONObject jSONObject) {
        zzup.c(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final synchronized zzarl r0() {
        return this.D;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final Context r2() {
        return s().b();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void r5(String str) {
        if (str == null) {
            str = "";
        }
        try {
            this.C = str;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final synchronized void s4() {
        this.B = true;
        zzbo zzboVar = this.f7194q;
        if (zzboVar != null) {
            zzboVar.s4();
        }
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzaqw
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.N = new WeakReference<>(onClickListener);
        super.setOnClickListener(onClickListener);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void setRequestedOrientation(int i8) {
        this.f7203z = i8;
        com.google.android.gms.ads.internal.overlay.zzd zzdVar = this.f7197t;
        if (zzdVar != null) {
            zzdVar.setRequestedOrientation(i8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasv, android.webkit.WebView, com.google.android.gms.internal.ads.zzaqw
    public final void stopLoading() {
        try {
            super.stopLoading();
        } catch (Exception e8) {
            zzane.d("Could not stop loading webview.", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final synchronized void t0(zzarl zzarlVar) {
        if (this.D != null) {
            zzane.a("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.D = zzarlVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized void t5(boolean z8) {
        boolean z9 = z8 != this.f7201x;
        this.f7201x = z8;
        J();
        if (z9) {
            new zzaal(this).e(z8 ? "expanded" : "default");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasv
    protected final synchronized void u(boolean z8) {
        if (z8) {
            this.f7196s.H();
            zzbv.A();
            zzaqg.c(this);
            M();
        } else {
            N();
            this.P.f();
            com.google.android.gms.ads.internal.overlay.zzd zzdVar = this.f7197t;
            if (zzdVar != null) {
                zzdVar.n7();
                this.f7197t.onDestroy();
                this.f7197t = null;
            }
            this.f7196s.H();
            zzbv.A();
            zzaqg.c(this);
            M();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final com.google.android.gms.ads.internal.zzw u0() {
        return this.f7195r;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final zznv v0() {
        return this.K;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final void w0(boolean z8) {
        this.f7196s.w0(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final zzapn x0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final synchronized String y0() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final /* synthetic */ zzasc y4() {
        return this.f7196s;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final int z0() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final synchronized boolean z5() {
        return this.H > 0;
    }
}
