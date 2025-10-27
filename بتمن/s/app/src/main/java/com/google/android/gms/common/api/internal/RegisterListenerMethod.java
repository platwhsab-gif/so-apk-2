package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class RegisterListenerMethod<A extends Api.AnyClient, L> {

    /* renamed from: a, reason: collision with root package name */
    private final ListenerHolder<L> f5640a;

    /* renamed from: b, reason: collision with root package name */
    private final Feature[] f5641b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f5642c;

    @KeepForSdk
    public void a() {
        this.f5640a.a();
    }

    @KeepForSdk
    public ListenerHolder.ListenerKey<L> b() {
        return this.f5640a.b();
    }

    @KeepForSdk
    public Feature[] c() {
        return this.f5641b;
    }

    @KeepForSdk
    protected abstract void d(A a9, TaskCompletionSource<Void> taskCompletionSource) throws RemoteException;

    public final boolean e() {
        return this.f5642c;
    }
}
