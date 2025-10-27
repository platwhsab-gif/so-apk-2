package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzov;
import com.google.android.gms.internal.ads.zzrl;

/* loaded from: classes.dex */
final class r0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzov f5155g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzq f5156h;

    r0(zzq zzqVar, zzov zzovVar) {
        this.f5156h = zzqVar;
        this.f5155g = zzovVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzrl zzrlVar = this.f5156h.f5192l.f5330z;
            if (zzrlVar != null) {
                zzrlVar.w4(this.f5155g);
                this.f5156h.V7(this.f5155g.r());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
