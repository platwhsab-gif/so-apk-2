package com.google.android.gms.ads.internal;

import com.google.android.gms.ads.internal.gmsg.zzv;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
final class m implements zzv<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ CountDownLatch f5066a;

    m(CountDownLatch countDownLatch) {
        this.f5066a = countDownLatch;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzane.i("Adapter returned an ad, but assets substitution failed");
        this.f5066a.countDown();
        zzaqwVar.destroy();
    }
}
