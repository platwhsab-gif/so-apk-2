package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.ads.internal.zzbw;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzago {

    /* renamed from: g, reason: collision with root package name */
    private static final zzxm f7828g = new zzxm();

    /* renamed from: a, reason: collision with root package name */
    private final zzxn f7829a;

    /* renamed from: b, reason: collision with root package name */
    private final zzbw f7830b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, zzaib> f7831c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final zzahu f7832d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzb f7833e;

    /* renamed from: f, reason: collision with root package name */
    private final zzabm f7834f;

    public zzago(zzbw zzbwVar, zzxn zzxnVar, zzahu zzahuVar, com.google.android.gms.ads.internal.gmsg.zzb zzbVar, zzabm zzabmVar) {
        this.f7830b = zzbwVar;
        this.f7829a = zzxnVar;
        this.f7832d = zzahuVar;
        this.f7833e = zzbVar;
        this.f7834f = zzabmVar;
    }

    public static boolean e(zzajh zzajhVar, zzajh zzajhVar2) {
        return true;
    }

    public final void a() {
        Preconditions.f("destroy must be called on the main UI thread.");
        Iterator<String> it = this.f7831c.keySet().iterator();
        while (it.hasNext()) {
            try {
                zzaib zzaibVar = this.f7831c.get(it.next());
                if (zzaibVar != null && zzaibVar.a() != null) {
                    zzaibVar.a().destroy();
                }
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    public final void b(Context context) {
        Iterator<zzaib> it = this.f7831c.values().iterator();
        while (it.hasNext()) {
            try {
                it.next().a().v5(ObjectWrapper.Z(context));
            } catch (RemoteException e8) {
                zzane.d("Unable to call Adapter.onContextChanged.", e8);
            }
        }
    }

    public final void c() {
        Preconditions.f("pause must be called on the main UI thread.");
        Iterator<String> it = this.f7831c.keySet().iterator();
        while (it.hasNext()) {
            try {
                zzaib zzaibVar = this.f7831c.get(it.next());
                if (zzaibVar != null && zzaibVar.a() != null) {
                    zzaibVar.a().pause();
                }
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    public final void d() {
        Preconditions.f("resume must be called on the main UI thread.");
        Iterator<String> it = this.f7831c.keySet().iterator();
        while (it.hasNext()) {
            try {
                zzaib zzaibVar = this.f7831c.get(it.next());
                if (zzaibVar != null && zzaibVar.a() != null) {
                    zzaibVar.a().A();
                }
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    public final zzaib f(String str) {
        zzaib zzaibVar = this.f7831c.get(str);
        if (zzaibVar != null) {
            return zzaibVar;
        }
        try {
            zzxn zzxnVar = this.f7829a;
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzxnVar = f7828g;
            }
            zzaib zzaibVar2 = new zzaib(zzxnVar.R2(str), this.f7832d);
            try {
                this.f7831c.put(str, zzaibVar2);
                return zzaibVar2;
            } catch (Exception e8) {
                e = e8;
                zzaibVar = zzaibVar2;
                String strValueOf = String.valueOf(str);
                zzane.e(strValueOf.length() != 0 ? "Fail to instantiate adapter ".concat(strValueOf) : new String("Fail to instantiate adapter "), e);
                return zzaibVar;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    public final zzaig g(zzaig zzaigVar) {
        zzwy zzwyVar;
        zzajh zzajhVar = this.f7830b.f5320p;
        if (zzajhVar != null && (zzwyVar = zzajhVar.f7948s) != null && !TextUtils.isEmpty(zzwyVar.f9928k)) {
            zzwy zzwyVar2 = this.f7830b.f5320p.f7948s;
            zzaigVar = new zzaig(zzwyVar2.f9928k, zzwyVar2.f9929l);
        }
        zzajh zzajhVar2 = this.f7830b.f5320p;
        if (zzajhVar2 != null && zzajhVar2.f7945p != null) {
            zzbv.y();
            zzbw zzbwVar = this.f7830b;
            zzxg.d(zzbwVar.f5313i, zzbwVar.f5315k.f8152g, zzbwVar.f5320p.f7945p.f9909m, zzbwVar.K, zzaigVar);
        }
        return zzaigVar;
    }

    public final com.google.android.gms.ads.internal.gmsg.zzb h() {
        return this.f7833e;
    }

    public final zzabm i() {
        return this.f7834f;
    }

    public final void j() {
        zzbw zzbwVar = this.f7830b;
        zzbwVar.O = 0;
        zzbv.e();
        zzbw zzbwVar2 = this.f7830b;
        zzahx zzahxVar = new zzahx(zzbwVar2.f5313i, zzbwVar2.f5321q, this);
        String name = zzahx.class.getName();
        zzane.f(name.length() != 0 ? "AdRenderer: ".concat(name) : new String("AdRenderer: "));
        zzahxVar.d();
        zzbwVar.f5318n = zzahxVar;
    }

    public final void k() {
        zzajh zzajhVar = this.f7830b.f5320p;
        if (zzajhVar == null || zzajhVar.f7945p == null) {
            return;
        }
        zzbv.y();
        zzbw zzbwVar = this.f7830b;
        Context context = zzbwVar.f5313i;
        String str = zzbwVar.f5315k.f8152g;
        zzajh zzajhVar2 = zzbwVar.f5320p;
        zzxg.c(context, str, zzajhVar2, zzbwVar.f5312h, false, zzajhVar2.f7945p.f9908l);
    }

    public final void l() {
        zzajh zzajhVar = this.f7830b.f5320p;
        if (zzajhVar == null || zzajhVar.f7945p == null) {
            return;
        }
        zzbv.y();
        zzbw zzbwVar = this.f7830b;
        Context context = zzbwVar.f5313i;
        String str = zzbwVar.f5315k.f8152g;
        zzajh zzajhVar2 = zzbwVar.f5320p;
        zzxg.c(context, str, zzajhVar2, zzbwVar.f5312h, false, zzajhVar2.f7945p.f9910n);
    }

    public final void m(boolean z8) {
        zzaib zzaibVarF = f(this.f7830b.f5320p.f7947r);
        if (zzaibVarF == null || zzaibVarF.a() == null) {
            return;
        }
        try {
            zzaibVarF.a().I(z8);
            zzaibVarF.a().showVideo();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
