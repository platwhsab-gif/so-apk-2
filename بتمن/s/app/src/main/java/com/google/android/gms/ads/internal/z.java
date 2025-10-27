package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzjj;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class z implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ WeakReference f5185g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbl f5186h;

    z(zzbl zzblVar, WeakReference weakReference) {
        this.f5186h = zzblVar;
        this.f5185g = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbl.e(this.f5186h, false);
        zza zzaVar = (zza) this.f5185g.get();
        if (zzaVar != null) {
            zzjj zzjjVar = this.f5186h.f5271c;
            if (zzaVar.G7(zzjjVar)) {
                zzaVar.P6(zzjjVar);
            } else {
                zzane.h("Ad is not visible. Not refreshing ad.");
                zzaVar.f5191k.j(zzjjVar);
            }
        }
    }
}
