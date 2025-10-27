package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.Predicate;
import java.util.Map;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzuw implements zzuo, zzuu {

    /* renamed from: g, reason: collision with root package name */
    private final zzaqw f9856g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f9857h;

    public zzuw(Context context, zzang zzangVar, zzci zzciVar, com.google.android.gms.ads.internal.zzw zzwVar) throws zzarg {
        this.f9857h = context;
        zzbv.g();
        zzaqw zzaqwVarB = zzarc.b(context, zzasi.d(), "", false, false, zzciVar, zzangVar, null, null, null, zzhs.f());
        this.f9856g = zzaqwVarB;
        zzaqwVarB.getView().setWillNotDraw(true);
    }

    private static void b(Runnable runnable) {
        zzkb.b();
        if (zzamu.y()) {
            runnable.run();
        } else {
            zzakk.f8052h.post(runnable);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void F(String str) {
        b(new xj(this, String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", str)));
    }

    @Override // com.google.android.gms.internal.ads.zzwb
    public final void O(String str, final com.google.android.gms.ads.internal.gmsg.zzv<? super zzwb> zzvVar) {
        this.f9856g.Q1(str, new Predicate(zzvVar) { // from class: com.google.android.gms.internal.ads.vj

            /* renamed from: a, reason: collision with root package name */
            private final com.google.android.gms.ads.internal.gmsg.zzv f7268a;

            {
                this.f7268a = zzvVar;
            }

            @Override // com.google.android.gms.common.util.Predicate
            public final boolean apply(Object obj) {
                com.google.android.gms.ads.internal.gmsg.zzv zzvVar2 = (com.google.android.gms.ads.internal.gmsg.zzv) obj;
                return (zzvVar2 instanceof ak) && ((ak) zzvVar2).f6468a.equals(this.f7268a);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzue
    public final void P(String str, JSONObject jSONObject) {
        zzup.d(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzwb
    public final void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzwb> zzvVar) {
        this.f9856g.T(str, new ak(this, zzvVar));
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzve
    public final void a(final String str) {
        b(new Runnable(this, str) { // from class: com.google.android.gms.internal.ads.uj

            /* renamed from: g, reason: collision with root package name */
            private final zzuw f7219g;

            /* renamed from: h, reason: collision with root package name */
            private final String f7220h;

            {
                this.f7219g = this;
                this.f7220h = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7219g.f(this.f7220h);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void c(zzuv zzuvVar) {
        zzasc zzascVarY4 = this.f9856g.y4();
        zzuvVar.getClass();
        zzascVarY4.p(wj.b(zzuvVar));
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void d(String str, Map map) {
        zzup.b(this, str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void destroy() {
        this.f9856g.destroy();
    }

    final /* synthetic */ void f(String str) {
        this.f9856g.a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    public final void n(String str, String str2) {
        zzup.a(this, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final zzwc o() {
        return new zzwd(this);
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void q(String str, JSONObject jSONObject) {
        zzup.c(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void t(String str) {
        b(new yj(this, str));
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void y(String str) {
        b(new zj(this, str));
    }
}
