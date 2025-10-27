package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class w<TResult> extends Task<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f10356a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final t<TResult> f10357b = new t<>();

    /* renamed from: c, reason: collision with root package name */
    private boolean f10358c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f10359d;

    /* renamed from: e, reason: collision with root package name */
    private TResult f10360e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f10361f;

    w() {
    }

    private final void u() {
        Preconditions.n(this.f10358c, "Task is not yet complete");
    }

    private final void v() {
        if (this.f10359d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void w() {
        if (this.f10358c) {
            throw DuplicateTaskCompletionException.a(this);
        }
    }

    private final void x() {
        synchronized (this.f10356a) {
            if (this.f10358c) {
                this.f10357b.b(this);
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> a(Executor executor, OnCanceledListener onCanceledListener) {
        this.f10357b.a(new i(executor, onCanceledListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> b(OnCompleteListener<TResult> onCompleteListener) {
        this.f10357b.a(new k(TaskExecutors.f10314a, onCompleteListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> c(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.f10357b.a(new k(executor, onCompleteListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> d(Executor executor, OnFailureListener onFailureListener) {
        this.f10357b.a(new m(executor, onFailureListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task<TResult> e(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        this.f10357b.a(new o(executor, onSuccessListener));
        x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> f(Executor executor, Continuation<TResult, TContinuationResult> continuation) {
        w wVar = new w();
        this.f10357b.a(new e(executor, continuation, wVar));
        x();
        return wVar;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> g(Continuation<TResult, Task<TContinuationResult>> continuation) {
        return h(TaskExecutors.f10314a, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> h(Executor executor, Continuation<TResult, Task<TContinuationResult>> continuation) {
        w wVar = new w();
        this.f10357b.a(new g(executor, continuation, wVar));
        x();
        return wVar;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception i() {
        Exception exc;
        synchronized (this.f10356a) {
            exc = this.f10361f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult j() {
        TResult tresult;
        synchronized (this.f10356a) {
            u();
            v();
            Exception exc = this.f10361f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            tresult = this.f10360e;
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <X extends Throwable> TResult k(Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f10356a) {
            u();
            v();
            if (cls.isInstance(this.f10361f)) {
                throw cls.cast(this.f10361f);
            }
            Exception exc = this.f10361f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            tresult = this.f10360e;
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean l() {
        return this.f10359d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean m() {
        boolean z8;
        synchronized (this.f10356a) {
            z8 = this.f10358c;
        }
        return z8;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean n() {
        boolean z8;
        synchronized (this.f10356a) {
            z8 = false;
            if (this.f10358c && !this.f10359d && this.f10361f == null) {
                z8 = true;
            }
        }
        return z8;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> o(Executor executor, SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        w wVar = new w();
        this.f10357b.a(new q(executor, successContinuation, wVar));
        x();
        return wVar;
    }

    public final void p(Exception exc) {
        Preconditions.l(exc, "Exception must not be null");
        synchronized (this.f10356a) {
            w();
            this.f10358c = true;
            this.f10361f = exc;
        }
        this.f10357b.b(this);
    }

    public final void q(TResult tresult) {
        synchronized (this.f10356a) {
            w();
            this.f10358c = true;
            this.f10360e = tresult;
        }
        this.f10357b.b(this);
    }

    public final boolean r() {
        synchronized (this.f10356a) {
            if (this.f10358c) {
                return false;
            }
            this.f10358c = true;
            this.f10359d = true;
            this.f10357b.b(this);
            return true;
        }
    }

    public final boolean s(Exception exc) {
        Preconditions.l(exc, "Exception must not be null");
        synchronized (this.f10356a) {
            if (this.f10358c) {
                return false;
            }
            this.f10358c = true;
            this.f10361f = exc;
            this.f10357b.b(this);
            return true;
        }
    }

    public final boolean t(TResult tresult) {
        synchronized (this.f10356a) {
            if (this.f10358c) {
                return false;
            }
            this.f10358c = true;
            this.f10360e = tresult;
            this.f10357b.b(this);
            return true;
        }
    }
}
