package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzoq;
import com.google.android.gms.internal.ads.zzqz;

/* loaded from: classes.dex */
final class w implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzoq f5178g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbc f5179h;

    w(zzbc zzbcVar, zzoq zzoqVar) {
        this.f5179h = zzbcVar;
        this.f5178g = zzoqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzqz zzqzVar = this.f5179h.f5192l.f5329y;
            if (zzqzVar != null) {
                zzqzVar.A4(this.f5178g);
                this.f5179h.a8(this.f5178g.r());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
