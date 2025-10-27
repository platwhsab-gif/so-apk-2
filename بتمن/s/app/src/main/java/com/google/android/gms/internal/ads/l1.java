package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class l1 implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaft f6850a;

    l1(zzaft zzaftVar) {
        this.f6850a = zzaftVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        synchronized (this.f6850a.f7722b) {
            if (this.f6850a.f7725e.isDone()) {
                return;
            }
            zzafz zzafzVar = new zzafz(-2, map);
            if (this.f6850a.f7723c.equals(zzafzVar.k())) {
                this.f6850a.f7725e.b(zzafzVar);
            }
        }
    }
}
