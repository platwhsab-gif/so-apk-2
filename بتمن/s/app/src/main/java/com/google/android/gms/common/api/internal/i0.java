package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
abstract class i0<T> extends zac {

    /* renamed from: b, reason: collision with root package name */
    protected final TaskCompletionSource<T> f5702b;

    public i0(int i8, TaskCompletionSource<T> taskCompletionSource) {
        super(i8);
        this.f5702b = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void a(Status status) {
        this.f5702b.d(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void b(Exception exc) {
        this.f5702b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void c(zabq<?> zabqVar) throws DeadObjectException {
        try {
            h(zabqVar);
        } catch (DeadObjectException e8) {
            a(zai.e(e8));
            throw e8;
        } catch (RemoteException e9) {
            a(zai.e(e9));
        } catch (RuntimeException e10) {
            this.f5702b.d(e10);
        }
    }

    protected abstract void h(zabq<?> zabqVar) throws RemoteException;
}
