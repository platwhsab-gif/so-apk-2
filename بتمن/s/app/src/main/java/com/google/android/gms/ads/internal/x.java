package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzos;

/* loaded from: classes.dex */
final class x implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f5180g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzajh f5181h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzbc f5182i;

    x(zzbc zzbcVar, String str, zzajh zzajhVar) {
        this.f5182i = zzbcVar;
        this.f5180g = str;
        this.f5181h = zzajhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5182i.f5192l.B.get(this.f5180g).O3((zzos) this.f5181h.F);
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
