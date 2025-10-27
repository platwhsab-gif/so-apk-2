package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class k1 implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaft f6802a;

    k1(zzaft zzaftVar) {
        this.f6802a = zzaftVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        synchronized (this.f6802a.f7722b) {
            if (this.f6802a.f7725e.isDone()) {
                return;
            }
            zzafz zzafzVar = new zzafz(-2, map);
            if (this.f6802a.f7723c.equals(zzafzVar.k())) {
                String strC = zzafzVar.c();
                if (strC == null) {
                    zzane.i("URL missing in loadAdUrl GMSG.");
                    return;
                }
                if (strC.contains("%40mediation_adapters%40")) {
                    String strReplaceAll = strC.replaceAll("%40mediation_adapters%40", zzajw.a(this.f6802a.f7721a, map.get("check_adapters"), this.f6802a.f7724d));
                    zzafzVar.e(strReplaceAll);
                    String strValueOf = String.valueOf(strReplaceAll);
                    zzakb.l(strValueOf.length() != 0 ? "Ad request URL modified to ".concat(strValueOf) : new String("Ad request URL modified to "));
                }
                this.f6802a.f7725e.b(zzafzVar);
            }
        }
    }
}
