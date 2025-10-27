package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzabl;
import com.google.android.gms.internal.ads.zzaej;
import com.google.android.gms.internal.ads.zzait;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarg;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzny;

/* loaded from: classes.dex */
final class m0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzaji f5067g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzait f5068h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zznx f5069i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ zzi f5070j;

    m0(zzi zziVar, zzaji zzajiVar, zzait zzaitVar, zznx zznxVar) {
        this.f5070j = zziVar;
        this.f5067g = zzajiVar;
        this.f5068h = zzaitVar;
        this.f5069i = zznxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaej zzaejVar = this.f5067g.f7957b;
        if (zzaejVar.f7656z && this.f5070j.f5192l.H != null) {
            String strP = null;
            if (zzaejVar.f7639i != null) {
                zzbv.f();
                strP = zzakk.P(this.f5067g.f7957b.f7639i);
            }
            zzny zznyVar = new zzny(this.f5070j, strP, this.f5067g.f7957b.f7640j);
            zzi zziVar = this.f5070j;
            zzbw zzbwVar = zziVar.f5192l;
            zzbwVar.O = 1;
            try {
                zziVar.f5190j = false;
                zzbwVar.H.J6(zznyVar);
                return;
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
                this.f5070j.f5190j = true;
            }
        }
        zzx zzxVar = new zzx(this.f5070j.f5192l.f5313i, this.f5068h, this.f5067g.f7957b.N);
        try {
            zzaqw zzaqwVarS7 = this.f5070j.S7(this.f5067g, zzxVar, this.f5068h);
            zzaqwVarS7.setOnTouchListener(new o0(this, zzxVar));
            zzaqwVarS7.setOnClickListener(new p0(this, zzxVar));
            zzbw zzbwVar2 = this.f5070j.f5192l;
            zzbwVar2.O = 0;
            zzbv.e();
            zzi zziVar2 = this.f5070j;
            zzbw zzbwVar3 = zziVar2.f5192l;
            zzbwVar2.f5318n = zzabl.a(zzbwVar3.f5313i, zziVar2, this.f5067g, zzbwVar3.f5314j, zzaqwVarS7, zziVar2.f5334s, zziVar2, this.f5069i);
        } catch (zzarg e9) {
            zzane.d("Could not obtain webview.", e9);
            zzakk.f8052h.post(new n0(this));
        }
    }
}
