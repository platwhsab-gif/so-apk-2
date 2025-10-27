package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbo;
import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.Callable;

@zzadh
/* loaded from: classes.dex */
public final class zzaso {
    public static zzaqw a(final Context context, final zzasi zzasiVar, final String str, final boolean z8, final boolean z9, final zzci zzciVar, final zzang zzangVar, final zznx zznxVar, final zzbo zzboVar, final com.google.android.gms.ads.internal.zzw zzwVar, final zzhs zzhsVar) throws zzarg {
        try {
            return (zzaqw) zzaml.b(new Callable(context, zzasiVar, str, z8, z9, zzciVar, zzangVar, zznxVar, zzboVar, zzwVar, zzhsVar) { // from class: com.google.android.gms.internal.ads.t6

                /* renamed from: a, reason: collision with root package name */
                private final Context f7146a;

                /* renamed from: b, reason: collision with root package name */
                private final zzasi f7147b;

                /* renamed from: c, reason: collision with root package name */
                private final String f7148c;

                /* renamed from: d, reason: collision with root package name */
                private final boolean f7149d;

                /* renamed from: e, reason: collision with root package name */
                private final boolean f7150e;

                /* renamed from: f, reason: collision with root package name */
                private final zzci f7151f;

                /* renamed from: g, reason: collision with root package name */
                private final zzang f7152g;

                /* renamed from: h, reason: collision with root package name */
                private final zznx f7153h;

                /* renamed from: i, reason: collision with root package name */
                private final zzbo f7154i;

                /* renamed from: j, reason: collision with root package name */
                private final com.google.android.gms.ads.internal.zzw f7155j;

                /* renamed from: k, reason: collision with root package name */
                private final zzhs f7156k;

                {
                    this.f7146a = context;
                    this.f7147b = zzasiVar;
                    this.f7148c = str;
                    this.f7149d = z8;
                    this.f7150e = z9;
                    this.f7151f = zzciVar;
                    this.f7152g = zzangVar;
                    this.f7153h = zznxVar;
                    this.f7154i = zzboVar;
                    this.f7155j = zzwVar;
                    this.f7156k = zzhsVar;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = this.f7146a;
                    zzasi zzasiVar2 = this.f7147b;
                    String str2 = this.f7148c;
                    boolean z10 = this.f7149d;
                    boolean z11 = this.f7150e;
                    u6 u6VarG = u6.G(context2, zzasiVar2, str2, z10, z11, this.f7151f, this.f7152g, this.f7153h, this.f7154i, this.f7155j, this.f7156k);
                    zzarh zzarhVar = new zzarh(u6VarG);
                    zzasj zzasjVar = new zzasj(zzarhVar, z11);
                    u6VarG.setWebChromeClient(new zzaqo(zzarhVar));
                    u6VarG.j(zzasjVar);
                    u6VarG.p(zzasjVar);
                    u6VarG.l(zzasjVar);
                    u6VarG.k(zzasjVar);
                    u6VarG.D(zzasjVar);
                    return zzarhVar;
                }
            });
        } catch (Throwable th) {
            zzbv.j().g(th, "AdWebViewFactory.newAdWebView2");
            throw new zzarg("Webview initialization failed.", th);
        }
    }
}
