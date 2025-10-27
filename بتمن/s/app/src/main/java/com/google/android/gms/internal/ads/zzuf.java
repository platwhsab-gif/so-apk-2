package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Map;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzuf extends zzus<zzwb> implements zzuo, zzuu {

    /* renamed from: h, reason: collision with root package name */
    private final zzasv f9853h;

    /* JADX WARN: Multi-variable type inference failed */
    public zzuf(Context context, zzang zzangVar) throws zzarg {
        try {
            zzasv zzasvVar = new zzasv(new zzash(context));
            this.f9853h = zzasvVar;
            zzasvVar.setWillNotDraw(true);
            zzasvVar.j(new zzasx(this) { // from class: com.google.android.gms.internal.ads.lj

                /* renamed from: g, reason: collision with root package name */
                private final zzuf f6879g;

                {
                    this.f6879g = this;
                }

                @Override // com.google.android.gms.internal.ads.zzasx
                public final boolean x(zzasu zzasuVar) {
                    return this.f6879g.J(zzasuVar.f8356b);
                }
            });
            zzasvVar.k(new zzasz(this) { // from class: com.google.android.gms.internal.ads.mj

                /* renamed from: g, reason: collision with root package name */
                private final zzuf f6918g;

                {
                    this.f6918g = this;
                }

                @Override // com.google.android.gms.internal.ads.zzasz
                public final void r(zzasu zzasuVar) {
                    this.f6918g.J(zzasuVar.f8356b);
                }
            });
            zzasvVar.addJavascriptInterface(new sj(this), "GoogleJsInterface");
            zzbv.f().l(context, zzangVar.f8152g, zzasvVar.getSettings());
        } catch (Throwable th) {
            throw new zzarg("Init failed.", th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void F(String str) {
        t(String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head></html>", str));
    }

    @Override // com.google.android.gms.internal.ads.zzus
    public final /* bridge */ /* synthetic */ zzwb G() {
        return this;
    }

    final /* synthetic */ void K(String str) {
        this.f9853h.a(str);
    }

    final /* synthetic */ void L(String str) {
        this.f9853h.loadUrl(str);
    }

    final /* synthetic */ void M(String str) {
        this.f9853h.loadData(str, "text/html", "UTF-8");
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzue
    public final void P(String str, JSONObject jSONObject) {
        zzup.d(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzve
    public final void a(final String str) {
        zzaoe.f8157a.execute(new Runnable(this, str) { // from class: com.google.android.gms.internal.ads.qj

            /* renamed from: g, reason: collision with root package name */
            private final zzuf f7055g;

            /* renamed from: h, reason: collision with root package name */
            private final String f7056h;

            {
                this.f7055g = this;
                this.f7056h = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7055g.K(this.f7056h);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void c(final zzuv zzuvVar) {
        this.f9853h.l(new zzata(zzuvVar) { // from class: com.google.android.gms.internal.ads.pj

            /* renamed from: g, reason: collision with root package name */
            private final zzuv f7023g;

            {
                this.f7023g = zzuvVar;
            }

            @Override // com.google.android.gms.internal.ads.zzata
            public final void m(zzasu zzasuVar) {
                this.f7023g.a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void d(String str, Map map) {
        zzup.b(this, str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void destroy() {
        this.f9853h.destroy();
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
    public final void t(final String str) {
        zzaoe.f8157a.execute(new Runnable(this, str) { // from class: com.google.android.gms.internal.ads.nj

            /* renamed from: g, reason: collision with root package name */
            private final zzuf f6948g;

            /* renamed from: h, reason: collision with root package name */
            private final String f6949h;

            {
                this.f6948g = this;
                this.f6949h = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6948g.M(this.f6949h);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void y(final String str) {
        zzaoe.f8157a.execute(new Runnable(this, str) { // from class: com.google.android.gms.internal.ads.oj

            /* renamed from: g, reason: collision with root package name */
            private final zzuf f6972g;

            /* renamed from: h, reason: collision with root package name */
            private final String f6973h;

            {
                this.f6972g = this;
                this.f6973h = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6972g.L(this.f6973h);
            }
        });
    }
}
