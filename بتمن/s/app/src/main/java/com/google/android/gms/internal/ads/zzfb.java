package com.google.android.gms.internal.ads;

import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzfb implements zzfo {

    /* renamed from: a, reason: collision with root package name */
    private final zzet f9007a;

    /* renamed from: b, reason: collision with root package name */
    private final zzaqw f9008b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> f9009c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> f9010d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> f9011e;

    public zzfb(zzet zzetVar, zzaqw zzaqwVar) {
        xe xeVar = new xe(this);
        this.f9009c = xeVar;
        ye yeVar = new ye(this);
        this.f9010d = yeVar;
        ze zeVar = new ze(this);
        this.f9011e = zeVar;
        this.f9007a = zzetVar;
        this.f9008b = zzaqwVar;
        zzaqwVar.T("/updateActiveView", xeVar);
        zzaqwVar.T("/untrackActiveViewUnit", yeVar);
        zzaqwVar.T("/visibilityChanged", zeVar);
        String strValueOf = String.valueOf(zzetVar.f8985k.d());
        zzane.f(strValueOf.length() != 0 ? "Custom JS tracking ad unit: ".concat(strValueOf) : new String("Custom JS tracking ad unit: "));
    }

    @Override // com.google.android.gms.internal.ads.zzfo
    public final void a(JSONObject jSONObject, boolean z8) {
        if (z8) {
            this.f9007a.l(this);
        } else {
            this.f9008b.q("AFMA_updateActiveView", jSONObject);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfo
    public final boolean b() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzfo
    public final void c() {
        zzaqw zzaqwVar = this.f9008b;
        zzaqwVar.O("/visibilityChanged", this.f9011e);
        zzaqwVar.O("/untrackActiveViewUnit", this.f9010d);
        zzaqwVar.O("/updateActiveView", this.f9009c);
    }
}
