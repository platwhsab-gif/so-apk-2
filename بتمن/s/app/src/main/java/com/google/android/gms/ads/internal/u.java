package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzoo;
import com.google.android.gms.internal.ads.zzqw;

/* loaded from: classes.dex */
final class u implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzoo f5170g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbc f5171h;

    u(zzbc zzbcVar, zzoo zzooVar) {
        this.f5171h = zzbcVar;
        this.f5170g = zzooVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzqw zzqwVar = this.f5171h.f5192l.f5328x;
            if (zzqwVar != null) {
                zzqwVar.R1(this.f5170g);
                this.f5171h.a8(this.f5170g.r());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
