package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class h1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaef f6674g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzaeq f6675h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzafn f6676i;

    h1(zzafn zzafnVar, zzaef zzaefVar, zzaeq zzaeqVar) {
        this.f6676i = zzafnVar;
        this.f6674g = zzaefVar;
        this.f6675h = zzaeqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaej zzaejVar;
        try {
            zzaejVar = this.f6676i.w3(this.f6674g);
        } catch (Exception e8) {
            zzbv.j().g(e8, "AdRequestServiceImpl.loadAdAsync");
            zzane.e("Could not fetch ad response due to an Exception.", e8);
            zzaejVar = null;
        }
        if (zzaejVar == null) {
            zzaejVar = new zzaej(0);
        }
        try {
            this.f6675h.X0(zzaejVar);
        } catch (RemoteException e9) {
            zzane.e("Fail to forward ad response.", e9);
        }
    }
}
