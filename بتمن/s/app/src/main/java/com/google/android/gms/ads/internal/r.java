package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;

/* loaded from: classes.dex */
final class r implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaji f5153g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbc f5154h;

    r(zzbc zzbcVar, zzaji zzajiVar) {
        this.f5154h = zzbcVar;
        this.f5153g = zzajiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5154h.i6(new zzajh(this.f5153g, null, null, null, null, null, null, null));
    }
}
