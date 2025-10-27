package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzoo;
import com.google.android.gms.internal.ads.zzqw;

/* loaded from: classes.dex */
final class s0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzoo f5162g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzq f5163h;

    s0(zzq zzqVar, zzoo zzooVar) {
        this.f5163h = zzqVar;
        this.f5162g = zzooVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzqw zzqwVar = this.f5163h.f5192l.f5328x;
            if (zzqwVar != null) {
                zzqwVar.R1(this.f5162g);
                this.f5163h.V7(this.f5162g.r());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
