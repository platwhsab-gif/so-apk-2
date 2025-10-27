package com.google.android.gms.ads.internal;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzagx;
import com.google.android.gms.internal.ads.zzahe;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzajj;
import com.google.android.gms.internal.ads.zzaju;
import com.google.android.gms.internal.ads.zzajx;
import com.google.android.gms.internal.ads.zzalc;
import com.google.android.gms.internal.ads.zzamj;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzce;
import com.google.android.gms.internal.ads.zzci;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzke;
import com.google.android.gms.internal.ads.zzkh;
import com.google.android.gms.internal.ads.zzkx;
import com.google.android.gms.internal.ads.zzla;
import com.google.android.gms.internal.ads.zzlg;
import com.google.android.gms.internal.ads.zzlu;
import com.google.android.gms.internal.ads.zzmu;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zzod;
import com.google.android.gms.internal.ads.zzpl;
import com.google.android.gms.internal.ads.zzqw;
import com.google.android.gms.internal.ads.zzqz;
import com.google.android.gms.internal.ads.zzrc;
import com.google.android.gms.internal.ads.zzrf;
import com.google.android.gms.internal.ads.zzri;
import com.google.android.gms.internal.ads.zzrl;
import com.google.android.gms.internal.ads.zzxq;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@zzadh
/* loaded from: classes.dex */
public final class zzbw implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
    m.g<String, zzrc> A;
    m.g<String, zzrf> B;
    zzpl C;
    zzmu D;
    zzlu E;
    zzri F;
    List<Integer> G;
    zzod H;
    zzahe I;
    zzagx J;
    public String K;
    List<String> L;
    public zzaju M;
    View N;
    public int O;
    boolean P;
    private HashSet<zzajj> Q;
    private int R;
    private int S;
    private zzamj T;
    private boolean U;
    private boolean V;
    private boolean W;

    /* renamed from: g, reason: collision with root package name */
    final String f5311g;

    /* renamed from: h, reason: collision with root package name */
    public String f5312h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f5313i;

    /* renamed from: j, reason: collision with root package name */
    final zzci f5314j;

    /* renamed from: k, reason: collision with root package name */
    public final zzang f5315k;

    /* renamed from: l, reason: collision with root package name */
    zzbx f5316l;

    /* renamed from: m, reason: collision with root package name */
    public zzajx f5317m;

    /* renamed from: n, reason: collision with root package name */
    public zzalc f5318n;

    /* renamed from: o, reason: collision with root package name */
    public zzjn f5319o;

    /* renamed from: p, reason: collision with root package name */
    public zzajh f5320p;

    /* renamed from: q, reason: collision with root package name */
    public zzaji f5321q;

    /* renamed from: r, reason: collision with root package name */
    public zzajj f5322r;

    /* renamed from: s, reason: collision with root package name */
    zzke f5323s;

    /* renamed from: t, reason: collision with root package name */
    zzkh f5324t;

    /* renamed from: u, reason: collision with root package name */
    zzla f5325u;

    /* renamed from: v, reason: collision with root package name */
    zzkx f5326v;

    /* renamed from: w, reason: collision with root package name */
    zzlg f5327w;

    /* renamed from: x, reason: collision with root package name */
    zzqw f5328x;

    /* renamed from: y, reason: collision with root package name */
    zzqz f5329y;

    /* renamed from: z, reason: collision with root package name */
    zzrl f5330z;

    public zzbw(Context context, zzjn zzjnVar, String str, zzang zzangVar) {
        this(context, zzjnVar, str, zzangVar, null);
    }

    private zzbw(Context context, zzjn zzjnVar, String str, zzang zzangVar, zzci zzciVar) {
        this.M = null;
        this.N = null;
        this.O = 0;
        this.P = false;
        this.Q = null;
        this.R = -1;
        this.S = -1;
        this.U = true;
        this.V = true;
        this.W = false;
        zznk.a(context);
        if (zzbv.j().q() != null) {
            List<String> listD = zznk.d();
            int i8 = zzangVar.f8153h;
            if (i8 != 0) {
                listD.add(Integer.toString(i8));
            }
            zzbv.j().q().f(listD);
        }
        this.f5311g = UUID.randomUUID().toString();
        if (zzjnVar.f9318j || zzjnVar.f9322n) {
            this.f5316l = null;
        } else {
            zzbx zzbxVar = new zzbx(context, str, zzangVar.f8152g, this, this);
            this.f5316l = zzbxVar;
            zzbxVar.setMinimumWidth(zzjnVar.f9320l);
            this.f5316l.setMinimumHeight(zzjnVar.f9317i);
            this.f5316l.setVisibility(4);
        }
        this.f5319o = zzjnVar;
        this.f5312h = str;
        this.f5313i = context;
        this.f5315k = zzangVar;
        this.f5314j = new zzci(new zzag(this));
        this.T = new zzamj(200L);
        this.B = new m.g<>();
    }

    private final void b(boolean z8) {
        zzajh zzajhVar;
        zzaqw zzaqwVar;
        View viewFindViewById;
        if (this.f5316l == null || (zzajhVar = this.f5320p) == null || (zzaqwVar = zzajhVar.f7931b) == null || zzaqwVar.y4() == null) {
            return;
        }
        if (!z8 || this.T.a()) {
            if (this.f5320p.f7931b.y4().E()) {
                int[] iArr = new int[2];
                this.f5316l.getLocationOnScreen(iArr);
                zzkb.b();
                int iJ = zzamu.j(this.f5313i, iArr[0]);
                zzkb.b();
                int iJ2 = zzamu.j(this.f5313i, iArr[1]);
                if (iJ != this.R || iJ2 != this.S) {
                    this.R = iJ;
                    this.S = iJ2;
                    this.f5320p.f7931b.y4().v(this.R, this.S, !z8);
                }
            }
            zzbx zzbxVar = this.f5316l;
            if (zzbxVar == null || (viewFindViewById = zzbxVar.getRootView().findViewById(R.id.content)) == null) {
                return;
            }
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            this.f5316l.getGlobalVisibleRect(rect);
            viewFindViewById.getGlobalVisibleRect(rect2);
            if (rect.top != rect2.top) {
                this.U = false;
            }
            if (rect.bottom != rect2.bottom) {
                this.V = false;
            }
        }
    }

    public final void a(HashSet<zzajj> hashSet) {
        this.Q = hashSet;
    }

    public final HashSet<zzajj> c() {
        return this.Q;
    }

    public final void d() {
        zzaqw zzaqwVar;
        zzajh zzajhVar = this.f5320p;
        if (zzajhVar == null || (zzaqwVar = zzajhVar.f7931b) == null) {
            return;
        }
        zzaqwVar.destroy();
    }

    public final void e() {
        zzxq zzxqVar;
        zzajh zzajhVar = this.f5320p;
        if (zzajhVar == null || (zzxqVar = zzajhVar.f7946q) == null) {
            return;
        }
        try {
            zzxqVar.destroy();
        } catch (RemoteException unused) {
            zzane.i("Could not destroy mediation adapter.");
        }
    }

    public final boolean f() {
        return this.O == 0;
    }

    public final boolean g() {
        return this.O == 1;
    }

    public final String h() {
        boolean z8 = this.U;
        return (z8 && this.V) ? "" : z8 ? this.W ? "top-scrollable" : "top-locked" : this.V ? this.W ? "bottom-scrollable" : "bottom-locked" : "";
    }

    public final void i(boolean z8) {
        zzajh zzajhVar;
        zzaqw zzaqwVar;
        if (this.O == 0 && (zzajhVar = this.f5320p) != null && (zzaqwVar = zzajhVar.f7931b) != null) {
            zzaqwVar.stopLoading();
        }
        zzajx zzajxVar = this.f5317m;
        if (zzajxVar != null) {
            zzajxVar.cancel();
        }
        zzalc zzalcVar = this.f5318n;
        if (zzalcVar != null) {
            zzalcVar.cancel();
        }
        if (z8) {
            this.f5320p = null;
        }
    }

    final void j(View view) {
        zzce zzceVarF;
        if (((Boolean) zzkb.g().c(zznk.f9559t2)).booleanValue() && (zzceVarF = this.f5314j.f()) != null) {
            zzceVarF.c(view);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        b(false);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        b(true);
        this.W = true;
    }
}
