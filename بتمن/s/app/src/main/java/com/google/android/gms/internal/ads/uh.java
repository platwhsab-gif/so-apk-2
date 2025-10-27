package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
final class uh implements zzox {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ View f7217a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzpp f7218b;

    uh(zzpp zzppVar, View view) {
        this.f7218b = zzppVar;
        this.f7217a = view;
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final void a() {
        if (this.f7218b.p7(zzpp.f9761q)) {
            this.f7218b.onClick(this.f7217a);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzox
    public final void b(MotionEvent motionEvent) {
        this.f7218b.onTouch(null, motionEvent);
    }
}
