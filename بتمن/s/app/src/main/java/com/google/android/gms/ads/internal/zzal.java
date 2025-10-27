package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.internal.gmsg.zzai;
import com.google.android.gms.ads.internal.gmsg.zzz;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaej;
import com.google.android.gms.internal.ads.zzafs;
import com.google.android.gms.internal.ads.zzago;
import com.google.android.gms.internal.ads.zzaig;
import com.google.android.gms.internal.ads.zzait;
import com.google.android.gms.internal.ads.zzaix;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzakq;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarc;
import com.google.android.gms.internal.ads.zzarg;
import com.google.android.gms.internal.ads.zzasc;
import com.google.android.gms.internal.ads.zzasf;
import com.google.android.gms.internal.ads.zzasi;
import com.google.android.gms.internal.ads.zzfp;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzwx;
import com.google.android.gms.internal.ads.zzwy;
import com.google.android.gms.internal.ads.zzxn;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzal extends zzi implements zzai, zzz {
    private zzaix A;
    private String B;
    private final String C;
    private final zzago D;

    /* renamed from: v, reason: collision with root package name */
    private transient boolean f5243v;

    /* renamed from: w, reason: collision with root package name */
    private int f5244w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f5245x;

    /* renamed from: y, reason: collision with root package name */
    private float f5246y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f5247z;

    public zzal(Context context, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar, zzw zzwVar) {
        super(context, zzjnVar, str, zzxnVar, zzangVar, zzwVar);
        this.f5244w = -1;
        boolean z8 = false;
        this.f5243v = false;
        if (zzjnVar != null && "reward_mb".equals(zzjnVar.f9315g)) {
            z8 = true;
        }
        this.C = z8 ? "/Rewarded" : "/Interstitial";
        this.D = z8 ? new zzago(this.f5192l, this.f5334s, new g(this), this, this) : null;
    }

    @VisibleForTesting
    private static zzaji Y7(zzaji zzajiVar) {
        try {
            String string = zzafs.e(zzajiVar.f7957b).toString();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, zzajiVar.f7956a.f7590k);
            zzwx zzwxVar = new zzwx(string, null, Collections.singletonList("com.google.ads.mediation.admob.AdMobAdapter"), null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), jSONObject.toString(), null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, null, null, null, Collections.emptyList(), null, -1L);
            zzaej zzaejVar = zzajiVar.f7957b;
            zzwy zzwyVar = new zzwy(Collections.singletonList(zzwxVar), ((Long) zzkb.g().c(zznk.f9529o2)).longValue(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), zzaejVar.Q, zzaejVar.R, "", -1L, 0, 1, null, 0, -1, -1L, false);
            return new zzaji(zzajiVar.f7956a, new zzaej(zzajiVar.f7956a, zzaejVar.f7639i, zzaejVar.f7640j, Collections.emptyList(), Collections.emptyList(), zzaejVar.f7644n, true, zzaejVar.f7646p, Collections.emptyList(), zzaejVar.f7648r, zzaejVar.f7649s, zzaejVar.f7650t, zzaejVar.f7651u, zzaejVar.f7652v, zzaejVar.f7653w, zzaejVar.f7654x, null, zzaejVar.f7656z, zzaejVar.A, zzaejVar.B, zzaejVar.C, zzaejVar.D, zzaejVar.G, zzaejVar.H, zzaejVar.I, null, Collections.emptyList(), Collections.emptyList(), zzaejVar.M, zzaejVar.N, zzaejVar.O, zzaejVar.P, zzaejVar.Q, zzaejVar.R, zzaejVar.S, null, zzaejVar.U, zzaejVar.V, zzaejVar.W, zzaejVar.Y, 0, zzaejVar.f7633a0, Collections.emptyList(), zzaejVar.f7635c0, zzaejVar.f7636d0), zzwyVar, zzajiVar.f7959d, zzajiVar.f7960e, zzajiVar.f7961f, zzajiVar.f7962g, null, zzajiVar.f7964i, null);
        } catch (JSONException e8) {
            zzane.d("Unable to generate ad state for an interstitial ad with pooling.", e8);
            return zzajiVar;
        }
    }

    private final void Z7(Bundle bundle) {
        zzakk zzakkVarF = zzbv.f();
        zzbw zzbwVar = this.f5192l;
        zzakkVarF.N(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, "gmob-apps", bundle, false);
    }

    private final boolean b8(boolean z8) {
        return this.D != null && z8;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzz
    public final void E1(boolean z8) {
        this.f5192l.P = z8;
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void I(boolean z8) {
        Preconditions.f("setImmersiveMode must be called on the main UI thread.");
        this.f5247z = z8;
    }

    @Override // com.google.android.gms.ads.internal.zzd
    protected final boolean N7(zzjj zzjjVar, zzajh zzajhVar, boolean z8) {
        if (this.f5192l.f() && zzajhVar.f7931b != null) {
            zzbv.h();
            zzakq.o(zzajhVar.f7931b);
        }
        return this.f5191k.h();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzai
    public final void Q4(zzaig zzaigVar) {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (b8(zzajhVar != null && zzajhVar.f7944o)) {
            n7(this.D.g(zzaigVar));
            return;
        }
        zzajh zzajhVar2 = this.f5192l.f5320p;
        if (zzajhVar2 != null) {
            if (zzajhVar2.A != null) {
                zzbv.f();
                zzbw zzbwVar = this.f5192l;
                zzakk.n(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, zzbwVar.f5320p.A);
            }
            zzaig zzaigVar2 = this.f5192l.f5320p.f7954y;
            if (zzaigVar2 != null) {
                zzaigVar = zzaigVar2;
            }
        }
        n7(zzaigVar);
    }

    @Override // com.google.android.gms.ads.internal.zzi
    protected final zzaqw S7(zzaji zzajiVar, zzx zzxVar, zzait zzaitVar) throws zzarg {
        zzbv.g();
        zzbw zzbwVar = this.f5192l;
        Context context = zzbwVar.f5313i;
        zzasi zzasiVarB = zzasi.b(zzbwVar.f5319o);
        zzbw zzbwVar2 = this.f5192l;
        zzaqw zzaqwVarB = zzarc.b(context, zzasiVarB, zzbwVar2.f5319o.f9315g, false, false, zzbwVar2.f5314j, zzbwVar2.f5315k, this.f5187g, this, this.f5198r, zzajiVar.f7964i);
        zzaqwVarB.y4().h(this, this, null, this, this, ((Boolean) zzkb.g().c(zznk.E0)).booleanValue(), this, zzxVar, this, zzaitVar);
        T7(zzaqwVarB);
        zzaqwVarB.r5(zzajiVar.f7956a.B);
        zzaqwVarB.T("/reward", new com.google.android.gms.ads.internal.gmsg.zzah(this));
        return zzaqwVarB;
    }

    @Override // com.google.android.gms.internal.ads.zzaam
    public final void W4() {
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = this.f5192l.f5320p.f7931b.k1();
        if (zzdVarK1 != null) {
            zzdVarK1.n7();
        }
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzai
    public final void a5() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (b8(zzajhVar != null && zzajhVar.f7944o)) {
            this.D.l();
        }
        B7();
    }

    protected final boolean c8() {
        Window window;
        Context context = this.f5192l.f5313i;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public final void d8() {
        zzbv.z().c(Integer.valueOf(this.f5244w));
        if (this.f5192l.f()) {
            this.f5192l.d();
            zzbw zzbwVar = this.f5192l;
            zzbwVar.f5320p = null;
            zzbwVar.P = false;
            this.f5243v = false;
        }
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzai
    public final void e7() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (b8(zzajhVar != null && zzajhVar.f7944o)) {
            this.D.k();
            A7();
            return;
        }
        zzajh zzajhVar2 = this.f5192l.f5320p;
        if (zzajhVar2 != null && zzajhVar2.f7955z != null) {
            zzbv.f();
            zzbw zzbwVar = this.f5192l;
            zzakk.n(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, zzbwVar.f5320p.f7955z);
        }
        A7();
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.overlay.zzn
    public final void i3() {
        zzajh zzajhVar;
        zzaqw zzaqwVar;
        zzajh zzajhVar2;
        zzaqw zzaqwVar2;
        zzasc zzascVarY4;
        e();
        super.i3();
        zzajh zzajhVar3 = this.f5192l.f5320p;
        if (zzajhVar3 != null && (zzaqwVar2 = zzajhVar3.f7931b) != null && (zzascVarY4 = zzaqwVar2.y4()) != null) {
            zzascVarY4.i();
        }
        if (zzbv.C().y(this.f5192l.f5313i) && (zzajhVar2 = this.f5192l.f5320p) != null && zzajhVar2.f7931b != null) {
            zzbv.C().o(this.f5192l.f5320p.f7931b.getContext(), this.B);
        }
        zzaix zzaixVar = this.A;
        if (zzaixVar != null) {
            zzaixVar.c(true);
        }
        if (this.f5197q == null || (zzajhVar = this.f5192l.f5320p) == null || (zzaqwVar = zzajhVar.f7931b) == null) {
            return;
        }
        zzaqwVar.d("onSdkImpression", new HashMap());
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzz
    public final void k4(boolean z8, float f8) {
        this.f5245x = z8;
        this.f5246y = f8;
    }

    @Override // com.google.android.gms.ads.internal.zzi, com.google.android.gms.ads.internal.zza
    public final void o7(zzaji zzajiVar, zznx zznxVar) {
        if (zzajiVar.f7960e != -2) {
            super.o7(zzajiVar, zznxVar);
            return;
        }
        if (b8(zzajiVar.f7958c != null)) {
            this.D.j();
            return;
        }
        if (!((Boolean) zzkb.g().c(zznk.f9588y1)).booleanValue()) {
            super.o7(zzajiVar, zznxVar);
            return;
        }
        boolean z8 = !zzajiVar.f7957b.f7645o;
        if (zza.s7(zzajiVar.f7956a.f7587i) && z8) {
            this.f5192l.f5321q = Y7(zzajiVar);
        }
        super.o7(this.f5192l.f5321q, zznxVar);
    }

    @Override // com.google.android.gms.ads.internal.zzi, com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    public final boolean r7(zzajh zzajhVar, zzajh zzajhVar2) {
        zzbw zzbwVar;
        View view;
        if (b8(zzajhVar2.f7944o)) {
            return zzago.e(zzajhVar, zzajhVar2);
        }
        if (!super.r7(zzajhVar, zzajhVar2)) {
            return false;
        }
        if (!this.f5192l.f() && (view = (zzbwVar = this.f5192l).N) != null && zzajhVar2.f7940k != null) {
            this.f5194n.c(zzbwVar.f5319o, zzajhVar2, view);
        }
        P7(zzajhVar2, false);
        return true;
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() {
        Bitmap bitmapG;
        Preconditions.f("showInterstitial must be called on the main UI thread.");
        zzajh zzajhVar = this.f5192l.f5320p;
        if (b8(zzajhVar != null && zzajhVar.f7944o)) {
            this.D.m(this.f5247z);
            return;
        }
        if (zzbv.C().y(this.f5192l.f5313i)) {
            String strB = zzbv.C().B(this.f5192l.f5313i);
            this.B = strB;
            String strValueOf = String.valueOf(strB);
            String strValueOf2 = String.valueOf(this.C);
            this.B = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        if (this.f5192l.f5320p == null) {
            zzane.i("The interstitial has not loaded.");
            return;
        }
        if (((Boolean) zzkb.g().c(zznk.X1)).booleanValue()) {
            String packageName = (this.f5192l.f5313i.getApplicationContext() != null ? this.f5192l.f5313i.getApplicationContext() : this.f5192l.f5313i).getPackageName();
            if (!this.f5243v) {
                zzane.i("It is not recommended to show an interstitial before onAdLoaded completes.");
                Bundle bundle = new Bundle();
                bundle.putString("appid", packageName);
                bundle.putString("action", "show_interstitial_before_load_finish");
                Z7(bundle);
            }
            zzbv.f();
            if (!zzakk.F(this.f5192l.f5313i)) {
                zzane.i("It is not recommended to show an interstitial when app is not in foreground.");
                Bundle bundle2 = new Bundle();
                bundle2.putString("appid", packageName);
                bundle2.putString("action", "show_interstitial_app_not_in_foreground");
                Z7(bundle2);
            }
        }
        if (this.f5192l.g()) {
            return;
        }
        zzajh zzajhVar2 = this.f5192l.f5320p;
        if (zzajhVar2.f7944o && zzajhVar2.f7946q != null) {
            try {
                if (((Boolean) zzkb.g().c(zznk.f9546r1)).booleanValue()) {
                    this.f5192l.f5320p.f7946q.I(this.f5247z);
                }
                this.f5192l.f5320p.f7946q.showInterstitial();
                return;
            } catch (RemoteException e8) {
                zzane.e("Could not show interstitial.", e8);
                d8();
                return;
            }
        }
        zzaqw zzaqwVar = zzajhVar2.f7931b;
        if (zzaqwVar == null) {
            zzane.i("The interstitial failed to load.");
            return;
        }
        if (zzaqwVar.g0()) {
            zzane.i("The interstitial is already showing.");
            return;
        }
        this.f5192l.f5320p.f7931b.t5(true);
        zzbw zzbwVar = this.f5192l;
        zzbwVar.j(zzbwVar.f5320p.f7931b.getView());
        zzbw zzbwVar2 = this.f5192l;
        zzajh zzajhVar3 = zzbwVar2.f5320p;
        if (zzajhVar3.f7940k != null) {
            this.f5194n.b(zzbwVar2.f5319o, zzajhVar3);
        }
        if (PlatformVersion.b()) {
            final zzajh zzajhVar4 = this.f5192l.f5320p;
            if (zzajhVar4.a()) {
                new zzfp(this.f5192l.f5313i, zzajhVar4.f7931b.getView()).d(zzajhVar4.f7931b);
            } else {
                zzajhVar4.f7931b.y4().l(new zzasf(this, zzajhVar4) { // from class: com.google.android.gms.ads.internal.f

                    /* renamed from: a, reason: collision with root package name */
                    private final zzal f4976a;

                    /* renamed from: b, reason: collision with root package name */
                    private final zzajh f4977b;

                    {
                        this.f4976a = this;
                        this.f4977b = zzajhVar4;
                    }

                    @Override // com.google.android.gms.internal.ads.zzasf
                    public final void a() {
                        zzal zzalVar = this.f4976a;
                        zzajh zzajhVar5 = this.f4977b;
                        new zzfp(zzalVar.f5192l.f5313i, zzajhVar5.f7931b.getView()).d(zzajhVar5.f7931b);
                    }
                });
            }
        }
        if (this.f5192l.P) {
            zzbv.f();
            bitmapG = zzakk.G(this.f5192l.f5313i);
        } else {
            bitmapG = null;
        }
        this.f5244w = zzbv.z().b(bitmapG);
        if (((Boolean) zzkb.g().c(zznk.G2)).booleanValue() && bitmapG != null) {
            new h(this, this.f5244w).i();
            return;
        }
        boolean z8 = this.f5192l.P;
        boolean zC8 = c8();
        boolean z9 = this.f5247z;
        zzajh zzajhVar5 = this.f5192l.f5320p;
        zzaq zzaqVar = new zzaq(z8, zC8, false, 0.0f, -1, z9, zzajhVar5.O, zzajhVar5.R);
        int requestedOrientation = this.f5192l.f5320p.f7931b.getRequestedOrientation();
        if (requestedOrientation == -1) {
            requestedOrientation = this.f5192l.f5320p.f7937h;
        }
        int i8 = requestedOrientation;
        zzbw zzbwVar3 = this.f5192l;
        zzajh zzajhVar6 = zzbwVar3.f5320p;
        AdOverlayInfoParcel adOverlayInfoParcel = new AdOverlayInfoParcel(this, this, this, zzajhVar6.f7931b, i8, zzbwVar3.f5315k, zzajhVar6.D, zzaqVar);
        zzbv.d();
        zzl.a(this.f5192l.f5313i, adOverlayInfoParcel, true);
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    public final boolean t7(zzjj zzjjVar, zznx zznxVar) {
        if (this.f5192l.f5320p != null) {
            zzane.i("An interstitial is already loading. Aborting.");
            return false;
        }
        if (this.A == null && zza.s7(zzjjVar) && zzbv.C().y(this.f5192l.f5313i) && !TextUtils.isEmpty(this.f5192l.f5312h)) {
            zzbw zzbwVar = this.f5192l;
            this.A = new zzaix(zzbwVar.f5313i, zzbwVar.f5312h);
        }
        return super.t7(zzjjVar, zznxVar);
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void w7() {
        d8();
        super.w7();
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.overlay.zzn
    public final void y5() {
        super.y5();
        this.f5194n.g(this.f5192l.f5320p);
        zzaix zzaixVar = this.A;
        if (zzaixVar != null) {
            zzaixVar.c(false);
        }
        C7();
    }

    @Override // com.google.android.gms.ads.internal.zzi, com.google.android.gms.ads.internal.zza
    protected final void z7() {
        zzaej zzaejVar;
        zzbw zzbwVar = this.f5192l;
        zzajh zzajhVar = zzbwVar.f5320p;
        zzaqw zzaqwVar = zzajhVar != null ? zzajhVar.f7931b : null;
        zzaji zzajiVar = zzbwVar.f5321q;
        if (zzajiVar != null && (zzaejVar = zzajiVar.f7957b) != null && zzaejVar.f7633a0 && zzaqwVar != null && zzbv.v().d(this.f5192l.f5313i)) {
            zzang zzangVar = this.f5192l.f5315k;
            int i8 = zzangVar.f8153h;
            int i9 = zzangVar.f8154i;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i8);
            sb.append(".");
            sb.append(i9);
            IObjectWrapper iObjectWrapperB = zzbv.v().b(sb.toString(), zzaqwVar.getWebView(), "", "javascript", D7());
            this.f5197q = iObjectWrapperB;
            if (iObjectWrapperB != null && zzaqwVar.getView() != null) {
                zzbv.v().c(this.f5197q, zzaqwVar.getView());
                zzbv.v().f(this.f5197q);
            }
        }
        super.z7();
        this.f5243v = true;
    }
}
