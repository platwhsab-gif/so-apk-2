package com.google.android.gms.ads.internal;

import com.google.android.gms.ads.internal.gmsg.zzv;
import com.google.android.gms.internal.ads.zzaqw;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
final class l implements zzv<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ CountDownLatch f5063a;

    l(CountDownLatch countDownLatch) {
        this.f5063a = countDownLatch;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        this.f5063a.countDown();
        zzaqwVar.getView().setVisibility(0);
    }
}
