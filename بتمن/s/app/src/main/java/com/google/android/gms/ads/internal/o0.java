package com.google.android.gms.ads.internal;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.zzait;

/* loaded from: classes.dex */
final class o0 implements View.OnTouchListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzx f5077g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ m0 f5078h;

    o0(m0 m0Var, zzx zzxVar) {
        this.f5078h = m0Var;
        this.f5077g = zzxVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f5077g.a();
        zzait zzaitVar = this.f5078h.f5068h;
        if (zzaitVar == null) {
            return false;
        }
        zzaitVar.c();
        return false;
    }
}
