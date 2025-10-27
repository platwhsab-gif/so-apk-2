package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class n extends com.google.android.gms.signin.internal.zac {

    /* renamed from: g, reason: collision with root package name */
    private final WeakReference<zaaw> f5719g;

    n(zaaw zaawVar) {
        this.f5719g = new WeakReference<>(zaawVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void z2(com.google.android.gms.signin.internal.zak zakVar) {
        zaaw zaawVar = this.f5719g.get();
        if (zaawVar == null) {
            return;
        }
        zaawVar.f5753a.k(new m(this, zaawVar, zaawVar, zakVar));
    }
}
