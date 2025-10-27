package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzff implements zzfo {

    /* renamed from: a, reason: collision with root package name */
    private final zzet f9012a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f9013b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzab f9014c;

    /* renamed from: d, reason: collision with root package name */
    private zzvs f9015d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9016e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzwb> f9017f = new ef(this);

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzwb> f9018g = new ff(this);

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzwb> f9019h = new gf(this);

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzwb> f9020i = new hf(this);

    public zzff(zzet zzetVar, zzvf zzvfVar, Context context) {
        this.f9012a = zzetVar;
        this.f9013b = context;
        this.f9014c = new com.google.android.gms.ads.internal.gmsg.zzab(context);
        zzvs zzvsVarG = zzvfVar.g(null);
        this.f9015d = zzvsVarG;
        zzvsVarG.b(new af(this), new bf(this));
        String strValueOf = String.valueOf(zzetVar.f8985k.d());
        zzane.f(strValueOf.length() != 0 ? "Core JS tracking ad unit: ".concat(strValueOf) : new String("Core JS tracking ad unit: "));
    }

    static /* synthetic */ boolean f(zzff zzffVar, boolean z8) {
        zzffVar.f9016e = true;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzfo
    public final void a(JSONObject jSONObject, boolean z8) {
        this.f9015d.b(new cf(this, jSONObject), new zzaon());
    }

    @Override // com.google.android.gms.internal.ads.zzfo
    public final boolean b() {
        return this.f9016e;
    }

    @Override // com.google.android.gms.internal.ads.zzfo
    public final void c() {
        this.f9015d.b(new df(this), new zzaon());
        this.f9015d.e();
    }

    final void e(zzwb zzwbVar) {
        zzwbVar.T("/updateActiveView", this.f9017f);
        zzwbVar.T("/untrackActiveViewUnit", this.f9018g);
        zzwbVar.T("/visibilityChanged", this.f9019h);
        if (zzbv.C().v(this.f9013b)) {
            zzwbVar.T("/logScionEvent", this.f9020i);
        }
    }

    final void h(zzwb zzwbVar) {
        zzwbVar.O("/visibilityChanged", this.f9019h);
        zzwbVar.O("/untrackActiveViewUnit", this.f9018g);
        zzwbVar.O("/updateActiveView", this.f9017f);
        if (zzbv.C().v(this.f9013b)) {
            zzwbVar.O("/logScionEvent", this.f9020i);
        }
    }
}
