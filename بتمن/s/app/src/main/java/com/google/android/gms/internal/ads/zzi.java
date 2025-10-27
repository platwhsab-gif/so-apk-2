package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzi implements zzaa {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f9142a;

    public zzi(Handler handler) {
        this.f9142a = new hg(this, handler);
    }

    @Override // com.google.android.gms.internal.ads.zzaa
    public final void a(zzr<?> zzrVar, zzx<?> zzxVar, Runnable runnable) {
        zzrVar.B();
        zzrVar.s("post-response");
        this.f9142a.execute(new mg(this, zzrVar, zzxVar, runnable));
    }

    @Override // com.google.android.gms.internal.ads.zzaa
    public final void b(zzr<?> zzrVar, zzx<?> zzxVar) {
        a(zzrVar, zzxVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaa
    public final void c(zzr<?> zzrVar, zzae zzaeVar) {
        zzrVar.s("post-error");
        this.f9142a.execute(new mg(this, zzrVar, zzx.b(zzaeVar), null));
    }
}
