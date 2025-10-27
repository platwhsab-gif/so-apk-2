package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public abstract class zzadz implements zzadx, zzalc<Void> {

    /* renamed from: a, reason: collision with root package name */
    private final zzaol<zzaef> f7565a;

    /* renamed from: b, reason: collision with root package name */
    private final zzadx f7566b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f7567c = new Object();

    public zzadz(zzaol<zzaef> zzaolVar, zzadx zzadxVar) {
        this.f7565a = zzaolVar;
        this.f7566b = zzadxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void X0(zzaej zzaejVar) {
        synchronized (this.f7567c) {
            this.f7566b.X0(zzaejVar);
            b();
        }
    }

    @VisibleForTesting
    final boolean a(zzaen zzaenVar, zzaef zzaefVar) {
        try {
            zzaenVar.j4(zzaefVar, new zzaei(this));
            return true;
        } catch (Throwable th) {
            zzane.e("Could not fetch ad response from ad request service due to an Exception.", th);
            zzbv.j().g(th, "AdRequestClientTask.getAdResponseFromService");
            this.f7566b.X0(new zzaej(0));
            return false;
        }
    }

    public abstract void b();

    public abstract zzaen c();

    @Override // com.google.android.gms.internal.ads.zzalc
    public final void cancel() {
        b();
    }

    @Override // com.google.android.gms.internal.ads.zzalc
    public final /* synthetic */ Void d() {
        zzaen zzaenVarC = c();
        if (zzaenVarC != null) {
            this.f7565a.b(new y0(this, zzaenVarC), new z0(this));
            return null;
        }
        this.f7566b.X0(new zzaej(0));
        b();
        return null;
    }
}
