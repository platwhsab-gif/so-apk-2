package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* loaded from: classes.dex */
final class m0 extends zabw {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f5717a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ n0 f5718b;

    m0(n0 n0Var, Dialog dialog) {
        this.f5718b = n0Var;
        this.f5717a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void a() {
        this.f5718b.f5721h.o();
        if (this.f5717a.isShowing()) {
            this.f5717a.dismiss();
        }
    }
}
