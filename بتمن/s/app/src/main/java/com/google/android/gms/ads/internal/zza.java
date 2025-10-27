package com.google.android.gms.ads.internal;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.gmsg.zzb;
import com.google.android.gms.ads.internal.overlay.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaaw;
import com.google.android.gms.internal.ads.zzabc;
import com.google.android.gms.internal.ads.zzabm;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzadj;
import com.google.android.gms.internal.ads.zzaej;
import com.google.android.gms.internal.ads.zzagp;
import com.google.android.gms.internal.ads.zzagx;
import com.google.android.gms.internal.ads.zzahe;
import com.google.android.gms.internal.ads.zzaig;
import com.google.android.gms.internal.ads.zzajb;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzajj;
import com.google.android.gms.internal.ads.zzajs;
import com.google.android.gms.internal.ads.zzaju;
import com.google.android.gms.internal.ads.zzajz;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzalk;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzasi;
import com.google.android.gms.internal.ads.zzes;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzhu;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjk;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzke;
import com.google.android.gms.internal.ads.zzkh;
import com.google.android.gms.internal.ads.zzkt;
import com.google.android.gms.internal.ads.zzkx;
import com.google.android.gms.internal.ads.zzla;
import com.google.android.gms.internal.ads.zzlg;
import com.google.android.gms.internal.ads.zzlo;
import com.google.android.gms.internal.ads.zzlu;
import com.google.android.gms.internal.ads.zzms;
import com.google.android.gms.internal.ads.zzmu;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zznv;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzod;
import com.google.android.gms.internal.ads.zzwx;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public abstract class zza extends zzkt implements zzb, com.google.android.gms.ads.internal.gmsg.zzd, zzt, zzabm, zzadj, zzajs, zzjd {

    /* renamed from: g, reason: collision with root package name */
    protected zznx f5187g;

    /* renamed from: h, reason: collision with root package name */
    protected zznv f5188h;

    /* renamed from: i, reason: collision with root package name */
    private zznv f5189i;

    /* renamed from: l, reason: collision with root package name */
    protected final zzbw f5192l;

    /* renamed from: m, reason: collision with root package name */
    protected transient zzjj f5193m;

    /* renamed from: n, reason: collision with root package name */
    protected final zzes f5194n;

    /* renamed from: q, reason: collision with root package name */
    protected IObjectWrapper f5197q;

    /* renamed from: r, reason: collision with root package name */
    protected final zzw f5198r;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f5190j = false;

    /* renamed from: o, reason: collision with root package name */
    private final Bundle f5195o = new Bundle();

    /* renamed from: p, reason: collision with root package name */
    private boolean f5196p = false;

    /* renamed from: k, reason: collision with root package name */
    protected final zzbl f5191k = new zzbl(this);

    @VisibleForTesting
    zza(zzbw zzbwVar, zzbl zzblVar, zzw zzwVar) {
        this.f5192l = zzbwVar;
        this.f5198r = zzwVar;
        zzbv.f().z(zzbwVar.f5313i);
        zzbv.f().A(zzbwVar.f5313i);
        zzajz.a(zzbwVar.f5313i);
        zzbv.D().a(zzbwVar.f5313i);
        zzbv.j().o(zzbwVar.f5313i, zzbwVar.f5315k);
        zzbv.l().c(zzbwVar.f5313i);
        this.f5194n = zzbv.j().v();
        zzbv.i().c(zzbwVar.f5313i);
        zzbv.F().a(zzbwVar.f5313i);
        if (((Boolean) zzkb.g().c(zznk.f9494i3)).booleanValue()) {
            Timer timer = new Timer();
            timer.schedule(new p(this, new CountDownLatch(((Integer) zzkb.g().c(zznk.f9506k3)).intValue()), timer), 0L, ((Long) zzkb.g().c(zznk.f9500j3)).longValue());
        }
    }

    @VisibleForTesting
    private static long J7(String str) {
        int iIndexOf = str.indexOf("ufe");
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        try {
            return Long.parseLong(str.substring(iIndexOf + 4, iIndexOf2));
        } catch (IndexOutOfBoundsException | NumberFormatException e8) {
            zzane.d("", e8);
            return -1L;
        }
    }

    protected static boolean s7(zzjj zzjjVar) {
        Bundle bundle = zzjjVar.f9291s.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        return bundle == null || !bundle.containsKey("gw");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void A() {
        Preconditions.f("#008 Must be called on the main UI thread.: resume");
    }

    protected final void A7() {
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar == null) {
            return;
        }
        try {
            zzaheVar.z();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    protected final void B7() {
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar == null) {
            return;
        }
        try {
            zzaheVar.B();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    protected final void C7() {
        if (this.f5197q != null) {
            zzbv.v().g(this.f5197q);
            this.f5197q = null;
        }
    }

    public final void D6(zzagx zzagxVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.f5192l.J = zzagxVar;
    }

    protected final String D7() {
        zzaej zzaejVar;
        zzaji zzajiVar = this.f5192l.f5321q;
        if (zzajiVar == null || (zzaejVar = zzajiVar.f7957b) == null) {
            return "javascript";
        }
        String str = zzaejVar.f7636d0;
        if (TextUtils.isEmpty(str)) {
            return "javascript";
        }
        try {
            if (new JSONObject(str).optInt("media_type", -1) == 0) {
                return null;
            }
            return "javascript";
        } catch (JSONException e8) {
            zzane.e("", e8);
            return "javascript";
        }
    }

    protected final List<String> E7(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzajb.c(it.next(), this.f5192l.f5313i));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean F() {
        Preconditions.f("#008 Must be called on the main UI thread.: isLoaded");
        zzbw zzbwVar = this.f5192l;
        return zzbwVar.f5317m == null && zzbwVar.f5318n == null && zzbwVar.f5320p != null;
    }

    protected void F7(int i8, boolean z8) {
        StringBuilder sb = new StringBuilder(30);
        sb.append("Failed to load ad: ");
        sb.append(i8);
        zzane.i(sb.toString());
        this.f5190j = z8;
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.D0(i8);
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar != null) {
            try {
                zzaheVar.e0(i8);
            } catch (RemoteException e9) {
                zzane.g("#007 Could not call remote method.", e9);
            }
        }
    }

    protected boolean G7(zzjj zzjjVar) {
        zzbx zzbxVar = this.f5192l.f5316l;
        if (zzbxVar == null) {
            return false;
        }
        Object parent = zzbxVar.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        return zzbv.f().u(view, view.getContext());
    }

    protected final void H7(View view) {
        zzbx zzbxVar = this.f5192l.f5316l;
        if (zzbxVar != null) {
            zzbxVar.addView(view, zzbv.h().t());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void I(boolean z8) {
        throw new IllegalStateException("#005 Unexpected call to an abstract (unimplemented) method.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void I7(int i8) {
        F7(i8, false);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void J0(zzkx zzkxVar) {
        this.f5192l.f5326v = zzkxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void L1(zzabc zzabcVar, String str) {
        zzane.i("#006 Unexpected call to a deprecated method.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzkh L5() {
        return this.f5192l.f5324t;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public String M0() {
        return this.f5192l.f5312h;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void M1(zzlu zzluVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setIconAdOptions");
        this.f5192l.E = zzluVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public boolean P6(zzjj zzjjVar) {
        String string;
        Preconditions.f("#008 Must be called on the main UI thread.: loadAd");
        zzbv.l().k();
        this.f5195o.clear();
        this.f5196p = false;
        if (((Boolean) zzkb.g().c(zznk.f9528o1)).booleanValue()) {
            zzjjVar = zzjjVar.r();
            if (((Boolean) zzkb.g().c(zznk.f9534p1)).booleanValue()) {
                zzjjVar.f9281i.putBoolean(AdMobAdapter.NEW_BUNDLE, true);
            }
        }
        if (DeviceProperties.b(this.f5192l.f5313i) && zzjjVar.f9289q != null) {
            zzjjVar = new zzjk(zzjjVar).a(null).b();
        }
        zzbw zzbwVar = this.f5192l;
        if (zzbwVar.f5317m != null || zzbwVar.f5318n != null) {
            zzane.i(this.f5193m != null ? "Aborting last ad request since another ad request is already in progress. The current request object will still be cached for future refreshes." : "Loading already in progress, saving this object for future refreshes.");
            this.f5193m = zzjjVar;
            return false;
        }
        zzane.h("Starting ad request.");
        p7(null);
        this.f5188h = this.f5187g.g();
        if (zzjjVar.f9284l) {
            string = "This request is sent from a test device.";
        } else {
            zzkb.b();
            String strL = zzamu.l(this.f5192l.f5313i);
            StringBuilder sb = new StringBuilder(String.valueOf(strL).length() + 71);
            sb.append("Use AdRequest.Builder.addTestDevice(\"");
            sb.append(strL);
            sb.append("\") to get test ads on this device.");
            string = sb.toString();
        }
        zzane.h(string);
        this.f5191k.i(zzjjVar);
        boolean zT7 = t7(zzjjVar, this.f5187g);
        this.f5190j = zT7;
        return zT7;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void R5(zzlg zzlgVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setCorrelationIdProvider");
        this.f5192l.f5327w = zzlgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void S6(zzaaw zzaawVar) {
        zzane.i("#006 Unexpected call to a deprecated method.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void T1(boolean z8) {
        zzane.i("Attempt to call setManualImpressionsEnabled for an unsupported ad type.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzla U4() {
        return this.f5192l.f5325u;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final IObjectWrapper V1() {
        Preconditions.f("#008 Must be called on the main UI thread.: getAdFrame");
        return ObjectWrapper.Z(this.f5192l.f5316l);
    }

    public final void V3() {
        zzane.h("Ad impression.");
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.v0();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    public final void V6() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || TextUtils.isEmpty(zzajhVar.E) || zzajhVar.L || !zzbv.p().l()) {
            return;
        }
        zzane.f("Sending troubleshooting signals to the server.");
        zzalk zzalkVarP = zzbv.p();
        zzbw zzbwVar = this.f5192l;
        zzalkVarP.d(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, zzajhVar.E, zzbwVar.f5312h);
        zzajhVar.L = true;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void W6(zzla zzlaVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setAppEventListener");
        this.f5192l.f5325u = zzlaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzjn Z0() {
        Preconditions.f("#008 Must be called on the main UI thread.: getAdSize");
        if (this.f5192l.f5319o == null) {
            return null;
        }
        return new zzms(this.f5192l.f5319o);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzt
    public final void Z1() {
        x7();
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void Z4(zzke zzkeVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setAdClickListener");
        this.f5192l.f5323s = zzkeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void c6() {
        List<String> list;
        Preconditions.f("#008 Must be called on the main UI thread.: recordManualImpression");
        if (this.f5192l.f5320p == null) {
            zzane.i("Ad state was null when trying to ping manual tracking URLs.");
            return;
        }
        zzane.f("Pinging manual tracking URLs.");
        if (this.f5192l.f5320p.K) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<String> list2 = this.f5192l.f5320p.f7936g;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        zzwx zzwxVar = this.f5192l.f5320p.f7945p;
        if (zzwxVar != null && (list = zzwxVar.f9905i) != null) {
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        zzbv.f();
        zzbw zzbwVar = this.f5192l;
        zzakk.n(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, arrayList);
        this.f5192l.f5320p.K = true;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void destroy() {
        Preconditions.f("#008 Must be called on the main UI thread.: destroy");
        this.f5191k.a();
        this.f5194n.h(this.f5192l.f5320p);
        zzbw zzbwVar = this.f5192l;
        zzbx zzbxVar = zzbwVar.f5316l;
        if (zzbxVar != null) {
            zzbxVar.b();
        }
        zzbwVar.f5324t = null;
        zzbwVar.f5326v = null;
        zzbwVar.f5325u = null;
        zzbwVar.H = null;
        zzbwVar.f5327w = null;
        zzbwVar.i(false);
        zzbx zzbxVar2 = zzbwVar.f5316l;
        if (zzbxVar2 != null) {
            zzbxVar2.removeAllViews();
        }
        zzbwVar.d();
        zzbwVar.e();
        zzbwVar.f5320p = null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f0(String str) {
        Preconditions.f("#008 Must be called on the main UI thread.: setUserId");
        this.f5192l.K = str;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f7(zzmu zzmuVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setVideoOptions");
        this.f5192l.D = zzmuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public zzlo getVideoController() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzadj
    public final void h6(zzaji zzajiVar) {
        zzaej zzaejVar = zzajiVar.f7957b;
        if (zzaejVar.f7651u != -1 && !TextUtils.isEmpty(zzaejVar.F)) {
            long jJ7 = J7(zzajiVar.f7957b.F);
            if (jJ7 != -1) {
                this.f5187g.b(this.f5187g.e(zzajiVar.f7957b.f7651u + jJ7), "stc");
            }
        }
        this.f5187g.c(zzajiVar.f7957b.F);
        this.f5187g.b(this.f5188h, "arf");
        this.f5189i = this.f5187g.g();
        this.f5187g.f("gqi", zzajiVar.f7957b.G);
        zzbw zzbwVar = this.f5192l;
        zzbwVar.f5317m = null;
        zzbwVar.f5321q = zzajiVar;
        zzajiVar.f7964i.a(new f0(this, zzajiVar));
        zzajiVar.f7964i.b(zzhu.zza.zzb.AD_LOADED);
        o7(zzajiVar, this.f5187g);
    }

    @Override // com.google.android.gms.internal.ads.zzjd
    public void i() {
        if (this.f5192l.f5320p == null) {
            zzane.i("Ad state was null when trying to ping click URLs.");
            return;
        }
        zzane.f("Pinging click URLs.");
        zzajj zzajjVar = this.f5192l.f5322r;
        if (zzajjVar != null) {
            zzajjVar.f();
        }
        if (this.f5192l.f5320p.f7932c != null) {
            zzbv.f();
            zzbw zzbwVar = this.f5192l;
            zzakk.n(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, E7(zzbwVar.f5320p.f7932c));
        }
        zzke zzkeVar = this.f5192l.f5323s;
        if (zzkeVar != null) {
            try {
                zzkeVar.i();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabm
    public void i6(zzajh zzajhVar) {
        zzhs zzhsVar;
        zzhu.zza.zzb zzbVar;
        this.f5187g.b(this.f5189i, "awr");
        zzbw zzbwVar = this.f5192l;
        zzbwVar.f5318n = null;
        int i8 = zzajhVar.f7933d;
        if (i8 != -2 && i8 != 3 && zzbwVar.c() != null) {
            zzbv.k().f(this.f5192l.c());
        }
        if (zzajhVar.f7933d == -1) {
            this.f5190j = false;
            return;
        }
        if (q7(zzajhVar)) {
            zzane.f("Ad refresh scheduled.");
        }
        int i9 = zzajhVar.f7933d;
        if (i9 != -2) {
            if (i9 == 3) {
                zzhsVar = zzajhVar.N;
                zzbVar = zzhu.zza.zzb.AD_FAILED_TO_LOAD_NO_FILL;
            } else {
                zzhsVar = zzajhVar.N;
                zzbVar = zzhu.zza.zzb.AD_FAILED_TO_LOAD;
            }
            zzhsVar.b(zzbVar);
            I7(zzajhVar.f7933d);
            return;
        }
        zzbw zzbwVar2 = this.f5192l;
        if (zzbwVar2.M == null) {
            zzbwVar2.M = new zzaju(zzbwVar2.f5312h);
        }
        zzbx zzbxVar = this.f5192l.f5316l;
        if (zzbxVar != null) {
            zzbxVar.a().j(zzajhVar.E);
        }
        this.f5194n.g(this.f5192l.f5320p);
        if (r7(this.f5192l.f5320p, zzajhVar)) {
            zzbw zzbwVar3 = this.f5192l;
            zzbwVar3.f5320p = zzajhVar;
            zzajj zzajjVar = zzbwVar3.f5322r;
            if (zzajjVar != null) {
                zzajjVar.b(zzajhVar.B);
                zzbwVar3.f5322r.c(zzbwVar3.f5320p.C);
                zzbwVar3.f5322r.i(zzbwVar3.f5320p.f7944o);
                zzbwVar3.f5322r.h(zzbwVar3.f5319o.f9318j);
            }
            this.f5187g.f("is_mraid", this.f5192l.f5320p.a() ? "1" : "0");
            this.f5187g.f("is_mediation", this.f5192l.f5320p.f7944o ? "1" : "0");
            zzaqw zzaqwVar = this.f5192l.f5320p.f7931b;
            if (zzaqwVar != null && zzaqwVar.y4() != null) {
                this.f5187g.f("is_delay_pl", this.f5192l.f5320p.f7931b.y4().u() ? "1" : "0");
            }
            this.f5187g.b(this.f5188h, "ttc");
            if (zzbv.j().q() != null) {
                zzbv.j().q().d(this.f5187g);
            }
            V6();
            if (this.f5192l.f()) {
                z7();
            }
        }
        if (zzajhVar.M != null) {
            zzbv.f().q(this.f5192l.f5313i, zzajhVar.M);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void k2(zzkh zzkhVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setAdListener");
        this.f5192l.f5324t = zzkhVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzd
    public final void l(String str, String str2) {
        zzla zzlaVar = this.f5192l.f5325u;
        if (zzlaVar != null) {
            try {
                zzlaVar.l(str, str2);
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajs
    public final void l2(HashSet<zzajj> hashSet) {
        this.f5192l.a(hashSet);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean n() {
        return this.f5190j;
    }

    protected final void n7(zzaig zzaigVar) {
        if (this.f5192l.I == null) {
            return;
        }
        String str = "";
        int i8 = 1;
        if (zzaigVar != null) {
            try {
                str = zzaigVar.f7887g;
                i8 = zzaigVar.f7888h;
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
                return;
            }
        }
        zzagp zzagpVar = new zzagp(str, i8);
        this.f5192l.I.j3(zzagpVar);
        zzbw zzbwVar = this.f5192l;
        zzagx zzagxVar = zzbwVar.J;
        if (zzagxVar != null) {
            zzagxVar.M2(zzagpVar, zzbwVar.f5321q.f7956a.B);
        }
    }

    protected abstract void o7(zzaji zzajiVar, zznx zznxVar);

    public final void p7(zznv zznvVar) {
        this.f5187g = new zznx(((Boolean) zzkb.g().c(zznk.f9485h0)).booleanValue(), "load_ad", this.f5192l.f5319o.f9315g);
        this.f5189i = new zznv(-1L, null, null);
        if (zznvVar == null) {
            this.f5188h = new zznv(-1L, null, null);
        } else {
            this.f5188h = new zznv(zznvVar.a(), zznvVar.b(), zznvVar.c());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void pause() {
        Preconditions.f("#008 Must be called on the main UI thread.: pause");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final Bundle q0() {
        return this.f5196p ? this.f5195o : new Bundle();
    }

    boolean q7(zzajh zzajhVar) {
        return false;
    }

    protected abstract boolean r7(zzajh zzajhVar, zzajh zzajhVar2);

    public final void s1() {
        zzane.h("Ad clicked.");
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.i();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void stopLoading() {
        Preconditions.f("#008 Must be called on the main UI thread.: stopLoading");
        this.f5190j = false;
        this.f5192l.i(true);
    }

    protected abstract boolean t7(zzjj zzjjVar, zznx zznxVar);

    public final zzw u0() {
        return this.f5198r;
    }

    protected final List<String> u7(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzajb.d(it.next(), this.f5192l.f5313i));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void v2(zzjn zzjnVar) {
        zzaqw zzaqwVar;
        Preconditions.f("#008 Must be called on the main UI thread.: setAdSize");
        zzbw zzbwVar = this.f5192l;
        zzbwVar.f5319o = zzjnVar;
        zzajh zzajhVar = zzbwVar.f5320p;
        if (zzajhVar != null && (zzaqwVar = zzajhVar.f7931b) != null && zzbwVar.O == 0) {
            zzaqwVar.a1(zzasi.b(zzjnVar));
        }
        zzbx zzbxVar = this.f5192l.f5316l;
        if (zzbxVar == null) {
            return;
        }
        if (zzbxVar.getChildCount() > 1) {
            zzbx zzbxVar2 = this.f5192l.f5316l;
            zzbxVar2.removeView(zzbxVar2.getNextView());
        }
        this.f5192l.f5316l.setMinimumWidth(zzjnVar.f9320l);
        this.f5192l.f5316l.setMinimumHeight(zzjnVar.f9317i);
        this.f5192l.f5316l.requestLayout();
    }

    protected void v7(boolean z8) {
        zzakb.l("Ad finished loading.");
        this.f5190j = z8;
        this.f5196p = true;
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.m0();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar != null) {
            try {
                zzaheVar.Q0();
            } catch (RemoteException e9) {
                zzane.g("#007 Could not call remote method.", e9);
            }
        }
        zzkx zzkxVar = this.f5192l.f5326v;
        if (zzkxVar != null) {
            try {
                zzkxVar.Y0();
            } catch (RemoteException e10) {
                zzane.g("#007 Could not call remote method.", e10);
            }
        }
    }

    protected void w7() {
        zzakb.l("Ad closing.");
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.C0();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar != null) {
            try {
                zzaheVar.U();
            } catch (RemoteException e9) {
                zzane.g("#007 Could not call remote method.", e9);
            }
        }
    }

    protected final void x7() {
        zzakb.l("Ad leaving application.");
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.j0();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar != null) {
            try {
                zzaheVar.E();
            } catch (RemoteException e9) {
                zzane.g("#007 Could not call remote method.", e9);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y0(zzahe zzaheVar) {
        Preconditions.f("#008 Must be called on the main UI thread.: setRewardedVideoAdListener");
        this.f5192l.I = zzaheVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public void y2(zzod zzodVar) {
        throw new IllegalStateException("#005 Unexpected call to an abstract (unimplemented) method.");
    }

    protected final void y7() {
        zzakb.l("Ad opening.");
        zzkh zzkhVar = this.f5192l.f5324t;
        if (zzkhVar != null) {
            try {
                zzkhVar.h0();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
        zzahe zzaheVar = this.f5192l.I;
        if (zzaheVar != null) {
            try {
                zzaheVar.X();
            } catch (RemoteException e9) {
                zzane.g("#007 Could not call remote method.", e9);
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzb
    public final void z1(String str, Bundle bundle) {
        zzkx zzkxVar;
        this.f5195o.putAll(bundle);
        if (!this.f5196p || (zzkxVar = this.f5192l.f5326v) == null) {
            return;
        }
        try {
            zzkxVar.Y0();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    protected void z7() {
        v7(false);
    }
}
