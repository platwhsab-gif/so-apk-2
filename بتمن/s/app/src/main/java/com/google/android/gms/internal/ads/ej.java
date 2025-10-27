package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Random;

/* loaded from: classes.dex */
final class ej extends zzki {

    /* renamed from: g, reason: collision with root package name */
    private final zzkh f6601g;

    ej(zzkh zzkhVar) {
        this.f6601g = zzkhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void C0() throws RemoteException {
        if (kj.b()) {
            int iIntValue = ((Integer) zzkb.g().c(zznk.G1)).intValue();
            int iIntValue2 = ((Integer) zzkb.g().c(zznk.H1)).intValue();
            if (iIntValue <= 0 || iIntValue2 < 0) {
                zzbv.s().m();
            } else {
                zzakk.f8052h.postDelayed(fj.f6626g, iIntValue + new Random().nextInt(iIntValue2 + 1));
            }
        }
        this.f6601g.C0();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void D0(int i8) throws RemoteException {
        this.f6601g.D0(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void h0() throws RemoteException {
        this.f6601g.h0();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void i() throws RemoteException {
        this.f6601g.i();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void j0() throws RemoteException {
        this.f6601g.j0();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void m0() throws RemoteException {
        this.f6601g.m0();
    }

    @Override // com.google.android.gms.internal.ads.zzkh
    public final void v0() throws RemoteException {
        this.f6601g.v0();
    }
}
