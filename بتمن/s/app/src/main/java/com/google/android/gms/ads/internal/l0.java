package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;

/* loaded from: classes.dex */
final class l0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaji f5064g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzi f5065h;

    l0(zzi zziVar, zzaji zzajiVar) {
        this.f5065h = zziVar;
        this.f5064g = zzajiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5065h.i6(new zzajh(this.f5064g, null, null, null, null, null, null, null));
    }
}
