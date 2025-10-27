package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.gmsg.zzag;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class zk implements zzag {

    /* renamed from: a, reason: collision with root package name */
    private final zzvs f7414a;

    /* renamed from: b, reason: collision with root package name */
    private final zzaoj f7415b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzwq f7416c;

    public zk(zzwq zzwqVar, zzvs zzvsVar, zzaoj zzaojVar) {
        this.f7416c = zzwqVar;
        this.f7414a = zzvsVar;
        this.f7415b = zzaojVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzag
    public final void a(String str) {
        try {
            if (str == null) {
                this.f7415b.c(new zzwe());
            } else {
                this.f7415b.c(new zzwe(str));
            }
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            this.f7414a.e();
            throw th;
        }
        this.f7414a.e();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzag
    public final void b(JSONObject jSONObject) {
        try {
            try {
                this.f7415b.b(this.f7416c.f9893a.a(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e8) {
                this.f7415b.b(e8);
            }
        } finally {
            this.f7414a.e();
        }
    }
}
