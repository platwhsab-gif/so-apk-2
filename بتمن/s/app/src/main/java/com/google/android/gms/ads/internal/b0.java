package com.google.android.gms.ads.internal;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
final class b0 implements View.OnTouchListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzbp f4963g;

    b0(zzbp zzbpVar) {
        this.f4963g = zzbpVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f4963g.f5283n == null) {
            return false;
        }
        this.f4963g.f5283n.d(motionEvent);
        return false;
    }
}
