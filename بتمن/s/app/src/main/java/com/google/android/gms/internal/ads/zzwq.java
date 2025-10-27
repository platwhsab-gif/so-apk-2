package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.gmsg.zzf;
import com.google.android.gms.ads.internal.zzbv;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzwq<I, O> implements zzwf<I, O> {

    /* renamed from: a, reason: collision with root package name */
    private final zzwh<O> f9893a;

    /* renamed from: b, reason: collision with root package name */
    private final zzwi<I> f9894b;

    /* renamed from: c, reason: collision with root package name */
    private final zzvf f9895c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9896d;

    zzwq(zzvf zzvfVar, String str, zzwi<I> zzwiVar, zzwh<O> zzwhVar) {
        this.f9895c = zzvfVar;
        this.f9896d = str;
        this.f9894b = zzwiVar;
        this.f9893a = zzwhVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(zzvs zzvsVar, zzwb zzwbVar, I i8, zzaoj<O> zzaojVar) {
        try {
            zzbv.f();
            String strI0 = zzakk.i0();
            zzf.f5044p.a(strI0, new zk(this, zzvsVar, zzaojVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", strI0);
            jSONObject.put("args", this.f9894b.b(i8));
            zzwbVar.q(this.f9896d, jSONObject);
        } catch (Exception e8) {
            try {
                zzaojVar.c(e8);
                zzane.d("Unable to invokeJavaScript", e8);
            } finally {
                zzvsVar.e();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzanz<O> a(I i8) {
        zzaoj zzaojVar = new zzaoj();
        zzvs zzvsVarG = this.f9895c.g(null);
        zzvsVarG.b(new xk(this, zzvsVarG, i8, zzaojVar), new yk(this, zzaojVar, zzvsVarG));
        return zzaojVar;
    }

    @Override // com.google.android.gms.internal.ads.zzanj
    public final zzanz<O> b(I i8) throws Exception {
        return a(i8);
    }
}
