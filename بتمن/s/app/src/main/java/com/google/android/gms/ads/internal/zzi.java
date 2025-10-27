package com.google.android.gms.ads.internal;

import android.content.Context;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzaam;
import com.google.android.gms.internal.ads.zzabl;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaej;
import com.google.android.gms.internal.ads.zzait;
import com.google.android.gms.internal.ads.zzaiu;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarc;
import com.google.android.gms.internal.ads.zzarg;
import com.google.android.gms.internal.ads.zzasi;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzod;
import com.google.android.gms.internal.ads.zzxn;

@zzadh
/* loaded from: classes.dex */
public abstract class zzi extends zzd implements zzaf, zzaam {

    /* renamed from: u, reason: collision with root package name */
    private boolean f5336u;

    public zzi(Context context, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar, zzw zzwVar) {
        super(context, zzjnVar, str, zzxnVar, zzangVar, zzwVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaam
    public final void K6() {
        w7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected zzaqw S7(zzaji zzajiVar, zzx zzxVar, zzait zzaitVar) throws zzarg {
        View nextView = this.f5192l.f5316l.getNextView();
        if (nextView instanceof zzaqw) {
            ((zzaqw) nextView).destroy();
        }
        if (nextView != 0) {
            this.f5192l.f5316l.removeView(nextView);
        }
        zzbv.g();
        zzbw zzbwVar = this.f5192l;
        Context context = zzbwVar.f5313i;
        zzasi zzasiVarB = zzasi.b(zzbwVar.f5319o);
        zzbw zzbwVar2 = this.f5192l;
        zzaqw zzaqwVarB = zzarc.b(context, zzasiVarB, zzbwVar2.f5319o.f9315g, false, false, zzbwVar2.f5314j, zzbwVar2.f5315k, this.f5187g, this, this.f5198r, zzajiVar.f7964i);
        if (this.f5192l.f5319o.f9321m == null) {
            H7(zzaqwVarB.getView());
        }
        zzaqwVarB.y4().h(this, this, this, this, this, false, null, zzxVar, this, zzaitVar);
        T7(zzaqwVarB);
        zzaqwVarB.r5(zzajiVar.f7956a.B);
        return zzaqwVarB;
    }

    protected final void T7(zzaqw zzaqwVar) {
        zzaqwVar.T("/trackActiveViewUnit", new k0(this));
    }

    @VisibleForTesting
    final void U7(zzaqw zzaqwVar) {
        zzbw zzbwVar = this.f5192l;
        zzajh zzajhVar = zzbwVar.f5320p;
        if (zzajhVar != null) {
            this.f5194n.d(zzbwVar.f5319o, zzajhVar, zzaqwVar.getView(), zzaqwVar);
            this.f5336u = false;
        } else {
            this.f5336u = true;
            zzane.i("Request to enable ActiveView before adState is available.");
        }
    }

    protected final boolean V7() {
        zzaej zzaejVar;
        zzaji zzajiVar = this.f5192l.f5321q;
        return (zzajiVar == null || (zzaejVar = zzajiVar.f7957b) == null || !zzaejVar.f7633a0) ? false : true;
    }

    @Override // com.google.android.gms.ads.internal.zzaf
    public final void b1() {
        i();
    }

    @Override // com.google.android.gms.ads.internal.zzaf
    public final void d6(View view) {
        zzbw zzbwVar = this.f5192l;
        zzbwVar.N = view;
        i6(new zzajh(zzbwVar.f5321q, null, null, null, null, null, null, null));
    }

    @Override // com.google.android.gms.ads.internal.zzaf
    public final void h2() {
        e();
        c6();
    }

    @Override // com.google.android.gms.internal.ads.zzaam
    public final void j6(int i8, int i9, int i10, int i11) {
        y7();
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected void o7(zzaji zzajiVar, zznx zznxVar) {
        if (zzajiVar.f7960e != -2) {
            zzakk.f8052h.post(new l0(this, zzajiVar));
            return;
        }
        zzjn zzjnVar = zzajiVar.f7959d;
        if (zzjnVar != null) {
            this.f5192l.f5319o = zzjnVar;
        }
        zzaej zzaejVar = zzajiVar.f7957b;
        if (!zzaejVar.f7645o || zzaejVar.I) {
            zzaiu zzaiuVar = this.f5198r.f5342c;
            zzbw zzbwVar = this.f5192l;
            zzakk.f8052h.post(new m0(this, zzajiVar, zzaiuVar.a(zzbwVar.f5313i, zzbwVar.f5315k, zzaejVar), zznxVar));
            return;
        }
        zzbw zzbwVar2 = this.f5192l;
        zzbwVar2.O = 0;
        zzbv.e();
        zzbw zzbwVar3 = this.f5192l;
        zzbwVar2.f5318n = zzabl.a(zzbwVar3.f5313i, this, zzajiVar, zzbwVar3.f5314j, null, this.f5334s, this, zznxVar);
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    protected boolean r7(zzajh zzajhVar, zzajh zzajhVar2) {
        zzbx zzbxVar;
        if (this.f5192l.f() && (zzbxVar = this.f5192l.f5316l) != null) {
            zzbxVar.a().i(zzajhVar2.D);
        }
        try {
            if (zzajhVar2.f7931b != null && !zzajhVar2.f7944o && zzajhVar2.P) {
                if (((Boolean) zzkb.g().c(zznk.Q4)).booleanValue() && !zzajhVar2.f7930a.f9281i.containsKey("sdk_less_server_data")) {
                    try {
                        zzajhVar2.f7931b.h1();
                    } catch (Throwable unused) {
                        zzakb.l("Could not render test Ad label.");
                    }
                }
            }
        } catch (RuntimeException unused2) {
            zzakb.l("Could not render test AdLabel.");
        }
        return super.r7(zzajhVar, zzajhVar2);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void y2(zzod zzodVar) {
        Preconditions.f("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f5192l.H = zzodVar;
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected void z7() {
        super.z7();
        if (this.f5336u) {
            if (((Boolean) zzkb.g().c(zznk.f9452b3)).booleanValue()) {
                U7(this.f5192l.f5320p.f7931b);
            }
        }
    }
}
