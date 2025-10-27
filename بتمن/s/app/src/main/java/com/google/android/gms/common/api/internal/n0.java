package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class n0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final l0 f5720g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zap f5721h;

    n0(zap zapVar, l0 l0Var) {
        this.f5721h = zapVar;
        this.f5720g = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f5721h.f5874h) {
            ConnectionResult connectionResultB = this.f5720g.b();
            if (connectionResultB.y()) {
                zap zapVar = this.f5721h;
                zapVar.f5620g.startActivityForResult(GoogleApiActivity.a(zapVar.b(), (PendingIntent) Preconditions.k(connectionResultB.u()), this.f5720g.a(), false), 1);
                return;
            }
            zap zapVar2 = this.f5721h;
            if (zapVar2.f5877k.d(zapVar2.b(), connectionResultB.r(), null) != null) {
                zap zapVar3 = this.f5721h;
                zapVar3.f5877k.y(zapVar3.b(), this.f5721h.f5620g, connectionResultB.r(), 2, this.f5721h);
            } else {
                if (connectionResultB.r() != 18) {
                    this.f5721h.l(connectionResultB, this.f5720g.a());
                    return;
                }
                zap zapVar4 = this.f5721h;
                Dialog dialogT = zapVar4.f5877k.t(zapVar4.b(), this.f5721h);
                zap zapVar5 = this.f5721h;
                zapVar5.f5877k.u(zapVar5.b().getApplicationContext(), new m0(this, dialogT));
            }
        }
    }
}
