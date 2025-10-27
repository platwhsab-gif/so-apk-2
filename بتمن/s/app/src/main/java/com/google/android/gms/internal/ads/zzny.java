package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@zzadh
/* loaded from: classes.dex */
public final class zzny extends zzob {

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzaf f9625g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9626h;

    /* renamed from: i, reason: collision with root package name */
    private final String f9627i;

    public zzny(com.google.android.gms.ads.internal.zzaf zzafVar, String str, String str2) {
        this.f9625g = zzafVar;
        this.f9626h = str;
        this.f9627i = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzoa
    public final String P4() {
        return this.f9626h;
    }

    @Override // com.google.android.gms.internal.ads.zzoa
    public final void T3(IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper == null) {
            return;
        }
        this.f9625g.d6((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzoa
    public final void e() {
        this.f9625g.h2();
    }

    @Override // com.google.android.gms.internal.ads.zzoa
    public final String o4() {
        return this.f9627i;
    }

    @Override // com.google.android.gms.internal.ads.zzoa
    public final void x2() {
        this.f9625g.b1();
    }
}
