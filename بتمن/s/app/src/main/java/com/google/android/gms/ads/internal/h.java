package com.google.android.gms.ads.internal;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzajx;
import com.google.android.gms.internal.ads.zzakk;

@zzadh
/* loaded from: classes.dex */
final class h extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    private final int f5049d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzal f5050e;

    public h(zzal zzalVar, int i8) {
        this.f5050e = zzalVar;
        this.f5049d = i8;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        zzal zzalVar = this.f5050e;
        boolean z8 = zzalVar.f5192l.P;
        boolean zC8 = zzalVar.c8();
        boolean z9 = this.f5050e.f5245x;
        float f8 = this.f5050e.f5246y;
        zzal zzalVar2 = this.f5050e;
        int i8 = zzalVar2.f5192l.P ? this.f5049d : -1;
        boolean z10 = zzalVar2.f5247z;
        zzajh zzajhVar = this.f5050e.f5192l.f5320p;
        zzaq zzaqVar = new zzaq(z8, zC8, z9, f8, i8, z10, zzajhVar.O, zzajhVar.R);
        int requestedOrientation = this.f5050e.f5192l.f5320p.f7931b.getRequestedOrientation();
        if (requestedOrientation == -1) {
            requestedOrientation = this.f5050e.f5192l.f5320p.f7937h;
        }
        int i9 = requestedOrientation;
        zzal zzalVar3 = this.f5050e;
        zzbw zzbwVar = zzalVar3.f5192l;
        zzajh zzajhVar2 = zzbwVar.f5320p;
        zzakk.f8052h.post(new i(this, new AdOverlayInfoParcel(zzalVar3, zzalVar3, zzalVar3, zzajhVar2.f7931b, i9, zzbwVar.f5315k, zzajhVar2.D, zzaqVar)));
    }
}
