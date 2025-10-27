package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.DeviceProperties;

/* loaded from: classes.dex */
final class w0 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Context f7270a;

    w0(Context context) {
        this.f7270a = context;
    }

    @Override // com.google.android.gms.internal.ads.x0
    public final boolean a(zzang zzangVar) {
        zzkb.b();
        boolean zN = zzamu.n(this.f7270a);
        boolean z8 = ((Boolean) zzkb.g().c(zznk.f9543q4)).booleanValue() && zzangVar.f8155j;
        if (zzadv.a(this.f7270a, zzangVar.f8155j) && zN && !z8) {
            if (DeviceProperties.b(this.f7270a)) {
                if (!((Boolean) zzkb.g().c(zznk.f9443a0)).booleanValue()) {
                }
            }
            return false;
        }
        return true;
    }
}
