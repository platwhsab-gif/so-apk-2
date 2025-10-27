package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

@KeepForSdk
/* loaded from: classes.dex */
public class BaseImplementation {

    @KeepForSdk
    public static abstract class ApiMethodImpl<R extends Result, A extends Api.AnyClient> extends BasePendingResult<R> implements ResultHolder<R> {

        /* renamed from: q, reason: collision with root package name */
        @KeepForSdk
        private final Api.AnyClientKey<A> f5577q;

        /* renamed from: r, reason: collision with root package name */
        @KeepForSdk
        private final Api<?> f5578r;

        @KeepForSdk
        private void u(RemoteException remoteException) {
            v(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
        }

        @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
        @KeepForSdk
        public /* bridge */ /* synthetic */ void a(Object obj) {
            super.h((Result) obj);
        }

        @KeepForSdk
        protected abstract void p(A a9) throws RemoteException;

        @KeepForSdk
        public final Api<?> q() {
            return this.f5578r;
        }

        @KeepForSdk
        public final Api.AnyClientKey<A> r() {
            return this.f5577q;
        }

        @KeepForSdk
        protected void s(R r8) {
        }

        @KeepForSdk
        public final void t(A a9) throws DeadObjectException {
            try {
                p(a9);
            } catch (DeadObjectException e8) {
                u(e8);
                throw e8;
            } catch (RemoteException e9) {
                u(e9);
            }
        }

        @KeepForSdk
        public final void v(Status status) {
            Preconditions.b(!status.C(), "Failed result must not be success");
            R rD = d(status);
            h(rD);
            s(rD);
        }
    }

    @KeepForSdk
    public interface ResultHolder<R> {
        @KeepForSdk
        void a(R r8);
    }
}
