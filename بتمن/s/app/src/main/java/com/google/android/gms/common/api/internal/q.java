package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class q extends zabw {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<zabe> f5725a;

    q(zabe zabeVar) {
        this.f5725a = new WeakReference<>(zabeVar);
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void a() {
        zabe zabeVar = this.f5725a.get();
        if (zabeVar == null) {
            return;
        }
        zabe.n(zabeVar);
    }
}
