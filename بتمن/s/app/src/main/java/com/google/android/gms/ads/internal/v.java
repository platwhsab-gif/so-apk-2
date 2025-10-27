package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzov;
import com.google.android.gms.internal.ads.zzrl;

/* loaded from: classes.dex */
final class v implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzov f5174g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbc f5175h;

    v(zzbc zzbcVar, zzov zzovVar) {
        this.f5175h = zzbcVar;
        this.f5174g = zzovVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzrl zzrlVar = this.f5175h.f5192l.f5330z;
            if (zzrlVar != null) {
                zzrlVar.w4(this.f5174g);
                this.f5175h.a8(this.f5174g.r());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
