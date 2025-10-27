package com.google.android.gms.ads.internal;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaaw;
import com.google.android.gms.internal.ads.zzabl;
import com.google.android.gms.internal.ads.zzacm;
import com.google.android.gms.internal.ads.zzacq;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzaki;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzanz;
import com.google.android.gms.internal.ads.zzaoj;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarg;
import com.google.android.gms.internal.ads.zzes;
import com.google.android.gms.internal.ads.zzev;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzlo;
import com.google.android.gms.internal.ads.zzlr;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzod;
import com.google.android.gms.internal.ads.zzoo;
import com.google.android.gms.internal.ads.zzoq;
import com.google.android.gms.internal.ads.zzov;
import com.google.android.gms.internal.ads.zzox;
import com.google.android.gms.internal.ads.zzoz;
import com.google.android.gms.internal.ads.zzpa;
import com.google.android.gms.internal.ads.zzpb;
import com.google.android.gms.internal.ads.zzpd;
import com.google.android.gms.internal.ads.zzpl;
import com.google.android.gms.internal.ads.zzqs;
import com.google.android.gms.internal.ads.zzrc;
import com.google.android.gms.internal.ads.zzrf;
import com.google.android.gms.internal.ads.zzwy;
import com.google.android.gms.internal.ads.zzxn;
import com.google.android.gms.internal.ads.zzxq;
import com.google.android.gms.internal.ads.zzxz;
import com.google.android.gms.internal.ads.zzyc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzbc extends zzd implements zzpa {
    private int A;
    private zzacm B;
    private final String C;

    /* renamed from: u, reason: collision with root package name */
    private final Object f5263u;

    /* renamed from: v, reason: collision with root package name */
    @VisibleForTesting
    private boolean f5264v;

    /* renamed from: w, reason: collision with root package name */
    private zzaoj<zzpb> f5265w;

    /* renamed from: x, reason: collision with root package name */
    private zzaqw f5266x;

    /* renamed from: y, reason: collision with root package name */
    private zzaqw f5267y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f5268z;

    public zzbc(Context context, zzw zzwVar, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar) {
        this(context, zzwVar, zzjnVar, str, zzxnVar, zzangVar, false);
    }

    public zzbc(Context context, zzw zzwVar, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar, boolean z8) {
        super(context, zzjnVar, str, zzxnVar, zzangVar, zzwVar);
        this.f5263u = new Object();
        this.f5265w = new zzaoj<>();
        this.A = 1;
        this.C = UUID.randomUUID().toString();
        this.f5264v = z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzov T7(zzpb zzpbVar) {
        zzov zzovVar;
        IObjectWrapper iObjectWrapperR;
        Object objT = null;
        if (zzpbVar instanceof zzoq) {
            zzoq zzoqVar = (zzoq) zzpbVar;
            zzovVar = new zzov(zzoqVar.b(), zzoqVar.a(), zzoqVar.f(), zzoqVar.W0(), zzoqVar.d(), zzoqVar.t(), -1.0d, null, null, zzoqVar.d4(), zzoqVar.getVideoController(), zzoqVar.K1(), zzoqVar.c(), zzoqVar.g(), zzoqVar.getExtras());
            if (zzoqVar.r() != null) {
                iObjectWrapperR = zzoqVar.r();
                objT = ObjectWrapper.T(iObjectWrapperR);
            }
        } else if (zzpbVar instanceof zzoo) {
            zzoo zzooVar = (zzoo) zzpbVar;
            zzovVar = new zzov(zzooVar.b(), zzooVar.a(), zzooVar.f(), zzooVar.m(), zzooVar.d(), null, zzooVar.o(), zzooVar.u(), zzooVar.k(), zzooVar.d4(), zzooVar.getVideoController(), zzooVar.K1(), zzooVar.c(), zzooVar.g(), zzooVar.getExtras());
            if (zzooVar.r() != null) {
                iObjectWrapperR = zzooVar.r();
                objT = ObjectWrapper.T(iObjectWrapperR);
            }
        } else {
            zzovVar = null;
        }
        if (objT instanceof zzpd) {
            zzovVar.h7((zzpd) objT);
        }
        return zzovVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V7(zzbw zzbwVar, zzbw zzbwVar2) {
        if (zzbwVar2.f5328x == null) {
            zzbwVar2.f5328x = zzbwVar.f5328x;
        }
        if (zzbwVar2.f5329y == null) {
            zzbwVar2.f5329y = zzbwVar.f5329y;
        }
        if (zzbwVar2.A == null) {
            zzbwVar2.A = zzbwVar.A;
        }
        if (zzbwVar2.B == null) {
            zzbwVar2.B = zzbwVar.B;
        }
        if (zzbwVar2.D == null) {
            zzbwVar2.D = zzbwVar.D;
        }
        if (zzbwVar2.C == null) {
            zzbwVar2.C = zzbwVar.C;
        }
        if (zzbwVar2.L == null) {
            zzbwVar2.L = zzbwVar.L;
        }
        if (zzbwVar2.f5322r == null) {
            zzbwVar2.f5322r = zzbwVar.f5322r;
        }
        if (zzbwVar2.M == null) {
            zzbwVar2.M = zzbwVar.M;
        }
        if (zzbwVar2.f5323s == null) {
            zzbwVar2.f5323s = zzbwVar.f5323s;
        }
        if (zzbwVar2.f5324t == null) {
            zzbwVar2.f5324t = zzbwVar.f5324t;
        }
        if (zzbwVar2.f5319o == null) {
            zzbwVar2.f5319o = zzbwVar.f5319o;
        }
        if (zzbwVar2.f5320p == null) {
            zzbwVar2.f5320p = zzbwVar.f5320p;
        }
        if (zzbwVar2.f5321q == null) {
            zzbwVar2.f5321q = zzbwVar.f5321q;
        }
    }

    private final void W7(zzoo zzooVar) {
        zzakk.f8052h.post(new u(this, zzooVar));
    }

    private final void X7(zzoq zzoqVar) {
        zzakk.f8052h.post(new w(this, zzoqVar));
    }

    private final void Y7(zzov zzovVar) {
        zzakk.f8052h.post(new v(this, zzovVar));
    }

    private final boolean b8() {
        zzajh zzajhVar = this.f5192l.f5320p;
        return zzajhVar != null && zzajhVar.Q;
    }

    private final zzwy c8() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || !zzajhVar.f7944o) {
            return null;
        }
        return zzajhVar.f7948s;
    }

    private final void l8() {
        zzacm zzacmVarF8 = f8();
        if (zzacmVarF8 != null) {
            zzacmVarF8.U();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void A() {
        throw new IllegalStateException("Native Ad DOES NOT support resume().");
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void E0() {
        super.C7();
        zzaqw zzaqwVar = this.f5267y;
        if (zzaqwVar != null) {
            zzaqwVar.destroy();
            this.f5267y = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void F7(int i8, boolean z8) {
        l8();
        super.F7(i8, z8);
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void I7(int i8) {
        F7(i8, false);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final String M0() {
        return this.f5192l.f5312h;
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzwz
    public final void M5() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || !"com.google.ads.mediation.admob.AdMobAdapter".equals(zzajhVar.f7947r)) {
            super.M5();
        } else {
            V3();
        }
    }

    @Override // com.google.android.gms.ads.internal.zzd
    protected final boolean N7(zzjj zzjjVar, zzajh zzajhVar, boolean z8) {
        return this.f5191k.h();
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void S6(zzaaw zzaawVar) {
        throw new IllegalStateException("In App Purchase is NOT supported by NativeAdManager.");
    }

    public final String S7() {
        return this.C;
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzwz
    public final void W3() {
        zzlr zzlrVarA1;
        zzxq zzxqVar = this.f5192l.f5320p.f7946q;
        if (zzxqVar == null) {
            super.W3();
            return;
        }
        zzlo videoController = null;
        try {
            zzxz zzxzVarH4 = zzxqVar.H4();
            if (zzxzVarH4 != null) {
                videoController = zzxzVarH4.getVideoController();
            } else {
                zzyc zzycVarU5 = zzxqVar.u5();
                if (zzycVarU5 != null) {
                    videoController = zzycVarU5.getVideoController();
                } else {
                    zzqs zzqsVarU2 = zzxqVar.u2();
                    if (zzqsVarU2 != null) {
                        videoController = zzqsVarU2.getVideoController();
                    }
                }
            }
            if (videoController == null || (zzlrVarA1 = videoController.A1()) == null) {
                return;
            }
            zzlrVarA1.s0();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final boolean X3() {
        if (c8() != null) {
            return c8().f9933p;
        }
        return false;
    }

    protected final void a8(IObjectWrapper iObjectWrapper) {
        Object objT = iObjectWrapper != null ? ObjectWrapper.T(iObjectWrapper) : null;
        if (objT instanceof zzoz) {
            ((zzoz) objT).P0();
        }
        super.P7(this.f5192l.f5320p, false);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final zzrc b6(String str) {
        Preconditions.f("getOnCustomClickListener must be called on the main UI thread.");
        m.g<String, zzrc> gVar = this.f5192l.A;
        if (gVar == null) {
            return null;
        }
        return gVar.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void c5(zzoz zzozVar) {
        if (this.f5192l.f5320p.f7940k != null) {
            zzes zzesVarV = zzbv.j().v();
            zzbw zzbwVar = this.f5192l;
            zzesVarV.e(zzbwVar.f5319o, zzbwVar.f5320p, new zzev(zzozVar), null);
        }
    }

    public final void d8(List<String> list) {
        Preconditions.f("setNativeTemplates must be called on the main UI thread.");
        this.f5192l.L = list;
    }

    final void e8() throws zzarg {
        synchronized (this.f5263u) {
            zzakb.l("Initializing webview native ads utills");
            zzbw zzbwVar = this.f5192l;
            this.B = new zzacq(zzbwVar.f5313i, this, this.C, zzbwVar.f5314j, zzbwVar.f5315k);
        }
    }

    public final zzacm f8() {
        zzacm zzacmVar;
        synchronized (this.f5263u) {
            zzacmVar = this.B;
        }
        return zzacmVar;
    }

    protected final Future<zzpb> g8() {
        return this.f5265w;
    }

    public final void h8() {
        if (this.f5192l.f5320p == null || this.f5266x == null) {
            this.f5268z = true;
            zzane.i("Request to enable ActiveView before adState is available.");
        } else {
            zzes zzesVarV = zzbv.j().v();
            zzbw zzbwVar = this.f5192l;
            zzesVarV.d(zzbwVar.f5319o, zzbwVar.f5320p, this.f5266x.getView(), this.f5266x);
            this.f5268z = false;
        }
    }

    public final void i8() {
        this.f5268z = false;
        if (this.f5192l.f5320p == null || this.f5266x == null) {
            zzane.i("Request to enable ActiveView before adState is available.");
        } else {
            zzbv.j().v().g(this.f5192l.f5320p);
        }
    }

    public final m.g<String, zzrf> j8() {
        Preconditions.f("getOnCustomTemplateAdLoadedListeners must be called on the main UI thread.");
        return this.f5192l.B;
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void k3() {
        zzaqw zzaqwVar = this.f5266x;
        if (zzaqwVar != null) {
            zzaqwVar.destroy();
            this.f5266x = null;
        }
    }

    public final void k8() {
        zzpl zzplVar;
        zzaqw zzaqwVar = this.f5266x;
        if (zzaqwVar == null || zzaqwVar.r0() == null || (zzplVar = this.f5192l.C) == null || zzplVar.f9747l == null) {
            return;
        }
        this.f5266x.r0().p7(this.f5192l.C.f9747l);
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void m5(View view) {
        if (this.f5197q != null) {
            zzbv.v().c(this.f5197q, view);
        }
    }

    public final void m8(zzaqw zzaqwVar) {
        this.f5266x = zzaqwVar;
    }

    public final void n8(zzaqw zzaqwVar) {
        this.f5267y = zzaqwVar;
    }

    @Override // com.google.android.gms.ads.internal.zza
    public final void o7(zzaji zzajiVar, zznx zznxVar) {
        zzjn zzjnVar = zzajiVar.f7959d;
        if (zzjnVar != null) {
            this.f5192l.f5319o = zzjnVar;
        }
        if (zzajiVar.f7960e != -2) {
            zzakk.f8052h.post(new r(this, zzajiVar));
            return;
        }
        int i8 = zzajiVar.f7956a.f7581e0;
        if (i8 == 1) {
            zzbw zzbwVar = this.f5192l;
            zzbwVar.O = 0;
            zzbv.e();
            zzbw zzbwVar2 = this.f5192l;
            zzbwVar.f5318n = zzabl.a(zzbwVar2.f5313i, this, zzajiVar, zzbwVar2.f5314j, null, this.f5334s, this, zznxVar);
            String name = this.f5192l.f5318n.getClass().getName();
            zzane.f(name.length() != 0 ? "AdRenderer: ".concat(name) : new String("AdRenderer: "));
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray jSONArray2 = new JSONObject(zzajiVar.f7957b.f7640j).getJSONArray("slots");
            for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                JSONArray jSONArray3 = jSONArray2.getJSONObject(i9).getJSONArray("ads");
                for (int i10 = 0; i10 < jSONArray3.length(); i10++) {
                    jSONArray.put(jSONArray3.get(i10));
                }
            }
            l8();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < i8; i11++) {
                arrayList.add(zzaki.a(new s(this, i11, jSONArray, i8, zzajiVar)));
            }
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                try {
                    zzakk.f8052h.post(new t(this, (zzpb) ((zzanz) arrayList.get(i12)).get(((Long) zzkb.g().c(zznk.f9529o2)).longValue(), TimeUnit.MILLISECONDS), i12, arrayList));
                } catch (InterruptedException e8) {
                    zzane.e("", e8);
                    Thread.currentThread().interrupt();
                } catch (CancellationException e9) {
                    e = e9;
                    zzane.e("", e);
                } catch (ExecutionException e10) {
                    e = e10;
                    zzane.e("", e);
                } catch (TimeoutException e11) {
                    e = e11;
                    zzane.e("", e);
                }
            }
        } catch (JSONException e12) {
            zzane.e("Malformed native ad response", e12);
            I7(0);
        }
    }

    public final void o8(int i8) {
        Preconditions.f("setMaxNumberOfAds must be called on the main UI thread.");
        this.A = i8;
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void pause() {
        throw new IllegalStateException("Native Ad DOES NOT support pause().");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x02b5  */
    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final boolean r7(com.google.android.gms.internal.ads.zzajh r28, com.google.android.gms.internal.ads.zzajh r29) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.zzbc.r7(com.google.android.gms.internal.ads.zzajh, com.google.android.gms.internal.ads.zzajh):boolean");
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() {
        throw new IllegalStateException("Interstitial is NOT supported by NativeAdManager.");
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    public final boolean t7(zzjj zzjjVar, zznx zznxVar) {
        try {
            e8();
            return super.O7(zzjjVar, zznxVar, this.A);
        } catch (Exception e8) {
            if (!zzane.b(4)) {
                return false;
            }
            Log.i("Ads", "Error initializing webview.", e8);
            return false;
        }
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzwz
    public final void v1() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || !"com.google.ads.mediation.admob.AdMobAdapter".equals(zzajhVar.f7947r)) {
            super.v1();
        } else {
            s1();
        }
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void v7(boolean z8) {
        String str;
        super.v7(z8);
        if (this.f5268z) {
            if (((Boolean) zzkb.g().c(zznk.f9452b3)).booleanValue()) {
                h8();
            }
        }
        if (b8()) {
            zzaqw zzaqwVar = this.f5267y;
            if (zzaqwVar == null && this.f5266x == null) {
                return;
            }
            String str2 = null;
            if (zzaqwVar == null) {
                zzaqwVar = this.f5266x;
                if (zzaqwVar != null) {
                    str2 = "javascript";
                    str = str2;
                } else {
                    zzaqwVar = null;
                    str = null;
                }
            } else {
                str = str2;
            }
            if (zzaqwVar.getWebView() == null || !zzbv.v().d(this.f5192l.f5313i)) {
                return;
            }
            zzang zzangVar = this.f5192l.f5315k;
            int i8 = zzangVar.f8153h;
            int i9 = zzangVar.f8154i;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i8);
            sb.append(".");
            sb.append(i9);
            IObjectWrapper iObjectWrapperB = zzbv.v().b(sb.toString(), zzaqwVar.getWebView(), "", "javascript", str);
            this.f5197q = iObjectWrapperB;
            if (iObjectWrapperB != null) {
                zzbv.v().f(this.f5197q);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void x0() {
        if (b8() && this.f5197q != null) {
            zzaqw zzaqwVar = this.f5267y;
            zzaqw zzaqwVar2 = (zzaqwVar == null && (zzaqwVar = this.f5266x) == null) ? null : zzaqwVar;
            if (zzaqwVar2 != null) {
                zzaqwVar2.d("onSdkImpression", new HashMap());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final boolean y1() {
        if (c8() != null) {
            return c8().f9934q;
        }
        return false;
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void y2(zzod zzodVar) {
        throw new IllegalStateException("CustomRendering is NOT supported by NativeAdManager.");
    }

    @Override // com.google.android.gms.internal.ads.zzpa
    public final void y3(zzox zzoxVar) {
        zzaqw zzaqwVar = this.f5266x;
        if (zzaqwVar != null) {
            zzaqwVar.H5(zzoxVar);
        }
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void z7() {
        v7(false);
    }
}
