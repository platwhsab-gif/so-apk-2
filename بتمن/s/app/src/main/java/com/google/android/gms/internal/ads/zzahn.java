package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.Future;

@zzadh
/* loaded from: classes.dex */
public final class zzahn extends zzajx implements zzaht, zzahw, zzaia {

    /* renamed from: d, reason: collision with root package name */
    public final String f7850d;

    /* renamed from: e, reason: collision with root package name */
    private final zzaji f7851e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f7852f;

    /* renamed from: g, reason: collision with root package name */
    private final zzaib f7853g;

    /* renamed from: h, reason: collision with root package name */
    private final zzahw f7854h;

    /* renamed from: j, reason: collision with root package name */
    private final String f7856j;

    /* renamed from: k, reason: collision with root package name */
    private final zzwx f7857k;

    /* renamed from: l, reason: collision with root package name */
    private final long f7858l;

    /* renamed from: o, reason: collision with root package name */
    private zzahq f7861o;

    /* renamed from: p, reason: collision with root package name */
    private Future f7862p;

    /* renamed from: q, reason: collision with root package name */
    private volatile com.google.android.gms.ads.internal.gmsg.zzb f7863q;

    /* renamed from: m, reason: collision with root package name */
    private int f7859m = 0;

    /* renamed from: n, reason: collision with root package name */
    private int f7860n = 3;

    /* renamed from: i, reason: collision with root package name */
    private final Object f7855i = new Object();

    public zzahn(Context context, String str, String str2, zzwx zzwxVar, zzaji zzajiVar, zzaib zzaibVar, zzahw zzahwVar, long j8) {
        this.f7852f = context;
        this.f7850d = str;
        this.f7856j = str2;
        this.f7857k = zzwxVar;
        this.f7851e = zzajiVar;
        this.f7853g = zzaibVar;
        this.f7854h = zzahwVar;
        this.f7858l = j8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(zzjj zzjjVar, zzxq zzxqVar) {
        this.f7853g.b().o7(this);
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(this.f7850d)) {
                zzxqVar.R6(zzjjVar, this.f7856j, this.f7857k.f9897a);
            } else {
                zzxqVar.t2(zzjjVar, this.f7856j);
            }
        } catch (RemoteException e8) {
            zzane.e("Fail to load ad from adapter.", e8);
            e(this.f7850d, 0);
        }
    }

    private final boolean o(long j8) {
        int i8;
        long jA = this.f7858l - (zzbv.m().a() - j8);
        if (jA <= 0) {
            i8 = 4;
        } else {
            try {
                this.f7855i.wait(jA);
                return true;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                i8 = 5;
            }
        }
        this.f7860n = i8;
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void J(Bundle bundle) {
        com.google.android.gms.ads.internal.gmsg.zzb zzbVar = this.f7863q;
        if (zzbVar != null) {
            zzbVar.z1("", bundle);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahw
    public final void a(String str) {
        synchronized (this.f7855i) {
            this.f7859m = 1;
            this.f7855i.notify();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaht
    public final void b() {
        m(this.f7851e.f7956a.f7587i, this.f7853g.a());
    }

    @Override // com.google.android.gms.internal.ads.zzaht
    public final void c(int i8) {
        e(this.f7850d, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzahw
    public final void e(String str, int i8) {
        synchronized (this.f7855i) {
            this.f7859m = 2;
            this.f7860n = i8;
            this.f7855i.notify();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        Handler handler;
        Runnable u1Var;
        zzaib zzaibVar = this.f7853g;
        if (zzaibVar == null || zzaibVar.b() == null || this.f7853g.a() == null) {
            return;
        }
        zzahv zzahvVarB = this.f7853g.b();
        zzahvVarB.o7(null);
        zzahvVarB.n7(this);
        zzahvVarB.p7(this);
        zzjj zzjjVar = this.f7851e.f7956a.f7587i;
        zzxq zzxqVarA = this.f7853g.a();
        try {
            if (zzxqVarA.isInitialized()) {
                handler = zzamu.f8138a;
                u1Var = new t1(this, zzjjVar, zzxqVarA);
            } else {
                handler = zzamu.f8138a;
                u1Var = new u1(this, zzxqVarA, zzjjVar, zzahvVarB);
            }
            handler.post(u1Var);
        } catch (RemoteException e8) {
            zzane.e("Fail to check if adapter is initialized.", e8);
            e(this.f7850d, 0);
        }
        long jA = zzbv.m().a();
        while (true) {
            synchronized (this.f7855i) {
                if (this.f7859m == 0) {
                    if (!o(jA)) {
                        this.f7861o = new zzahs().b(this.f7860n).h(zzbv.m().a() - jA).e(this.f7850d).f(this.f7857k.f9900d).i();
                        break;
                    }
                } else {
                    this.f7861o = new zzahs().h(zzbv.m().a() - jA).b(1 == this.f7859m ? 6 : this.f7860n).e(this.f7850d).f(this.f7857k.f9900d).i();
                }
            }
        }
        zzahvVarB.o7(null);
        zzahvVarB.n7(null);
        if (this.f7859m == 1) {
            this.f7854h.a(this.f7850d);
        } else {
            this.f7854h.e(this.f7850d, this.f7860n);
        }
    }

    public final void k(com.google.android.gms.ads.internal.gmsg.zzb zzbVar) {
        this.f7863q = zzbVar;
    }

    public final Future p() {
        Future future = this.f7862p;
        if (future != null) {
            return future;
        }
        zzanz zzanzVar = (zzanz) d();
        this.f7862p = zzanzVar;
        return zzanzVar;
    }

    public final zzahq q() {
        zzahq zzahqVar;
        synchronized (this.f7855i) {
            zzahqVar = this.f7861o;
        }
        return zzahqVar;
    }

    public final zzwx r() {
        return this.f7857k;
    }
}
