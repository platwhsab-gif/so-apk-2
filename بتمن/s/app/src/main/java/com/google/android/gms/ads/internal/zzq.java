package com.google.android.gms.ads.internal;

import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaef;
import com.google.android.gms.internal.ads.zzaej;
import com.google.android.gms.internal.ads.zzaig;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzlo;
import com.google.android.gms.internal.ads.zzod;
import com.google.android.gms.internal.ads.zzoo;
import com.google.android.gms.internal.ads.zzoq;
import com.google.android.gms.internal.ads.zzov;
import com.google.android.gms.internal.ads.zzox;
import com.google.android.gms.internal.ads.zzoy;
import com.google.android.gms.internal.ads.zzoz;
import com.google.android.gms.internal.ads.zzpa;
import com.google.android.gms.internal.ads.zzqs;
import com.google.android.gms.internal.ads.zzrc;
import com.google.android.gms.internal.ads.zzrf;
import com.google.android.gms.internal.ads.zzri;
import com.google.android.gms.internal.ads.zzwx;
import com.google.android.gms.internal.ads.zzwy;
import com.google.android.gms.internal.ads.zzxn;
import com.google.android.gms.internal.ads.zzxq;
import com.google.android.gms.internal.ads.zzxz;
import com.google.android.gms.internal.ads.zzyc;
import com.google.android.gms.internal.ads.zzyf;
import java.util.List;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzq extends zzd implements zzpa {

    /* renamed from: u, reason: collision with root package name */
    private boolean f5337u;

    /* renamed from: v, reason: collision with root package name */
    private zzajh f5338v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5339w;

    public zzq(Context context, zzw zzwVar, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar) {
        super(context, zzjnVar, str, zzxnVar, zzangVar, zzwVar);
        this.f5339w = false;
    }

    private static zzajh T7(zzaji zzajiVar, int i8) {
        zzaef zzaefVar = zzajiVar.f7956a;
        zzjj zzjjVar = zzaefVar.f7587i;
        zzaej zzaejVar = zzajiVar.f7957b;
        List<String> list = zzaejVar.f7641k;
        List<String> list2 = zzaejVar.f7643m;
        List<String> list3 = zzaejVar.f7647q;
        int i9 = zzaejVar.f7649s;
        long j8 = zzaejVar.f7648r;
        String str = zzaefVar.f7594o;
        boolean z8 = zzaejVar.f7645o;
        zzwy zzwyVar = zzajiVar.f7958c;
        long j9 = zzaejVar.f7646p;
        zzjn zzjnVar = zzajiVar.f7959d;
        long j10 = zzaejVar.f7644n;
        long j11 = zzajiVar.f7961f;
        long j12 = zzajiVar.f7962g;
        String str2 = zzaejVar.f7652v;
        JSONObject jSONObject = zzajiVar.f7963h;
        zzaig zzaigVar = zzaejVar.J;
        List<String> list4 = zzaejVar.K;
        return new zzajh(zzjjVar, null, list, i8, list2, list3, i9, j8, str, z8, null, null, null, zzwyVar, null, j9, zzjnVar, j10, j11, j12, str2, jSONObject, null, zzaigVar, list4, list4, zzaejVar.M, zzaejVar.N, null, zzaejVar.Q, zzaejVar.U, zzajiVar.f7964i, zzaejVar.Y, zzajiVar.f7965j, zzaejVar.f7633a0, zzaejVar.f7634b0, zzaejVar.f7635c0, zzaejVar.f7636d0);
    }

    private final void U7(zzov zzovVar) {
        zzakk.f8052h.post(new r0(this, zzovVar));
    }

    private final boolean W7(zzajh zzajhVar, zzajh zzajhVar2) {
        m.g<String, zzrf> gVar;
        Handler handler;
        Runnable t0Var;
        zzov zzovVar;
        Z7(null);
        if (this.f5192l.f()) {
            try {
                zzxq zzxqVar = zzajhVar2.f7946q;
                zzyf zzyfVarN6 = zzxqVar != null ? zzxqVar.n6() : null;
                zzxq zzxqVar2 = zzajhVar2.f7946q;
                zzxz zzxzVarH4 = zzxqVar2 != null ? zzxqVar2.H4() : null;
                zzxq zzxqVar3 = zzajhVar2.f7946q;
                zzyc zzycVarU5 = zzxqVar3 != null ? zzxqVar3.u5() : null;
                zzxq zzxqVar4 = zzajhVar2.f7946q;
                zzqs zzqsVarU2 = zzxqVar4 != null ? zzxqVar4.u2() : null;
                String strQ7 = zzd.Q7(zzajhVar2);
                if (zzyfVarN6 != null && this.f5192l.f5330z != null) {
                    zzovVar = new zzov(zzyfVarN6.b(), zzyfVarN6.a(), zzyfVarN6.f(), zzyfVarN6.m() != null ? zzyfVarN6.m() : null, zzyfVarN6.d(), zzyfVarN6.t(), zzyfVarN6.o(), zzyfVarN6.u(), zzyfVarN6.k(), null, zzyfVarN6.getVideoController(), zzyfVarN6.N() != null ? (View) ObjectWrapper.T(zzyfVarN6.N()) : null, zzyfVarN6.c(), strQ7, zzyfVarN6.getExtras());
                    zzbw zzbwVar = this.f5192l;
                    zzovVar.h7(new zzoy(zzbwVar.f5313i, this, zzbwVar.f5314j, zzyfVarN6, zzovVar));
                } else {
                    if (zzxzVarH4 == null || this.f5192l.f5330z == null) {
                        if (zzxzVarH4 != null && this.f5192l.f5328x != null) {
                            zzoo zzooVar = new zzoo(zzxzVarH4.b(), zzxzVarH4.a(), zzxzVarH4.f(), zzxzVarH4.m() != null ? zzxzVarH4.m() : null, zzxzVarH4.d(), zzxzVarH4.o(), zzxzVarH4.u(), zzxzVarH4.k(), null, zzxzVarH4.getExtras(), zzxzVarH4.getVideoController(), zzxzVarH4.N() != null ? (View) ObjectWrapper.T(zzxzVarH4.N()) : null, zzxzVarH4.c(), strQ7);
                            zzbw zzbwVar2 = this.f5192l;
                            zzooVar.h7(new zzoy(zzbwVar2.f5313i, this, zzbwVar2.f5314j, zzxzVarH4, zzooVar));
                            handler = zzakk.f8052h;
                            t0Var = new s0(this, zzooVar);
                        } else if (zzycVarU5 != null && this.f5192l.f5330z != null) {
                            zzov zzovVar2 = new zzov(zzycVarU5.b(), zzycVarU5.a(), zzycVarU5.f(), zzycVarU5.W0() != null ? zzycVarU5.W0() : null, zzycVarU5.d(), zzycVarU5.t(), -1.0d, null, null, null, zzycVarU5.getVideoController(), zzycVarU5.N() != null ? (View) ObjectWrapper.T(zzycVarU5.N()) : null, zzycVarU5.c(), strQ7, zzycVarU5.getExtras());
                            zzbw zzbwVar3 = this.f5192l;
                            zzyc zzycVar = zzycVarU5;
                            zzovVar = zzovVar2;
                            zzovVar.h7(new zzoy(zzbwVar3.f5313i, this, zzbwVar3.f5314j, zzycVar, zzovVar2));
                        } else {
                            if (zzycVarU5 == null || this.f5192l.f5329y == null) {
                                if (zzqsVarU2 != null && (gVar = this.f5192l.B) != null && gVar.get(zzqsVarU2.y()) != null) {
                                    zzakk.f8052h.post(new u0(this, zzqsVarU2));
                                    return super.r7(zzajhVar, zzajhVar2);
                                }
                                zzane.i("No matching mapper/listener for retrieved native ad template.");
                                I7(0);
                                return false;
                            }
                            zzoq zzoqVar = new zzoq(zzycVarU5.b(), zzycVarU5.a(), zzycVarU5.f(), zzycVarU5.W0() != null ? zzycVarU5.W0() : null, zzycVarU5.d(), zzycVarU5.t(), null, zzycVarU5.getExtras(), zzycVarU5.getVideoController(), zzycVarU5.N() != null ? (View) ObjectWrapper.T(zzycVarU5.N()) : null, zzycVarU5.c(), strQ7);
                            zzbw zzbwVar4 = this.f5192l;
                            zzoqVar.h7(new zzoy(zzbwVar4.f5313i, this, zzbwVar4.f5314j, zzycVarU5, zzoqVar));
                            handler = zzakk.f8052h;
                            t0Var = new t0(this, zzoqVar);
                        }
                        handler.post(t0Var);
                        return super.r7(zzajhVar, zzajhVar2);
                    }
                    zzovVar = new zzov(zzxzVarH4.b(), zzxzVarH4.a(), zzxzVarH4.f(), zzxzVarH4.m() != null ? zzxzVarH4.m() : null, zzxzVarH4.d(), null, zzxzVarH4.o(), zzxzVarH4.u(), zzxzVarH4.k(), null, zzxzVarH4.getVideoController(), zzxzVarH4.N() != null ? (View) ObjectWrapper.T(zzxzVarH4.N()) : null, zzxzVarH4.c(), strQ7, zzxzVarH4.getExtras());
                    zzbw zzbwVar5 = this.f5192l;
                    zzovVar.h7(new zzoy(zzbwVar5.f5313i, this, zzbwVar5.f5314j, zzxzVarH4, zzovVar));
                }
                U7(zzovVar);
                return super.r7(zzajhVar, zzajhVar2);
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        } else {
            zzane.i("Native ad does not have custom rendering mode.");
        }
        I7(0);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean X7(zzajh zzajhVar, zzajh zzajhVar2) {
        View viewK = zzas.k(zzajhVar2);
        if (viewK == null) {
            return false;
        }
        View nextView = this.f5192l.f5316l.getNextView();
        if (nextView != 0) {
            if (nextView instanceof zzaqw) {
                ((zzaqw) nextView).destroy();
            }
            this.f5192l.f5316l.removeView(nextView);
        }
        if (!zzas.m(zzajhVar2)) {
            try {
                H7(viewK);
            } catch (Throwable th) {
                zzbv.j().g(th, "AdLoaderManager.swapBannerViews");
                zzane.e("Could not add mediation view to view hierarchy.", th);
                return false;
            }
        }
        if (this.f5192l.f5316l.getChildCount() > 1) {
            this.f5192l.f5316l.showNext();
        }
        if (zzajhVar != null) {
            View nextView2 = this.f5192l.f5316l.getNextView();
            if (nextView2 != null) {
                this.f5192l.f5316l.removeView(nextView2);
            }
            this.f5192l.e();
        }
        this.f5192l.f5316l.setMinimumWidth(Z0().f9320l);
        this.f5192l.f5316l.setMinimumHeight(Z0().f9317i);
        this.f5192l.f5316l.requestLayout();
        this.f5192l.f5316l.setVisibility(0);
        return true;
    }

    private final zzwy Y7() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || !zzajhVar.f7944o) {
            return null;
        }
        return zzajhVar.f7948s;
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void A() {
        if (!this.f5339w) {
            throw new IllegalStateException("Native Ad does not support resume().");
        }
        super.A();
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void E0() {
        zzane.g("#005 Unexpected call to an abstract (unimplemented) method.", null);
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzwz
    public final void M5() {
        zzwx zzwxVar;
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || !"com.google.ads.mediation.admob.AdMobAdapter".equals(zzajhVar.f7947r) || (zzwxVar = this.f5192l.f5320p.f7945p) == null || !zzwxVar.b()) {
            super.M5();
        } else {
            V3();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzd
    protected final boolean N7(zzjj zzjjVar, zzajh zzajhVar, boolean z8) {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final boolean P6(zzjj zzjjVar) {
        zzjj zzjjVar2 = zzjjVar;
        List<Integer> list = this.f5192l.G;
        if (list != null && list.size() == 1 && this.f5192l.G.get(0).intValue() == 2) {
            zzane.a("Requesting only banner Ad from AdLoader or calling loadAd on returned banner is not yet supported");
            I7(0);
            return false;
        }
        if (this.f5192l.F == null) {
            return super.P6(zzjjVar);
        }
        if (zzjjVar2.f9286n != this.f5337u) {
            zzjjVar2 = new zzjj(zzjjVar2.f9279g, zzjjVar2.f9280h, zzjjVar2.f9281i, zzjjVar2.f9282j, zzjjVar2.f9283k, zzjjVar2.f9284l, zzjjVar2.f9285m, zzjjVar2.f9286n || this.f5337u, zzjjVar2.f9287o, zzjjVar2.f9288p, zzjjVar2.f9289q, zzjjVar2.f9290r, zzjjVar2.f9291s, zzjjVar2.f9292t, zzjjVar2.f9293u, zzjjVar2.f9294v, zzjjVar2.f9295w, zzjjVar2.f9296x);
        }
        return super.P6(zzjjVar2);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void T1(boolean z8) {
        Preconditions.f("setManualImpressionsEnabled must be called from the main thread.");
        this.f5337u = z8;
    }

    protected final void V7(IObjectWrapper iObjectWrapper) {
        Object objT = iObjectWrapper != null ? ObjectWrapper.T(iObjectWrapper) : null;
        if (objT instanceof zzoz) {
            ((zzoz) objT).P0();
        }
        super.P7(this.f5192l.f5320p, false);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final boolean X3() {
        if (Y7() != null) {
            return Y7().f9933p;
        }
        return false;
    }

    public final void Z7(List<String> list) {
        Preconditions.f("setNativeTemplates must be called on the main UI thread.");
        this.f5192l.L = list;
    }

    public final void a8(List<Integer> list) {
        Preconditions.f("setAllowedAdTypes must be called on the main UI thread.");
        this.f5192l.G = list;
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final zzrc b6(String str) {
        Preconditions.f("getOnCustomClickListener must be called on the main UI thread.");
        return this.f5192l.A.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void c5(zzoz zzozVar) {
        zzane.g("#005 Unexpected call to an abstract (unimplemented) method.", null);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final zzlo getVideoController() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void k3() {
        zzane.g("#005 Unexpected call to an abstract (unimplemented) method.", null);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void m5(View view) {
        zzane.g("#005 Unexpected call to an abstract (unimplemented) method.", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // com.google.android.gms.ads.internal.zza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o7(com.google.android.gms.internal.ads.zzaji r11, com.google.android.gms.internal.ads.zznx r12) {
        /*
            r10 = this;
            r0 = 0
            r10.f5338v = r0
            int r0 = r11.f7960e
            r1 = 0
            r2 = -2
            if (r0 == r2) goto L10
            com.google.android.gms.internal.ads.zzajh r0 = T7(r11, r0)
        Ld:
            r10.f5338v = r0
            goto L20
        L10:
            com.google.android.gms.internal.ads.zzaej r0 = r11.f7957b
            boolean r0 = r0.f7645o
            if (r0 != 0) goto L20
            java.lang.String r0 = "partialAdState is not mediation"
            com.google.android.gms.internal.ads.zzane.i(r0)
            com.google.android.gms.internal.ads.zzajh r0 = T7(r11, r1)
            goto Ld
        L20:
            com.google.android.gms.internal.ads.zzajh r0 = r10.f5338v
            if (r0 == 0) goto L2f
            android.os.Handler r11 = com.google.android.gms.internal.ads.zzakk.f8052h
            com.google.android.gms.ads.internal.q0 r12 = new com.google.android.gms.ads.internal.q0
            r12.<init>(r10)
            r11.post(r12)
            return
        L2f:
            com.google.android.gms.internal.ads.zzjn r0 = r11.f7959d
            if (r0 == 0) goto L37
            com.google.android.gms.ads.internal.zzbw r2 = r10.f5192l
            r2.f5319o = r0
        L37:
            com.google.android.gms.ads.internal.zzbw r0 = r10.f5192l
            r0.O = r1
            com.google.android.gms.ads.internal.zzbv.e()
            com.google.android.gms.ads.internal.zzbw r1 = r10.f5192l
            android.content.Context r2 = r1.f5313i
            com.google.android.gms.internal.ads.zzci r5 = r1.f5314j
            r6 = 0
            com.google.android.gms.internal.ads.zzxn r7 = r10.f5334s
            r3 = r10
            r4 = r11
            r8 = r10
            r9 = r12
            com.google.android.gms.internal.ads.zzalc r11 = com.google.android.gms.internal.ads.zzabl.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.f5318n = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.zzq.o7(com.google.android.gms.internal.ads.zzaji, com.google.android.gms.internal.ads.zznx):void");
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void pause() {
        if (!this.f5339w) {
            throw new IllegalStateException("Native Ad does not support pause().");
        }
        super.pause();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final boolean r7(com.google.android.gms.internal.ads.zzajh r5, com.google.android.gms.internal.ads.zzajh r6) {
        /*
            r4 = this;
            com.google.android.gms.ads.internal.zzbw r0 = r4.f5192l
            boolean r0 = r0.f()
            if (r0 == 0) goto L91
            boolean r0 = r6.f7944o
            r1 = 0
            if (r0 != 0) goto L16
            r4.I7(r1)
            java.lang.String r5 = "newState is not mediation."
        L12:
            com.google.android.gms.internal.ads.zzane.i(r5)
            return r1
        L16:
            com.google.android.gms.internal.ads.zzwx r0 = r6.f7945p
            r2 = 1
            if (r0 == 0) goto L64
            boolean r0 = r0.a()
            if (r0 == 0) goto L64
            com.google.android.gms.ads.internal.zzbw r0 = r4.f5192l
            boolean r0 = r0.f()
            if (r0 == 0) goto L38
            com.google.android.gms.ads.internal.zzbw r0 = r4.f5192l
            com.google.android.gms.ads.internal.zzbx r0 = r0.f5316l
            if (r0 == 0) goto L38
            com.google.android.gms.internal.ads.zzald r0 = r0.a()
            java.lang.String r3 = r6.D
            r0.i(r3)
        L38:
            boolean r0 = super.r7(r5, r6)
            if (r0 != 0) goto L40
        L3e:
            r5 = 0
            goto L5e
        L40:
            com.google.android.gms.ads.internal.zzbw r0 = r4.f5192l
            boolean r0 = r0.f()
            if (r0 == 0) goto L52
            boolean r5 = r4.X7(r5, r6)
            if (r5 != 0) goto L52
            r4.I7(r1)
            goto L3e
        L52:
            com.google.android.gms.ads.internal.zzbw r5 = r4.f5192l
            boolean r5 = r5.g()
            if (r5 != 0) goto L5d
            super.L7(r6, r1)
        L5d:
            r5 = 1
        L5e:
            if (r5 != 0) goto L61
            return r1
        L61:
            r4.f5339w = r2
            goto L75
        L64:
            com.google.android.gms.internal.ads.zzwx r0 = r6.f7945p
            if (r0 == 0) goto L8b
            boolean r0 = r0.b()
            if (r0 == 0) goto L8b
            boolean r5 = r4.W7(r5, r6)
            if (r5 != 0) goto L75
            return r1
        L75:
            java.util.ArrayList r5 = new java.util.ArrayList
            java.lang.Integer[] r6 = new java.lang.Integer[r2]
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r1] = r0
            java.util.List r6 = java.util.Arrays.asList(r6)
            r5.<init>(r6)
            r4.a8(r5)
            return r2
        L8b:
            r4.I7(r1)
            java.lang.String r5 = "Response is neither banner nor native."
            goto L12
        L91:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "AdLoader API does not support custom rendering."
            r5.<init>(r6)
            goto L9a
        L99:
            throw r5
        L9a:
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.zzq.r7(com.google.android.gms.internal.ads.zzajh, com.google.android.gms.internal.ads.zzajh):boolean");
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() {
        throw new IllegalStateException("Interstitial is not supported by AdLoaderManager.");
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzwz
    public final void v1() {
        zzwx zzwxVar;
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || !"com.google.ads.mediation.admob.AdMobAdapter".equals(zzajhVar.f7947r) || (zzwxVar = this.f5192l.f5320p.f7945p) == null || !zzwxVar.b()) {
            super.v1();
        } else {
            s1();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void x0() {
        zzane.g("#005 Unexpected call to an abstract (unimplemented) method.", null);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final boolean y1() {
        if (Y7() != null) {
            return Y7().f9934q;
        }
        return false;
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void y2(zzod zzodVar) {
        throw new IllegalStateException("CustomRendering is not supported by AdLoaderManager.");
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void y3(zzox zzoxVar) {
        zzane.g("#005 Unexpected call to an abstract (unimplemented) method.", null);
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void z7() {
        zzwx zzwxVar;
        zzbw zzbwVar;
        zzri zzriVar;
        super.z7();
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || (zzwxVar = zzajhVar.f7945p) == null || !zzwxVar.a() || (zzriVar = (zzbwVar = this.f5192l).F) == null) {
            return;
        }
        try {
            zzriVar.r1(this, ObjectWrapper.Z(zzbwVar.f5313i));
            super.P7(this.f5192l.f5320p, false);
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
