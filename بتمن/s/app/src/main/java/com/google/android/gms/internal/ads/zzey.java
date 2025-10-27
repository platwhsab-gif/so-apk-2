package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: classes.dex */
public final class zzey implements zzgd {

    /* renamed from: a, reason: collision with root package name */
    private final View f9003a;

    /* renamed from: b, reason: collision with root package name */
    private final zzajh f9004b;

    public zzey(View view, zzajh zzajhVar) {
        this.f9003a = view;
        this.f9004b = zzajhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final boolean a() {
        return this.f9004b == null || this.f9003a == null;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final zzgd b() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final View c() {
        return this.f9003a;
    }
}
