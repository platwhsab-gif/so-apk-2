package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
final class j extends r {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient.ConnectionProgressReportCallbacks f5703b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(k kVar, zabf zabfVar, BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        super(zabfVar);
        this.f5703b = connectionProgressReportCallbacks;
    }

    @Override // com.google.android.gms.common.api.internal.r
    public final void a() {
        this.f5703b.a(new ConnectionResult(16, null));
    }
}
