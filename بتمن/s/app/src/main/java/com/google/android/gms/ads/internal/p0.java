package com.google.android.gms.ads.internal;

import android.view.View;
import com.google.android.gms.internal.ads.zzait;

/* loaded from: classes.dex */
final class p0 implements View.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzx f5148g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ m0 f5149h;

    p0(m0 m0Var, zzx zzxVar) {
        this.f5149h = m0Var;
        this.f5148g = zzxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f5148g.a();
        zzait zzaitVar = this.f5149h.f5068h;
        if (zzaitVar != null) {
            zzaitVar.c();
        }
    }
}
