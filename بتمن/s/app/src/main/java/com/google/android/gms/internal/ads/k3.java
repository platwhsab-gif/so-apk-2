package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class k3 implements zzanj {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzalz f6806a;

    k3(zzalt zzaltVar, zzalz zzalzVar) {
        this.f6806a = zzalzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzanj
    public final /* synthetic */ zzanz b(Object obj) throws Exception {
        Throwable th = (Throwable) obj;
        zzane.d("Error occurred while dispatching http response in getter.", th);
        zzbv.j().g(th, "HttpGetter.deliverResponse.1");
        return zzano.m(this.f6806a.b());
    }
}
