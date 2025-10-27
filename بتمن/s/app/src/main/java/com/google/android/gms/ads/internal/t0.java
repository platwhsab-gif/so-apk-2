package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzoq;
import com.google.android.gms.internal.ads.zzqz;

/* loaded from: classes.dex */
final class t0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzoq f5168g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzq f5169h;

    t0(zzq zzqVar, zzoq zzoqVar) {
        this.f5169h = zzqVar;
        this.f5168g = zzoqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzqz zzqzVar = this.f5169h.f5192l.f5329y;
            if (zzqzVar != null) {
                zzqzVar.A4(this.f5168g);
                this.f5169h.V7(this.f5168g.r());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
