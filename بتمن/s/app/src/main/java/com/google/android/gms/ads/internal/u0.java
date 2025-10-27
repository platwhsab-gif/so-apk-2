package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzqs;

/* loaded from: classes.dex */
final class u0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzqs f5172g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzq f5173h;

    u0(zzq zzqVar, zzqs zzqsVar) {
        this.f5173h = zzqVar;
        this.f5172g = zzqsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5173h.f5192l.B.get(this.f5172g.y()).O3(this.f5172g);
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
