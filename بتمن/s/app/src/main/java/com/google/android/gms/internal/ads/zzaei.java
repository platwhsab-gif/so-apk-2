package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

@zzadh
/* loaded from: classes.dex */
public final class zzaei extends zzaer {

    /* renamed from: g, reason: collision with root package name */
    private final WeakReference<zzadx> f7632g;

    public zzaei(zzadx zzadxVar) {
        this.f7632g = new WeakReference<>(zzadxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaeq
    public final void X0(zzaej zzaejVar) {
        zzadx zzadxVar = this.f7632g.get();
        if (zzadxVar != null) {
            zzadxVar.X0(zzaejVar);
        }
    }
}
