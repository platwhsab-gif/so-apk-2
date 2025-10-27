package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes.dex */
final class gh implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzok f6662a;

    gh(zzok zzokVar) {
        this.f6662a = zzokVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map<String, String> map) {
        try {
            this.f6662a.f9651k = Long.valueOf(Long.parseLong(map.get("timestamp")));
        } catch (NumberFormatException unused) {
            zzane.a("Failed to call parse unconfirmedClickTimestamp.");
        }
        this.f6662a.f9650j = map.get("id");
        String str = map.get("asset_id");
        if (this.f6662a.f9648h == null) {
            zzane.f("Received unconfirmed click but UnconfirmedClickListener is null.");
            return;
        }
        try {
            this.f6662a.f9648h.F0(str);
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
