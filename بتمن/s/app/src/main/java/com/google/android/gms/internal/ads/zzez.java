package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class zzez implements zzgd {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f9005a;

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference<zzajh> f9006b;

    public zzez(View view, zzajh zzajhVar) {
        this.f9005a = new WeakReference<>(view);
        this.f9006b = new WeakReference<>(zzajhVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final boolean a() {
        return this.f9005a.get() == null || this.f9006b.get() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final zzgd b() {
        return new zzey(this.f9005a.get(), this.f9006b.get());
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final View c() {
        return this.f9005a.get();
    }
}
