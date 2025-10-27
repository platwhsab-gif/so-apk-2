package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;

@zzadh
/* loaded from: classes.dex */
public abstract class zzabh extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    protected final zzabm f7478d;

    /* renamed from: e, reason: collision with root package name */
    protected final Context f7479e;

    /* renamed from: f, reason: collision with root package name */
    protected final Object f7480f;

    /* renamed from: g, reason: collision with root package name */
    protected final Object f7481g;

    /* renamed from: h, reason: collision with root package name */
    protected final zzaji f7482h;

    /* renamed from: i, reason: collision with root package name */
    protected zzaej f7483i;

    protected zzabh(Context context, zzaji zzajiVar, zzabm zzabmVar) {
        super(true);
        this.f7480f = new Object();
        this.f7481g = new Object();
        this.f7479e = context;
        this.f7482h = zzajiVar;
        this.f7483i = zzajiVar.f7957b;
        this.f7478d = zzabmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        synchronized (this.f7480f) {
            zzane.f("AdRendererBackgroundTask started.");
            int i8 = this.f7482h.f7960e;
            try {
                k(SystemClock.elapsedRealtime());
            } catch (zzabk e8) {
                int iA = e8.a();
                if (iA == 3 || iA == -1) {
                    zzane.h(e8.getMessage());
                } else {
                    zzane.i(e8.getMessage());
                }
                this.f7483i = this.f7483i == null ? new zzaej(iA) : new zzaej(iA, this.f7483i.f7648r);
                zzakk.f8052h.post(new g(this));
                i8 = iA;
            }
            zzakk.f8052h.post(new h(this, j(i8)));
        }
    }

    protected abstract zzajh j(int i8);

    protected abstract void k(long j8) throws zzabk;
}
