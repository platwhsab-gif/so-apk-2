package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.internal.overlay.zzn;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzadk;
import com.google.android.gms.internal.ads.zzaeg;
import com.google.android.gms.internal.ads.zzafa;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzajj;
import com.google.android.gms.internal.ads.zzajl;
import com.google.android.gms.internal.ads.zzajx;
import com.google.android.gms.internal.ads.zzaki;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzakq;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzano;
import com.google.android.gms.internal.ads.zzanz;
import com.google.android.gms.internal.ads.zzaoe;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzgk;
import com.google.android.gms.internal.ads.zzhu;
import com.google.android.gms.internal.ads.zzhx;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzlg;
import com.google.android.gms.internal.ads.zzlu;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzpl;
import com.google.android.gms.internal.ads.zzqs;
import com.google.android.gms.internal.ads.zzrc;
import com.google.android.gms.internal.ads.zzua;
import com.google.android.gms.internal.ads.zzwx;
import com.google.android.gms.internal.ads.zzwy;
import com.google.android.gms.internal.ads.zzwz;
import com.google.android.gms.internal.ads.zzxa;
import com.google.android.gms.internal.ads.zzxg;
import com.google.android.gms.internal.ads.zzxn;
import com.google.android.gms.internal.ads.zzxq;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public abstract class zzd extends zza implements zzn, zzbo, zzwz {

    /* renamed from: s, reason: collision with root package name */
    protected final zzxn f5334s;

    /* renamed from: t, reason: collision with root package name */
    private transient boolean f5335t;

    public zzd(Context context, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar, zzw zzwVar) {
        this(new zzbw(context, zzjnVar, str, zzangVar), zzxnVar, null, zzwVar);
    }

    @VisibleForTesting
    private zzd(zzbw zzbwVar, zzxn zzxnVar, zzbl zzblVar, zzw zzwVar) {
        super(zzbwVar, null, zzwVar);
        this.f5334s = zzxnVar;
        this.f5335t = false;
    }

    private final zzaeg K7(zzjj zzjjVar, Bundle bundle, zzajl zzajlVar, int i8) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfoE;
        Bundle bundle2;
        String string;
        JSONArray jSONArrayOptJSONArray;
        ApplicationInfo applicationInfo = this.f5192l.f5313i.getApplicationInfo();
        try {
            packageInfoE = Wrappers.a(this.f5192l.f5313i).e(applicationInfo.packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfoE = null;
        }
        DisplayMetrics displayMetrics = this.f5192l.f5313i.getResources().getDisplayMetrics();
        zzbx zzbxVar = this.f5192l.f5316l;
        if (zzbxVar == null || zzbxVar.getParent() == null) {
            bundle2 = null;
        } else {
            int[] iArr = new int[2];
            this.f5192l.f5316l.getLocationOnScreen(iArr);
            int i9 = iArr[0];
            int i10 = iArr[1];
            int width = this.f5192l.f5316l.getWidth();
            int height = this.f5192l.f5316l.getHeight();
            int i11 = (!this.f5192l.f5316l.isShown() || i9 + width <= 0 || i10 + height <= 0 || i9 > displayMetrics.widthPixels || i10 > displayMetrics.heightPixels) ? 0 : 1;
            Bundle bundle3 = new Bundle(5);
            bundle3.putInt("x", i9);
            bundle3.putInt("y", i10);
            bundle3.putInt("width", width);
            bundle3.putInt("height", height);
            bundle3.putInt("visible", i11);
            bundle2 = bundle3;
        }
        String strA = zzbv.j().p().a();
        zzbw zzbwVar = this.f5192l;
        zzbwVar.f5322r = new zzajj(strA, zzbwVar.f5312h);
        this.f5192l.f5322r.d(zzjjVar);
        zzbv.f();
        zzbw zzbwVar2 = this.f5192l;
        String strE = zzakk.e(zzbwVar2.f5313i, zzbwVar2.f5316l, zzbwVar2.f5319o);
        long value = 0;
        zzlg zzlgVar = this.f5192l.f5327w;
        if (zzlgVar != null) {
            try {
                value = zzlgVar.getValue();
            } catch (RemoteException unused2) {
                zzane.i("Cannot get correlation id, default to 0.");
            }
        }
        long j8 = value;
        String string2 = UUID.randomUUID().toString();
        Bundle bundleB = zzbv.k().b(this.f5192l.f5313i, this, strA);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < this.f5192l.B.size(); i12++) {
            String strI = this.f5192l.B.i(i12);
            arrayList.add(strI);
            if (this.f5192l.A.containsKey(strI) && this.f5192l.A.get(strI) != null) {
                arrayList2.add(strI);
            }
        }
        zzanz zzanzVarA = zzaki.a(new i0(this));
        zzanz zzanzVarA2 = zzaki.a(new j0(this));
        String strC = zzajlVar != null ? zzajlVar.c() : null;
        List<String> list = this.f5192l.L;
        if (list == null || list.size() <= 0) {
            string = null;
        } else {
            int i13 = packageInfoE != null ? packageInfoE.versionCode : 0;
            if (i13 > zzbv.j().z().j0()) {
                zzbv.j().z().q0();
                zzbv.j().z().p(i13);
            } else {
                JSONObject jSONObjectP0 = zzbv.j().z().p0();
                if (jSONObjectP0 != null && (jSONArrayOptJSONArray = jSONObjectP0.optJSONArray(this.f5192l.f5312h)) != null) {
                    string = jSONArrayOptJSONArray.toString();
                }
            }
            string = null;
        }
        zzbw zzbwVar3 = this.f5192l;
        zzjn zzjnVar = zzbwVar3.f5319o;
        String str = zzbwVar3.f5312h;
        String strD = zzkb.d();
        zzbw zzbwVar4 = this.f5192l;
        zzang zzangVar = zzbwVar4.f5315k;
        List<String> list2 = zzbwVar4.L;
        boolean zD0 = zzbv.j().z().d0();
        int i14 = displayMetrics.widthPixels;
        int i15 = displayMetrics.heightPixels;
        float f8 = displayMetrics.density;
        List<String> listC = zznk.c();
        zzbw zzbwVar5 = this.f5192l;
        String str2 = zzbwVar5.f5311g;
        zzpl zzplVar = zzbwVar5.C;
        String strH = zzbwVar5.h();
        float fD = zzbv.E().d();
        boolean zE = zzbv.E().e();
        zzbv.f();
        int iH = zzakk.H(this.f5192l.f5313i);
        zzbv.f();
        int iR0 = zzakk.r0(this.f5192l.f5316l);
        boolean z8 = this.f5192l.f5313i instanceof Activity;
        boolean zI0 = zzbv.j().z().i0();
        boolean zS = zzbv.j().s();
        int iE = zzbv.A().e();
        zzbv.f();
        Bundle bundleL0 = zzakk.l0();
        String strK = zzbv.p().k();
        zzlu zzluVar = this.f5192l.E;
        boolean zL = zzbv.p().l();
        Bundle bundleJ = zzua.a().j();
        boolean zF = zzbv.j().z().F(this.f5192l.f5312h);
        zzbw zzbwVar6 = this.f5192l;
        List<Integer> list3 = zzbwVar6.G;
        boolean zF2 = Wrappers.a(zzbwVar6.f5313i).f();
        boolean zT = zzbv.j().t();
        zzbv.h();
        return new zzaeg(bundle2, zzjjVar, zzjnVar, str, applicationInfo, packageInfoE, strA, strD, zzangVar, bundleB, list2, arrayList, bundle, zD0, i14, i15, f8, strE, j8, string2, listC, str2, zzplVar, strH, fD, zE, iH, iR0, z8, zI0, zzanzVarA, strC, zS, iE, bundleL0, strK, zzluVar, zL, bundleJ, zF, zzanzVarA2, list3, string, arrayList2, i8, zF2, zT, zzakq.u(), (ArrayList) zzano.f(zzbv.j().A(), null, 1000L, TimeUnit.MILLISECONDS));
    }

    static String Q7(zzajh zzajhVar) {
        zzwx zzwxVar;
        if (zzajhVar == null) {
            return null;
        }
        String str = zzajhVar.f7947r;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && (zzwxVar = zzajhVar.f7945p) != null) {
            try {
                return new JSONObject(zzwxVar.f9907k).getString("class_name");
            } catch (NullPointerException | JSONException unused) {
            }
        }
        return str;
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public void A() {
        zzaqw zzaqwVar;
        zzxq zzxqVar;
        Preconditions.f("resume must be called on the main UI thread.");
        zzbw zzbwVar = this.f5192l;
        zzajh zzajhVar = zzbwVar.f5320p;
        if (zzajhVar == null || (zzaqwVar = zzajhVar.f7931b) == null) {
            zzaqwVar = null;
        }
        if (zzaqwVar != null && zzbwVar.f()) {
            zzbv.h();
            zzakq.p(this.f5192l.f5320p.f7931b);
        }
        zzajh zzajhVar2 = this.f5192l.f5320p;
        if (zzajhVar2 != null && (zzxqVar = zzajhVar2.f7946q) != null) {
            try {
                zzxqVar.A();
            } catch (RemoteException unused) {
                zzane.i("Could not resume mediation adapter.");
            }
        }
        if (zzaqwVar == null || !zzaqwVar.p6()) {
            this.f5191k.c();
        }
        this.f5194n.j(this.f5192l.f5320p);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    public final void A2() {
        y5();
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    public final void E6(String str, String str2) {
        l(str, str2);
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final boolean G7(zzjj zzjjVar) {
        return super.G7(zzjjVar) && !this.f5335t;
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final void I3() {
        Executor executor = zzaoe.f8157a;
        zzbl zzblVar = this.f5191k;
        zzblVar.getClass();
        executor.execute(h0.a(zzblVar));
    }

    protected void L7(zzajh zzajhVar, boolean z8) {
        if (zzajhVar == null) {
            zzane.i("Ad state was null when trying to ping impression URLs.");
            return;
        }
        zzane.f("Pinging Impression URLs.");
        zzajj zzajjVar = this.f5192l.f5322r;
        if (zzajjVar != null) {
            zzajjVar.e();
        }
        zzajhVar.N.b(zzhu.zza.zzb.AD_IMPRESSION);
        if (zzajhVar.f7934e != null && !zzajhVar.G) {
            zzbv.f();
            zzbw zzbwVar = this.f5192l;
            zzakk.n(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, E7(zzajhVar.f7934e));
            zzajhVar.G = true;
        }
        if (!zzajhVar.I || z8) {
            zzwy zzwyVar = zzajhVar.f7948s;
            if (zzwyVar != null && zzwyVar.f9921d != null) {
                zzbv.y();
                zzbw zzbwVar2 = this.f5192l;
                zzxg.c(zzbwVar2.f5313i, zzbwVar2.f5315k.f8152g, zzajhVar, zzbwVar2.f5312h, z8, E7(zzajhVar.f7948s.f9921d));
            }
            zzwx zzwxVar = zzajhVar.f7945p;
            if (zzwxVar != null && zzwxVar.f9903g != null) {
                zzbv.y();
                zzbw zzbwVar3 = this.f5192l;
                zzxg.c(zzbwVar3.f5313i, zzbwVar3.f5315k.f8152g, zzajhVar, zzbwVar3.f5312h, z8, zzajhVar.f7945p.f9903g);
            }
            zzajhVar.I = true;
        }
    }

    public void M5() {
        e();
    }

    public final boolean M7(zzaeg zzaegVar, zznx zznxVar) {
        this.f5187g = zznxVar;
        zznxVar.f("seq_num", zzaegVar.f7612g);
        zznxVar.f("request_id", zzaegVar.f7627v);
        zznxVar.f("session_id", zzaegVar.f7613h);
        PackageInfo packageInfo = zzaegVar.f7611f;
        if (packageInfo != null) {
            zznxVar.f("app_version", String.valueOf(packageInfo.versionCode));
        }
        zzbw zzbwVar = this.f5192l;
        zzbv.b();
        Context context = this.f5192l.f5313i;
        zzhx zzhxVar = this.f5198r.f5343d;
        zzajx zzafaVar = zzaegVar.f7607b.f9281i.getBundle("sdk_less_server_data") != null ? new zzafa(context, zzaegVar, this, zzhxVar) : new zzadk(context, zzaegVar, this, zzhxVar);
        zzafaVar.i();
        zzbwVar.f5317m = zzafaVar;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012 A[PHI: r0
  0x0012: PHI (r0v2 long) = (r0v0 long), (r0v1 long) binds: [B:6:0x0010, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean N7(com.google.android.gms.internal.ads.zzjj r5, com.google.android.gms.internal.ads.zzajh r6, boolean r7) {
        /*
            r4 = this;
            if (r7 != 0) goto L31
            com.google.android.gms.ads.internal.zzbw r7 = r4.f5192l
            boolean r7 = r7.f()
            if (r7 == 0) goto L31
            long r0 = r6.f7938i
            r2 = 0
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 <= 0) goto L18
        L12:
            com.google.android.gms.ads.internal.zzbl r6 = r4.f5191k
            r6.d(r5, r0)
            goto L31
        L18:
            com.google.android.gms.internal.ads.zzwy r7 = r6.f7948s
            if (r7 == 0) goto L23
            long r0 = r7.f9927j
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 <= 0) goto L23
            goto L12
        L23:
            boolean r7 = r6.f7944o
            if (r7 != 0) goto L31
            int r6 = r6.f7933d
            r7 = 2
            if (r6 != r7) goto L31
            com.google.android.gms.ads.internal.zzbl r6 = r4.f5191k
            r6.j(r5)
        L31:
            com.google.android.gms.ads.internal.zzbl r5 = r4.f5191k
            boolean r5 = r5.h()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.zzd.N7(com.google.android.gms.internal.ads.zzjj, com.google.android.gms.internal.ads.zzajh, boolean):boolean");
    }

    public final boolean O7(zzjj zzjjVar, zznx zznxVar, int i8) {
        if (!R7()) {
            return false;
        }
        zzbv.f();
        zzgk zzgkVarI = zzbv.j().i(this.f5192l.f5313i);
        zzajl zzajlVar = null;
        Bundle bundleA = zzgkVarI == null ? null : zzakk.a(zzgkVarI);
        this.f5191k.a();
        this.f5192l.O = 0;
        if (((Boolean) zzkb.g().c(zznk.f9554s3)).booleanValue()) {
            zzajl zzajlVarL0 = zzbv.j().z().l0();
            zzad zzadVarN = zzbv.n();
            zzbw zzbwVar = this.f5192l;
            zzadVarN.b(zzbwVar.f5313i, zzbwVar.f5315k, false, zzajlVarL0, zzajlVarL0 != null ? zzajlVarL0.d() : null, zzbwVar.f5312h, null);
            zzajlVar = zzajlVarL0;
        }
        return M7(K7(zzjjVar, bundleA, zzajlVar, i8), zznxVar);
    }

    protected final void P7(zzajh zzajhVar, boolean z8) {
        if (zzajhVar == null) {
            return;
        }
        if (zzajhVar.f7935f != null && !zzajhVar.H) {
            zzbv.f();
            zzbw zzbwVar = this.f5192l;
            zzakk.n(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, u7(zzajhVar.f7935f));
            zzajhVar.H = true;
        }
        if (!zzajhVar.J || z8) {
            zzwy zzwyVar = zzajhVar.f7948s;
            if (zzwyVar != null && zzwyVar.f9922e != null) {
                zzbv.y();
                zzbw zzbwVar2 = this.f5192l;
                zzxg.c(zzbwVar2.f5313i, zzbwVar2.f5315k.f8152g, zzajhVar, zzbwVar2.f5312h, z8, u7(zzajhVar.f7948s.f9922e));
            }
            zzwx zzwxVar = zzajhVar.f7945p;
            if (zzwxVar != null && zzwxVar.f9904h != null) {
                zzbv.y();
                zzbw zzbwVar3 = this.f5192l;
                zzxg.c(zzbwVar3.f5313i, zzbwVar3.f5315k.f8152g, zzajhVar, zzbwVar3.f5312h, z8, zzajhVar.f7945p.f9904h);
            }
            zzajhVar.J = true;
        }
    }

    protected boolean R7() {
        zzbv.f();
        if (zzakk.d0(this.f5192l.f5313i, "android.permission.INTERNET")) {
            zzbv.f();
            if (zzakk.y(this.f5192l.f5313i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    public final void V4() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar != null) {
            String str = zzajhVar.f7947r;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 74);
            sb.append("Mediation adapter ");
            sb.append(str);
            sb.append(" refreshed, but mediation adapters should never refresh.");
            zzane.i(sb.toString());
        }
        L7(this.f5192l.f5320p, true);
        P7(this.f5192l.f5320p, true);
        z7();
    }

    public void W3() {
        zzane.i("Mediated ad does not support onVideoEnd callback");
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    public final void a7() {
        i3();
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    public final void c4(zzqs zzqsVar, String str) {
        String strY;
        zzrc zzrcVar = null;
        if (zzqsVar != null) {
            try {
                strY = zzqsVar.y();
            } catch (RemoteException e8) {
                zzane.e("Unable to call onCustomClick.", e8);
                return;
            }
        } else {
            strY = null;
        }
        m.g<String, zzrc> gVar = this.f5192l.A;
        if (gVar != null && strY != null) {
            zzrcVar = gVar.get(strY);
        }
        if (zzrcVar == null) {
            zzane.i("Mediation adapter invoked onCustomClick but no listeners were set.");
        } else {
            zzrcVar.p0(zzqsVar, str);
        }
    }

    public final void e() {
        L7(this.f5192l.f5320p, false);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String g() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null) {
            return null;
        }
        return zzajhVar.f7947r;
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzjd
    public void i() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null) {
            zzane.i("Ad state was null when trying to ping click URLs.");
            return;
        }
        zzwy zzwyVar = zzajhVar.f7948s;
        if (zzwyVar != null && zzwyVar.f9920c != null) {
            zzbv.y();
            zzbw zzbwVar = this.f5192l;
            Context context = zzbwVar.f5313i;
            String str = zzbwVar.f5315k.f8152g;
            zzajh zzajhVar2 = zzbwVar.f5320p;
            zzxg.c(context, str, zzajhVar2, zzbwVar.f5312h, false, E7(zzajhVar2.f7948s.f9920c));
        }
        zzwx zzwxVar = this.f5192l.f5320p.f7945p;
        if (zzwxVar != null && zzwxVar.f9902f != null) {
            zzbv.y();
            zzbw zzbwVar2 = this.f5192l;
            Context context2 = zzbwVar2.f5313i;
            String str2 = zzbwVar2.f5315k.f8152g;
            zzajh zzajhVar3 = zzbwVar2.f5320p;
            zzxg.c(context2, str2, zzajhVar3, zzbwVar2.f5312h, false, zzajhVar3.f7945p.f9902f);
        }
        super.i();
    }

    public void i3() {
        this.f5335t = true;
        y7();
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzabm
    public final void i6(zzajh zzajhVar) {
        zzwy zzwyVar;
        List<String> list;
        super.i6(zzajhVar);
        if (zzajhVar.f7945p != null) {
            zzane.f("Disable the debug gesture detector on the mediation ad frame.");
            zzbx zzbxVar = this.f5192l.f5316l;
            if (zzbxVar != null) {
                zzbxVar.d();
            }
            zzane.f("Pinging network fill URLs.");
            zzbv.y();
            zzbw zzbwVar = this.f5192l;
            zzxg.c(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, zzajhVar, zzbwVar.f5312h, false, zzajhVar.f7945p.f9906j);
            zzwy zzwyVar2 = zzajhVar.f7948s;
            if (zzwyVar2 != null && (list = zzwyVar2.f9924g) != null && list.size() > 0) {
                zzane.f("Pinging urls remotely");
                zzbv.f().q(this.f5192l.f5313i, zzajhVar.f7948s.f9924g);
            }
        } else {
            zzane.f("Enable the debug gesture detector on the admob ad frame.");
            zzbx zzbxVar2 = this.f5192l.f5316l;
            if (zzbxVar2 != null) {
                zzbxVar2.c();
            }
        }
        if (zzajhVar.f7933d != 3 || (zzwyVar = zzajhVar.f7948s) == null || zzwyVar.f9923f == null) {
            return;
        }
        zzane.f("Pinging no fill URLs.");
        zzbv.y();
        zzbw zzbwVar2 = this.f5192l;
        zzxg.c(zzbwVar2.f5313i, zzbwVar2.f5315k.f8152g, zzajhVar, zzbwVar2.f5312h, false, zzajhVar.f7948s.f9923f);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String l0() {
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null) {
            return null;
        }
        return Q7(zzajhVar);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onPause() {
        this.f5194n.i(this.f5192l.f5320p);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public final void onResume() {
        this.f5194n.j(this.f5192l.f5320p);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public void pause() {
        zzxq zzxqVar;
        Preconditions.f("pause must be called on the main UI thread.");
        zzbw zzbwVar = this.f5192l;
        zzajh zzajhVar = zzbwVar.f5320p;
        if (zzajhVar != null && zzajhVar.f7931b != null && zzbwVar.f()) {
            zzbv.h();
            zzakq.o(this.f5192l.f5320p.f7931b);
        }
        zzajh zzajhVar2 = this.f5192l.f5320p;
        if (zzajhVar2 != null && (zzxqVar = zzajhVar2.f7946q) != null) {
            try {
                zzxqVar.pause();
            } catch (RemoteException unused) {
                zzane.i("Could not pause mediation adapter.");
            }
        }
        this.f5194n.i(this.f5192l.f5320p);
        this.f5191k.b();
    }

    @Override // com.google.android.gms.ads.internal.zza
    final boolean q7(zzajh zzajhVar) {
        zzjj zzjjVar = this.f5193m;
        boolean z8 = false;
        if (zzjjVar != null) {
            this.f5193m = null;
        } else {
            zzjjVar = zzajhVar.f7930a;
            Bundle bundle = zzjjVar.f9281i;
            if (bundle != null) {
                z8 = bundle.getBoolean("_noRefresh", false);
            }
        }
        return N7(zzjjVar, zzajhVar, z8);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    public final void r6() {
        x7();
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected boolean r7(zzajh zzajhVar, zzajh zzajhVar2) {
        int i8;
        zzxa zzxaVar;
        if (zzajhVar != null && (zzxaVar = zzajhVar.f7949t) != null) {
            zzxaVar.n7(null);
        }
        zzxa zzxaVar2 = zzajhVar2.f7949t;
        if (zzxaVar2 != null) {
            zzxaVar2.n7(this);
        }
        zzwy zzwyVar = zzajhVar2.f7948s;
        int i9 = 0;
        if (zzwyVar != null) {
            i9 = zzwyVar.f9935r;
            i8 = zzwyVar.f9936s;
        } else {
            i8 = 0;
        }
        this.f5192l.M.b(i9, i8);
        return true;
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final void s4() {
        Executor executor = zzaoe.f8157a;
        zzbl zzblVar = this.f5191k;
        zzblVar.getClass();
        executor.execute(g0.a(zzblVar));
    }

    public void showInterstitial() {
        zzane.i("showInterstitial is not supported for current ad type");
    }

    @Override // com.google.android.gms.ads.internal.zza
    public boolean t7(zzjj zzjjVar, zznx zznxVar) {
        return O7(zzjjVar, zznxVar, 1);
    }

    public void v1() {
        i();
    }

    public void y5() {
        this.f5335t = false;
        w7();
        this.f5192l.f5322r.g();
    }
}
