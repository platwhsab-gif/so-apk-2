package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.graphics.Bitmap;
import com.google.android.gms.ads.internal.zzaq;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzajx;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzakq;

@zzadh
/* loaded from: classes.dex */
final class e extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzd f5099d;

    private e(zzd zzdVar) {
        this.f5099d = zzdVar;
    }

    /* synthetic */ e(zzd zzdVar, b bVar) {
        this(zzdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        Bitmap bitmapA = zzbv.z().a(Integer.valueOf(this.f5099d.f5116h.f5093u.f5253l));
        if (bitmapA != null) {
            zzakq zzakqVarH = zzbv.h();
            zzd zzdVar = this.f5099d;
            Activity activity = zzdVar.f5115g;
            zzaq zzaqVar = zzdVar.f5116h.f5093u;
            zzakk.f8052h.post(new f(this, zzakqVarH.d(activity, bitmapA, zzaqVar.f5251j, zzaqVar.f5252k)));
        }
    }
}
