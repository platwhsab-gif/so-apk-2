package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzqs;

/* loaded from: classes.dex */
final class y implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzqs f5183g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbc f5184h;

    y(zzbc zzbcVar, zzqs zzqsVar) {
        this.f5184h = zzbcVar;
        this.f5183g = zzqsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5184h.f5192l.B.get(this.f5183g.y()).O3(this.f5183g);
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
