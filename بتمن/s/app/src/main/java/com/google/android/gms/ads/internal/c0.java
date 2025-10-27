package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzch;
import com.google.android.gms.internal.ads.zzci;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class c0 implements Callable<zzci> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzbp f4965a;

    c0(zzbp zzbpVar) {
        this.f4965a = zzbpVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzci call() throws Exception {
        return new zzci(zzch.q(this.f4965a.f5276g.f8152g, this.f4965a.f5279j, false));
    }
}
