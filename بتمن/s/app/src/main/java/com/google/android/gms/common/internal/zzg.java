package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
public final class zzg extends f {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f6123g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(BaseGmsClient baseGmsClient, int i8, Bundle bundle) {
        super(baseGmsClient, i8, null);
        this.f6123g = baseGmsClient;
    }

    @Override // com.google.android.gms.common.internal.f
    protected final void f(ConnectionResult connectionResult) {
        if (this.f6123g.y() && BaseGmsClient.m0(this.f6123g)) {
            BaseGmsClient.i0(this.f6123g, 16);
        } else {
            this.f6123g.f5955p.a(connectionResult);
            this.f6123g.Q(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.f
    protected final boolean g() {
        this.f6123g.f5955p.a(ConnectionResult.f5470k);
        return true;
    }
}
