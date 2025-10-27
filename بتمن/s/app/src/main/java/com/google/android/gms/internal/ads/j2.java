package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class j2 extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ zzajm f6755d;

    j2(zzajm zzajmVar) {
        this.f6755d = zzajmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        zznm zznmVar = new zznm(this.f6755d.f7990f, this.f6755d.f7991g.f8152g);
        synchronized (this.f6755d.f7985a) {
            try {
                zzbv.o();
                zznp.a(this.f6755d.f7992h, zznmVar);
            } catch (IllegalArgumentException e8) {
                zzane.e("Cannot config CSI reporter.", e8);
            }
        }
    }
}
