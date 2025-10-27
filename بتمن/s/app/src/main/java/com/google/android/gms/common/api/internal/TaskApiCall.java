package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class TaskApiCall<A extends Api.AnyClient, ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final Feature[] f5646a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5647b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5648c;

    @KeepForSdk
    public static class Builder<A extends Api.AnyClient, ResultT> {

        /* renamed from: a, reason: collision with root package name */
        private RemoteCall<A, TaskCompletionSource<ResultT>> f5649a;

        /* renamed from: c, reason: collision with root package name */
        private Feature[] f5651c;

        /* renamed from: b, reason: collision with root package name */
        private boolean f5650b = true;

        /* renamed from: d, reason: collision with root package name */
        private int f5652d = 0;

        private Builder() {
        }

        /* synthetic */ Builder(zacw zacwVar) {
        }

        @KeepForSdk
        public TaskApiCall<A, ResultT> a() {
            Preconditions.b(this.f5649a != null, "execute parameter required");
            return new f0(this, this.f5651c, this.f5650b, this.f5652d);
        }

        @KeepForSdk
        public Builder<A, ResultT> b(RemoteCall<A, TaskCompletionSource<ResultT>> remoteCall) {
            this.f5649a = remoteCall;
            return this;
        }

        @KeepForSdk
        public Builder<A, ResultT> c(boolean z8) {
            this.f5650b = z8;
            return this;
        }

        @KeepForSdk
        public Builder<A, ResultT> d(Feature... featureArr) {
            this.f5651c = featureArr;
            return this;
        }

        @KeepForSdk
        public Builder<A, ResultT> e(int i8) {
            this.f5652d = i8;
            return this;
        }
    }

    @KeepForSdk
    @Deprecated
    public TaskApiCall() {
        this.f5646a = null;
        this.f5647b = false;
        this.f5648c = 0;
    }

    @KeepForSdk
    protected TaskApiCall(Feature[] featureArr, boolean z8, int i8) {
        this.f5646a = featureArr;
        boolean z9 = false;
        if (featureArr != null && z8) {
            z9 = true;
        }
        this.f5647b = z9;
        this.f5648c = i8;
    }

    @KeepForSdk
    public static <A extends Api.AnyClient, ResultT> Builder<A, ResultT> a() {
        return new Builder<>(null);
    }

    @KeepForSdk
    protected abstract void b(A a9, TaskCompletionSource<ResultT> taskCompletionSource) throws RemoteException;

    @KeepForSdk
    public boolean c() {
        return this.f5647b;
    }

    public final int d() {
        return this.f5648c;
    }

    public final Feature[] e() {
        return this.f5646a;
    }
}
