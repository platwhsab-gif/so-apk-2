package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzacq implements zzacm<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private zzanz<zzaqw> f7538a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.gmsg.zzab f7539b;

    /* renamed from: c, reason: collision with root package name */
    private final zzpe f7540c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f7541d;

    /* renamed from: e, reason: collision with root package name */
    private final zzang f7542e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzbc f7543f;

    /* renamed from: g, reason: collision with root package name */
    private final zzci f7544g;

    /* renamed from: h, reason: collision with root package name */
    private String f7545h;

    public zzacq(Context context, com.google.android.gms.ads.internal.zzbc zzbcVar, String str, zzci zzciVar, zzang zzangVar) {
        zzane.h("Webview loading for native ads.");
        this.f7541d = context;
        this.f7543f = zzbcVar;
        this.f7544g = zzciVar;
        this.f7542e = zzangVar;
        this.f7545h = str;
        zzbv.g();
        zzanz<zzaqw> zzanzVarA = zzarc.a(context, zzangVar, (String) zzkb.g().c(zznk.P2), zzciVar, zzbcVar.u0());
        this.f7539b = new com.google.android.gms.ads.internal.gmsg.zzab(context);
        this.f7540c = new zzpe(zzbcVar, str);
        zzanz<zzaqw> zzanzVarB = zzano.b(zzanzVarA, new zzanj(this) { // from class: com.google.android.gms.internal.ads.z

            /* renamed from: a, reason: collision with root package name */
            private final zzacq f7390a;

            {
                this.f7390a = this;
            }

            @Override // com.google.android.gms.internal.ads.zzanj
            public final zzanz b(Object obj) {
                return this.f7390a.f((zzaqw) obj);
            }
        }, zzaoe.f8158b);
        this.f7538a = zzanzVarB;
        zzanm.a(zzanzVarB, "WebViewNativeAdsUtil.constructor");
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void O(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        zzano.g(this.f7538a, new g0(this, str, zzvVar), zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void P(String str, JSONObject jSONObject) {
        zzano.g(this.f7538a, new h0(this, str, jSONObject), zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        zzano.g(this.f7538a, new f0(this, str, zzvVar), zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void U() {
        zzano.g(this.f7538a, new i0(this), zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final zzanz<JSONObject> V(final JSONObject jSONObject) {
        return zzano.b(this.f7538a, new zzanj(this, jSONObject) { // from class: com.google.android.gms.internal.ads.b0

            /* renamed from: a, reason: collision with root package name */
            private final zzacq f6473a;

            /* renamed from: b, reason: collision with root package name */
            private final JSONObject f6474b;

            {
                this.f6473a = this;
                this.f6474b = jSONObject;
            }

            @Override // com.google.android.gms.internal.ads.zzanj
            public final zzanz b(Object obj) {
                return this.f6473a.d(this.f6474b, (zzaqw) obj);
            }
        }, zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final zzanz<JSONObject> W(final JSONObject jSONObject) {
        return zzano.b(this.f7538a, new zzanj(this, jSONObject) { // from class: com.google.android.gms.internal.ads.a0

            /* renamed from: a, reason: collision with root package name */
            private final zzacq f6441a;

            /* renamed from: b, reason: collision with root package name */
            private final JSONObject f6442b;

            {
                this.f6441a = this;
                this.f6442b = jSONObject;
            }

            @Override // com.google.android.gms.internal.ads.zzanj
            public final zzanz b(Object obj) {
                return this.f6441a.e(this.f6442b, (zzaqw) obj);
            }
        }, zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final zzanz<JSONObject> X(final JSONObject jSONObject) {
        return zzano.b(this.f7538a, new zzanj(this, jSONObject) { // from class: com.google.android.gms.internal.ads.d0

            /* renamed from: a, reason: collision with root package name */
            private final zzacq f6537a;

            /* renamed from: b, reason: collision with root package name */
            private final JSONObject f6538b;

            {
                this.f6537a = this;
                this.f6538b = jSONObject;
            }

            @Override // com.google.android.gms.internal.ads.zzanj
            public final zzanz b(Object obj) {
                return this.f6537a.a(this.f6538b, (zzaqw) obj);
            }
        }, zzaoe.f8157a);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final zzanz<JSONObject> Y(final JSONObject jSONObject) {
        return zzano.b(this.f7538a, new zzanj(this, jSONObject) { // from class: com.google.android.gms.internal.ads.c0

            /* renamed from: a, reason: collision with root package name */
            private final zzacq f6506a;

            /* renamed from: b, reason: collision with root package name */
            private final JSONObject f6507b;

            {
                this.f6506a = this;
                this.f6507b = jSONObject;
            }

            @Override // com.google.android.gms.internal.ads.zzanj
            public final zzanz b(Object obj) {
                return this.f6506a.c(this.f6507b, (zzaqw) obj);
            }
        }, zzaoe.f8157a);
    }

    final /* synthetic */ zzanz a(JSONObject jSONObject, zzaqw zzaqwVar) throws Exception {
        jSONObject.put("ads_id", this.f7545h);
        zzaqwVar.q("google.afma.nativeAds.handleDownloadedImpressionPing", jSONObject);
        return zzano.m(new JSONObject());
    }

    final /* synthetic */ zzanz c(JSONObject jSONObject, zzaqw zzaqwVar) throws Exception {
        jSONObject.put("ads_id", this.f7545h);
        zzaqwVar.q("google.afma.nativeAds.handleImpressionPing", jSONObject);
        return zzano.m(new JSONObject());
    }

    final /* synthetic */ zzanz d(JSONObject jSONObject, zzaqw zzaqwVar) throws Exception {
        jSONObject.put("ads_id", this.f7545h);
        zzaqwVar.q("google.afma.nativeAds.handleClickGmsg", jSONObject);
        return zzano.m(new JSONObject());
    }

    final /* synthetic */ zzanz e(JSONObject jSONObject, zzaqw zzaqwVar) throws Exception {
        jSONObject.put("ads_id", this.f7545h);
        zzaoj zzaojVar = new zzaoj();
        zzaqwVar.T("/nativeAdPreProcess", new e0(this, zzaqwVar, zzaojVar));
        zzaqwVar.q("google.afma.nativeAds.preProcessJsonGmsg", jSONObject);
        return zzaojVar;
    }

    final /* synthetic */ zzanz f(zzaqw zzaqwVar) throws Exception {
        zzane.h("Javascript has loaded for native ads.");
        zzasc zzascVarY4 = zzaqwVar.y4();
        com.google.android.gms.ads.internal.zzbc zzbcVar = this.f7543f;
        zzascVarY4.h(zzbcVar, zzbcVar, zzbcVar, zzbcVar, zzbcVar, false, null, new com.google.android.gms.ads.internal.zzx(this.f7541d, null, null), null, null);
        zzaqwVar.T("/logScionEvent", this.f7539b);
        zzaqwVar.T("/logScionEvent", this.f7540c);
        return zzano.m(zzaqwVar);
    }
}
