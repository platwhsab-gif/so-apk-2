package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class zzev implements zzgd {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<zzoz> f9001a;

    public zzev(zzoz zzozVar) {
        this.f9001a = new WeakReference<>(zzozVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final boolean a() {
        return this.f9001a.get() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final zzgd b() {
        return new zzex(this.f9001a.get());
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final View c() {
        zzoz zzozVar = this.f9001a.get();
        if (zzozVar != null) {
            return zzozVar.T0();
        }
        return null;
    }
}
