package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class o implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzos f6952a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzabv f6953b;

    o(zzabv zzabvVar, zzos zzosVar) {
        this.f6953b = zzabvVar;
        this.f6952a = zzosVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        this.f6953b.n(this.f6952a, map.get("asset"));
    }
}
