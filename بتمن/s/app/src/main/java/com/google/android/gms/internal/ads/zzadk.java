package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzhu;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzadk extends zzajx implements zzadx {

    /* renamed from: d, reason: collision with root package name */
    private final zzadj f7554d;

    /* renamed from: e, reason: collision with root package name */
    private final zzaeg f7555e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f7556f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private final Context f7557g;

    /* renamed from: h, reason: collision with root package name */
    private final zzhs f7558h;

    /* renamed from: i, reason: collision with root package name */
    private final zzhx f7559i;

    /* renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    private zzaef f7560j;

    /* renamed from: k, reason: collision with root package name */
    private Runnable f7561k;

    /* renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    zzalc f7562l;

    /* renamed from: m, reason: collision with root package name */
    @VisibleForTesting
    private zzaej f7563m;

    /* renamed from: n, reason: collision with root package name */
    @VisibleForTesting
    private zzwy f7564n;

    public zzadk(Context context, zzaeg zzaegVar, zzadj zzadjVar, zzhx zzhxVar) {
        this.f7554d = zzadjVar;
        this.f7557g = context;
        this.f7555e = zzaegVar;
        this.f7559i = zzhxVar;
        zzhs zzhsVar = new zzhs(zzhxVar);
        this.f7558h = zzhsVar;
        zzhsVar.a(new zzht(this) { // from class: com.google.android.gms.internal.ads.m0

            /* renamed from: a, reason: collision with root package name */
            private final zzadk f6885a;

            {
                this.f6885a = this;
            }

            @Override // com.google.android.gms.internal.ads.zzht
            public final void a(zzii zziiVar) {
                this.f6885a.r(zziiVar);
            }
        });
        final zzit zzitVar = new zzit();
        zzitVar.f9229c = Integer.valueOf(zzaegVar.f7615j.f8153h);
        zzitVar.f9230d = Integer.valueOf(zzaegVar.f7615j.f8154i);
        zzitVar.f9231e = Integer.valueOf(zzaegVar.f7615j.f8155j ? 0 : 2);
        zzhsVar.a(new zzht(zzitVar) { // from class: com.google.android.gms.internal.ads.n0

            /* renamed from: a, reason: collision with root package name */
            private final zzit f6924a;

            {
                this.f6924a = zzitVar;
            }

            @Override // com.google.android.gms.internal.ads.zzht
            public final void a(zzii zziiVar) {
                zziiVar.f9189i.f9174f = this.f6924a;
            }
        });
        if (zzaegVar.f7611f != null) {
            zzhsVar.a(new zzht(this) { // from class: com.google.android.gms.internal.ads.o0

                /* renamed from: a, reason: collision with root package name */
                private final zzadk f6954a;

                {
                    this.f6954a = this;
                }

                @Override // com.google.android.gms.internal.ads.zzht
                public final void a(zzii zziiVar) {
                    this.f6954a.o(zziiVar);
                }
            });
        }
        zzjn zzjnVar = zzaegVar.f7608c;
        zzhsVar.a((zzjnVar.f9318j && "interstitial_mb".equals(zzjnVar.f9315g)) ? p0.f6983a : (zzjnVar.f9318j && "reward_mb".equals(zzjnVar.f9315g)) ? q0.f7030a : (zzjnVar.f9322n || zzjnVar.f9318j) ? s0.f7089a : r0.f7062a);
        zzhsVar.b(zzhu.zza.zzb.AD_REQUEST);
    }

    @VisibleForTesting
    private final zzjn k(zzaef zzaefVar) throws v0 {
        zzwy zzwyVar;
        List<Integer> list;
        zzaef zzaefVar2 = this.f7560j;
        if (((zzaefVar2 == null || (list = zzaefVar2.f7578b0) == null || list.size() <= 1) ? false : true) && (zzwyVar = this.f7564n) != null && !zzwyVar.f9937t) {
            return null;
        }
        if (this.f7563m.H) {
            for (zzjn zzjnVar : zzaefVar.f7589j.f9321m) {
                if (zzjnVar.f9323o) {
                    return new zzjn(zzjnVar, zzaefVar.f7589j.f9321m);
                }
            }
        }
        String str = this.f7563m.f7650t;
        if (str == null) {
            throw new v0("The ad response must specify one of the supported ad sizes.", 0);
        }
        String[] strArrSplit = str.split("x");
        if (strArrSplit.length != 2) {
            String strValueOf = String.valueOf(this.f7563m.f7650t);
            throw new v0(strValueOf.length() != 0 ? "Invalid ad size format from the ad response: ".concat(strValueOf) : new String("Invalid ad size format from the ad response: "), 0);
        }
        try {
            int i8 = Integer.parseInt(strArrSplit[0]);
            int i9 = Integer.parseInt(strArrSplit[1]);
            for (zzjn zzjnVar2 : zzaefVar.f7589j.f9321m) {
                float f8 = this.f7557g.getResources().getDisplayMetrics().density;
                int i10 = zzjnVar2.f9319k;
                if (i10 == -1) {
                    i10 = (int) (zzjnVar2.f9320l / f8);
                }
                int i11 = zzjnVar2.f9316h;
                if (i11 == -2) {
                    i11 = (int) (zzjnVar2.f9317i / f8);
                }
                if (i8 == i10 && i9 == i11 && !zzjnVar2.f9323o) {
                    return new zzjn(zzjnVar2, zzaefVar.f7589j.f9321m);
                }
            }
            String strValueOf2 = String.valueOf(this.f7563m.f7650t);
            throw new v0(strValueOf2.length() != 0 ? "The ad size from the ad response was not one of the requested sizes: ".concat(strValueOf2) : new String("The ad size from the ad response was not one of the requested sizes: "), 0);
        } catch (NumberFormatException unused) {
            String strValueOf3 = String.valueOf(this.f7563m.f7650t);
            throw new v0(strValueOf3.length() != 0 ? "Invalid ad size number from the ad response: ".concat(strValueOf3) : new String("Invalid ad size number from the ad response: "), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(int i8, String str) {
        if (i8 == 3 || i8 == -1) {
            zzane.h(str);
        } else {
            zzane.i(str);
        }
        this.f7563m = this.f7563m == null ? new zzaej(i8) : new zzaej(i8, this.f7563m.f7648r);
        zzaef zzaefVar = this.f7560j;
        if (zzaefVar == null) {
            zzaefVar = new zzaef(this.f7555e, -1L, null, null, null);
        }
        zzaej zzaejVar = this.f7563m;
        this.f7554d.h6(new zzaji(zzaefVar, zzaejVar, this.f7564n, null, i8, -1L, zzaejVar.f7651u, null, this.f7558h, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cf  */
    @Override // com.google.android.gms.internal.ads.zzadx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X0(com.google.android.gms.internal.ads.zzaej r15) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadk.X0(com.google.android.gms.internal.ads.zzaej):void");
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
        synchronized (this.f7556f) {
            zzalc zzalcVar = this.f7562l;
            if (zzalcVar != null) {
                zzalcVar.cancel();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        Bundle bundle;
        String string;
        zzane.f("AdLoaderBackgroundTask started.");
        t0 t0Var = new t0(this);
        this.f7561k = t0Var;
        zzakk.f8052h.postDelayed(t0Var, ((Long) zzkb.g().c(zznk.f9523n2)).longValue());
        long jA = zzbv.m().a();
        if (((Boolean) zzkb.g().c(zznk.f9505k2)).booleanValue() && (bundle = this.f7555e.f7607b.f9281i) != null && (string = bundle.getString("_ad")) != null) {
            zzaef zzaefVar = new zzaef(this.f7555e, jA, null, null, null);
            this.f7560j = zzaefVar;
            X0(zzafs.a(this.f7557g, zzaefVar, string));
            return;
        }
        zzaop zzaopVar = new zzaop();
        zzaki.b(new u0(this, zzaopVar));
        String strC = zzbv.C().C(this.f7557g);
        String strH = zzbv.C().h(this.f7557g);
        String strI = zzbv.C().i(this.f7557g);
        zzbv.C().r(this.f7557g, strI);
        zzaef zzaefVar2 = new zzaef(this.f7555e, jA, strC, strH, strI);
        this.f7560j = zzaefVar2;
        zzaopVar.a(zzaefVar2);
    }

    @VisibleForTesting
    final zzalc j(zzang zzangVar, zzaol<zzaef> zzaolVar) {
        Context context = this.f7557g;
        if (new w0(context).a(zzangVar)) {
            zzane.f("Fetching ad response from local ad request service.");
            zzaec zzaecVar = new zzaec(context, zzaolVar, this);
            zzaecVar.d();
            return zzaecVar;
        }
        zzane.f("Fetching ad response from remote ad request service.");
        zzkb.b();
        if (zzamu.n(context)) {
            return new zzaed(context, zzangVar, zzaolVar, this);
        }
        zzane.i("Failed to connect to remote ad request service.");
        return null;
    }

    final /* synthetic */ void o(zzii zziiVar) {
        zziiVar.f9189i.f9171c = this.f7555e.f7611f.packageName;
    }

    final /* synthetic */ void r(zzii zziiVar) {
        zziiVar.f9184d = this.f7555e.f7627v;
    }
}
