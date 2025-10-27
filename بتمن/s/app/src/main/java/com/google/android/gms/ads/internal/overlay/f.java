package com.google.android.gms.ads.internal.overlay;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
final class f implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Drawable f5100g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ e f5101h;

    f(e eVar, Drawable drawable) {
        this.f5101h = eVar;
        this.f5100g = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5101h.f5099d.f5115g.getWindow().setBackgroundDrawable(this.f5100g);
    }
}
