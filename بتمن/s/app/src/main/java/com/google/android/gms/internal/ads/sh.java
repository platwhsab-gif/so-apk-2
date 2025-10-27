package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
final class sh implements zzox {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ View f7126a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzpn f7127b;

    sh(zzpn zzpnVar, View view) {
        this.f7127b = zzpnVar;
        this.f7126a = view;
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final void a() {
        this.f7127b.onClick(this.f7126a);
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final void b(MotionEvent motionEvent) {
        this.f7127b.onTouch(null, motionEvent);
    }
}
