package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
final class z implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f5744g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ a0 f5745h;

    z(a0 a0Var, ConnectionResult connectionResult) {
        this.f5745h = a0Var;
        this.f5744g = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f5745h;
        zabq zabqVar = (zabq) a0Var.f5672f.f5612r.get(a0Var.f5668b);
        if (zabqVar == null) {
            return;
        }
        if (!this.f5744g.C()) {
            zabqVar.F(this.f5744g, null);
            return;
        }
        this.f5745h.f5671e = true;
        if (this.f5745h.f5667a.t()) {
            this.f5745h.h();
            return;
        }
        try {
            a0 a0Var2 = this.f5745h;
            a0Var2.f5667a.d(null, a0Var2.f5667a.c());
        } catch (SecurityException e8) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
            this.f5745h.f5667a.f("Failed to get service from broker.");
            zabqVar.F(new ConnectionResult(10), null);
        }
    }
}
