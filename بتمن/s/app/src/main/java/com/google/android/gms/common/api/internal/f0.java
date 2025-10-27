package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class f0 extends TaskApiCall {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ TaskApiCall.Builder f5693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f0(TaskApiCall.Builder builder, Feature[] featureArr, boolean z8, int i8) {
        super(featureArr, z8, i8);
        this.f5693d = builder;
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    protected final void b(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) throws RemoteException {
        this.f5693d.f5649a.a(anyClient, taskCompletionSource);
    }
}
