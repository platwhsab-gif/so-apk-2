package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class zada<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {

    /* renamed from: a, reason: collision with root package name */
    private ResultTransform<? super R, ? extends Result> f5851a;

    /* renamed from: b, reason: collision with root package name */
    private zada<? extends Result> f5852b;

    /* renamed from: c, reason: collision with root package name */
    private volatile ResultCallbacks<? super R> f5853c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f5854d;

    /* renamed from: e, reason: collision with root package name */
    private Status f5855e;

    /* renamed from: f, reason: collision with root package name */
    private final WeakReference<GoogleApiClient> f5856f;

    /* renamed from: g, reason: collision with root package name */
    private final h0 f5857g;

    private final void g(Status status) {
        synchronized (this.f5854d) {
            this.f5855e = status;
            h(status);
        }
    }

    private final void h(Status status) {
        synchronized (this.f5854d) {
            ResultTransform<? super R, ? extends Result> resultTransform = this.f5851a;
            if (resultTransform != null) {
                ((zada) Preconditions.k(this.f5852b)).g((Status) Preconditions.l(resultTransform.a(status), "onFailure must not return null"));
            } else if (i()) {
                ((ResultCallbacks) Preconditions.k(this.f5853c)).b(status);
            }
        }
    }

    private final boolean i() {
        return (this.f5853c == null || this.f5856f.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).a();
            } catch (RuntimeException e8) {
                Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(result)), e8);
            }
        }
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public final void a(R r8) {
        synchronized (this.f5854d) {
            if (!r8.l().C()) {
                g(r8.l());
                j(r8);
            } else if (this.f5851a != null) {
                zaco.a().submit(new g0(this, r8));
            } else if (i()) {
                ((ResultCallbacks) Preconditions.k(this.f5853c)).c(r8);
            }
        }
    }

    final void f() {
        this.f5853c = null;
    }
}
