package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbo;
import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.Callable;

@zzadh
/* loaded from: classes.dex */
public final class zzarc {
    public static zzanz<zzaqw> a(final Context context, final zzang zzangVar, final String str, final zzci zzciVar, final com.google.android.gms.ads.internal.zzw zzwVar) {
        return zzano.b(zzano.m(null), new zzanj(context, zzciVar, zzangVar, zzwVar, str) { // from class: com.google.android.gms.internal.ads.g6

            /* renamed from: a, reason: collision with root package name */
            private final Context f6644a;

            /* renamed from: b, reason: collision with root package name */
            private final zzci f6645b;

            /* renamed from: c, reason: collision with root package name */
            private final zzang f6646c;

            /* renamed from: d, reason: collision with root package name */
            private final com.google.android.gms.ads.internal.zzw f6647d;

            /* renamed from: e, reason: collision with root package name */
            private final String f6648e;

            {
                this.f6644a = context;
                this.f6645b = zzciVar;
                this.f6646c = zzangVar;
                this.f6647d = zzwVar;
                this.f6648e = str;
            }

            @Override // com.google.android.gms.internal.ads.zzanj
            public final zzanz b(Object obj) throws zzarg {
                Context context2 = this.f6644a;
                zzci zzciVar2 = this.f6645b;
                zzang zzangVar2 = this.f6646c;
                com.google.android.gms.ads.internal.zzw zzwVar2 = this.f6647d;
                String str2 = this.f6648e;
                zzbv.g();
                zzaqw zzaqwVarB = zzarc.b(context2, zzasi.d(), "", false, false, zzciVar2, zzangVar2, null, null, zzwVar2, zzhs.f());
                final zzaoi zzaoiVarE = zzaoi.e(zzaqwVarB);
                zzaqwVarB.y4().w(new zzasd(zzaoiVarE) { // from class: com.google.android.gms.internal.ads.i6

                    /* renamed from: a, reason: collision with root package name */
                    private final zzaoi f6726a;

                    {
                        this.f6726a = zzaoiVarE;
                    }

                    @Override // com.google.android.gms.internal.ads.zzasd
                    public final void a(boolean z8) {
                        this.f6726a.f();
                    }
                });
                zzaqwVarB.loadUrl(str2);
                return zzaoiVarE;
            }
        }, zzaoe.f8157a);
    }

    public static zzaqw b(final Context context, final zzasi zzasiVar, final String str, final boolean z8, final boolean z9, final zzci zzciVar, final zzang zzangVar, final zznx zznxVar, final zzbo zzboVar, final com.google.android.gms.ads.internal.zzw zzwVar, final zzhs zzhsVar) throws zzarg {
        zznk.a(context);
        if (((Boolean) zzkb.g().c(zznk.Y0)).booleanValue()) {
            return zzaso.a(context, zzasiVar, str, z9, z8, zzciVar, zzangVar, zznxVar, zzboVar, zzwVar, zzhsVar);
        }
        try {
            return (zzaqw) zzaml.b(new Callable(context, zzasiVar, str, z8, z9, zzciVar, zzangVar, zznxVar, zzboVar, zzwVar, zzhsVar) { // from class: com.google.android.gms.internal.ads.h6

                /* renamed from: a, reason: collision with root package name */
                private final Context f6682a;

                /* renamed from: b, reason: collision with root package name */
                private final zzasi f6683b;

                /* renamed from: c, reason: collision with root package name */
                private final String f6684c;

                /* renamed from: d, reason: collision with root package name */
                private final boolean f6685d;

                /* renamed from: e, reason: collision with root package name */
                private final boolean f6686e;

                /* renamed from: f, reason: collision with root package name */
                private final zzci f6687f;

                /* renamed from: g, reason: collision with root package name */
                private final zzang f6688g;

                /* renamed from: h, reason: collision with root package name */
                private final zznx f6689h;

                /* renamed from: i, reason: collision with root package name */
                private final zzbo f6690i;

                /* renamed from: j, reason: collision with root package name */
                private final com.google.android.gms.ads.internal.zzw f6691j;

                /* renamed from: k, reason: collision with root package name */
                private final zzhs f6692k;

                {
                    this.f6682a = context;
                    this.f6683b = zzasiVar;
                    this.f6684c = str;
                    this.f6685d = z8;
                    this.f6686e = z9;
                    this.f6687f = zzciVar;
                    this.f6688g = zzangVar;
                    this.f6689h = zznxVar;
                    this.f6690i = zzboVar;
                    this.f6691j = zzwVar;
                    this.f6692k = zzhsVar;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = this.f6682a;
                    zzasi zzasiVar2 = this.f6683b;
                    String str2 = this.f6684c;
                    boolean z10 = this.f6685d;
                    boolean z11 = this.f6686e;
                    zzarh zzarhVar = new zzarh(j6.p(context2, zzasiVar2, str2, z10, z11, this.f6687f, this.f6688g, this.f6689h, this.f6690i, this.f6691j, this.f6692k));
                    zzarhVar.setWebViewClient(zzbv.h().f(zzarhVar, z11));
                    zzarhVar.setWebChromeClient(new zzaqo(zzarhVar));
                    return zzarhVar;
                }
            });
        } catch (Throwable th) {
            throw new zzarg("Webview initialization failed.", th);
        }
    }
}
