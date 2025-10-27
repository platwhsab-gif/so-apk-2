package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import java.util.concurrent.Executor;

@zzadh
/* loaded from: classes.dex */
public final class zzvf {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9868a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f9869b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9870c;

    /* renamed from: d, reason: collision with root package name */
    private final zzang f9871d;

    /* renamed from: e, reason: collision with root package name */
    private zzalo<zzuu> f9872e;

    /* renamed from: f, reason: collision with root package name */
    private zzalo<zzuu> f9873f;

    /* renamed from: g, reason: collision with root package name */
    private zzvw f9874g;

    /* renamed from: h, reason: collision with root package name */
    private int f9875h;

    public zzvf(Context context, zzang zzangVar, String str) {
        this.f9868a = new Object();
        this.f9875h = 1;
        this.f9870c = str;
        this.f9869b = context.getApplicationContext();
        this.f9871d = zzangVar;
        this.f9872e = new zzvr();
        this.f9873f = new zzvr();
    }

    public zzvf(Context context, zzang zzangVar, String str, zzalo<zzuu> zzaloVar, zzalo<zzuu> zzaloVar2) {
        this(context, zzangVar, str);
        this.f9872e = zzaloVar;
        this.f9873f = zzaloVar2;
    }

    protected final zzvw b(final zzci zzciVar) {
        final zzvw zzvwVar = new zzvw(this.f9873f);
        zzaoe.f8157a.execute(new Runnable(this, zzciVar, zzvwVar) { // from class: com.google.android.gms.internal.ads.bk

            /* renamed from: g, reason: collision with root package name */
            private final zzvf f6499g;

            /* renamed from: h, reason: collision with root package name */
            private final zzci f6500h;

            /* renamed from: i, reason: collision with root package name */
            private final zzvw f6501i;

            {
                this.f6499g = this;
                this.f6500h = zzciVar;
                this.f6501i = zzvwVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6499g.e(this.f6500h, this.f6501i);
            }
        });
        zzvwVar.b(new jk(this, zzvwVar), new kk(this, zzvwVar));
        return zzvwVar;
    }

    final /* synthetic */ void e(zzci zzciVar, final zzvw zzvwVar) {
        try {
            Context context = this.f9869b;
            zzang zzangVar = this.f9871d;
            final zzuu zzufVar = ((Boolean) zzkb.g().c(zznk.Z0)).booleanValue() ? new zzuf(context, zzangVar) : new zzuw(context, zzangVar, zzciVar, null);
            zzufVar.c(new zzuv(this, zzvwVar, zzufVar) { // from class: com.google.android.gms.internal.ads.ck

                /* renamed from: a, reason: collision with root package name */
                private final zzvf f6531a;

                /* renamed from: b, reason: collision with root package name */
                private final zzvw f6532b;

                /* renamed from: c, reason: collision with root package name */
                private final zzuu f6533c;

                {
                    this.f6531a = this;
                    this.f6532b = zzvwVar;
                    this.f6533c = zzufVar;
                }

                @Override // com.google.android.gms.internal.ads.zzuv
                public final void a() {
                    final zzvf zzvfVar = this.f6531a;
                    final zzvw zzvwVar2 = this.f6532b;
                    final zzuu zzuuVar = this.f6533c;
                    zzakk.f8052h.postDelayed(new Runnable(zzvfVar, zzvwVar2, zzuuVar) { // from class: com.google.android.gms.internal.ads.dk

                        /* renamed from: g, reason: collision with root package name */
                        private final zzvf f6575g;

                        /* renamed from: h, reason: collision with root package name */
                        private final zzvw f6576h;

                        /* renamed from: i, reason: collision with root package name */
                        private final zzuu f6577i;

                        {
                            this.f6575g = zzvfVar;
                            this.f6576h = zzvwVar2;
                            this.f6577i = zzuuVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6575g.f(this.f6576h, this.f6577i);
                        }
                    }, lk.f6881b);
                }
            });
            zzufVar.T("/jsLoaded", new fk(this, zzvwVar, zzufVar));
            zzamk zzamkVar = new zzamk();
            gk gkVar = new gk(this, zzciVar, zzufVar, zzamkVar);
            zzamkVar.b(gkVar);
            zzufVar.T("/requestReload", gkVar);
            if (this.f9870c.endsWith(".js")) {
                zzufVar.F(this.f9870c);
            } else if (this.f9870c.startsWith("<html>")) {
                zzufVar.t(this.f9870c);
            } else {
                zzufVar.y(this.f9870c);
            }
            zzakk.f8052h.postDelayed(new hk(this, zzvwVar, zzufVar), lk.f6880a);
        } catch (Throwable th) {
            zzane.d("Error creating webview.", th);
            zzbv.j().g(th, "SdkJavascriptFactory.loadJavascriptEngine");
            zzvwVar.d();
        }
    }

    final /* synthetic */ void f(zzvw zzvwVar, zzuu zzuuVar) {
        synchronized (this.f9868a) {
            if (zzvwVar.c() != -1 && zzvwVar.c() != 1) {
                zzvwVar.d();
                Executor executor = zzaoe.f8157a;
                zzuuVar.getClass();
                executor.execute(ek.a(zzuuVar));
                zzakb.l("Could not receive loaded message in a timely manner. Rejecting.");
            }
        }
    }

    public final zzvs g(zzci zzciVar) {
        synchronized (this.f9868a) {
            zzvw zzvwVar = this.f9874g;
            if (zzvwVar != null && zzvwVar.c() != -1) {
                int i8 = this.f9875h;
                if (i8 == 0) {
                    return this.f9874g.f();
                }
                if (i8 == 1) {
                    this.f9875h = 2;
                    b(null);
                    return this.f9874g.f();
                }
                if (i8 == 2) {
                    return this.f9874g.f();
                }
                return this.f9874g.f();
            }
            this.f9875h = 2;
            zzvw zzvwVarB = b(null);
            this.f9874g = zzvwVarB;
            return zzvwVarB.f();
        }
    }
}
