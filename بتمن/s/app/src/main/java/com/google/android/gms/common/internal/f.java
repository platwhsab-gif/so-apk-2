package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
abstract class f extends zzc<Boolean> {

    /* renamed from: d, reason: collision with root package name */
    public final int f6052d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f6053e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f6054f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected f(BaseGmsClient baseGmsClient, int i8, Bundle bundle) {
        super(baseGmsClient, Boolean.TRUE);
        this.f6054f = baseGmsClient;
        this.f6052d = i8;
        this.f6053e = bundle;
    }

    @Override // com.google.android.gms.common.internal.zzc
    protected final /* bridge */ /* synthetic */ void a(Boolean bool) {
        ConnectionResult connectionResult;
        if (this.f6052d != 0) {
            this.f6054f.n0(1, null);
            Bundle bundle = this.f6053e;
            connectionResult = new ConnectionResult(this.f6052d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null);
        } else {
            if (g()) {
                return;
            }
            this.f6054f.n0(1, null);
            connectionResult = new ConnectionResult(8, null);
        }
        f(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.zzc
    protected final void b() {
    }

    protected abstract void f(ConnectionResult connectionResult);

    protected abstract boolean g();
}
