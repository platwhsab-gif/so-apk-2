package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class j1 implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaft f6754a;

    j1(zzaft zzaftVar) {
        this.f6754a = zzaftVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        synchronized (this.f6754a.f7722b) {
            if (this.f6754a.f7725e.isDone()) {
                return;
            }
            if (this.f6754a.f7723c.equals(map.get("request_id"))) {
                zzafz zzafzVar = new zzafz(1, map);
                String strB = zzafzVar.b();
                String strValueOf = String.valueOf(zzafzVar.g());
                StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 24 + strValueOf.length());
                sb.append("Invalid ");
                sb.append(strB);
                sb.append(" request error: ");
                sb.append(strValueOf);
                zzane.i(sb.toString());
                this.f6754a.f7725e.b(zzafzVar);
            }
        }
    }
}
