package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.zaq;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

@KeepForSdk
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {

    /* renamed from: o, reason: collision with root package name */
    static final ThreadLocal<Boolean> f5579o = new o0();

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f5580p = 0;

    /* renamed from: f, reason: collision with root package name */
    private ResultCallback<? super R> f5586f;

    /* renamed from: h, reason: collision with root package name */
    private R f5588h;

    /* renamed from: i, reason: collision with root package name */
    private Status f5589i;

    /* renamed from: j, reason: collision with root package name */
    private volatile boolean f5590j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5591k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f5592l;

    /* renamed from: m, reason: collision with root package name */
    private ICancelToken f5593m;

    @KeepName
    private p0 mResultGuardian;

    /* renamed from: a, reason: collision with root package name */
    private final Object f5581a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final CountDownLatch f5584d = new CountDownLatch(1);

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList<PendingResult.StatusListener> f5585e = new ArrayList<>();

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference<j0> f5587g = new AtomicReference<>();

    /* renamed from: n, reason: collision with root package name */
    private boolean f5594n = false;

    /* renamed from: b, reason: collision with root package name */
    protected final CallbackHandler<R> f5582b = new CallbackHandler<>(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    protected final WeakReference<GoogleApiClient> f5583c = new WeakReference<>(null);

    @VisibleForTesting
    public static class CallbackHandler<R extends Result> extends zaq {
        public CallbackHandler() {
            super(Looper.getMainLooper());
        }

        public CallbackHandler(Looper looper) {
            super(looper);
        }

        public final void a(ResultCallback<? super R> resultCallback, R r8) {
            int i8 = BasePendingResult.f5580p;
            sendMessage(obtainMessage(1, new Pair((ResultCallback) Preconditions.k(resultCallback), r8)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == 1) {
                Pair pair = (Pair) message.obj;
                ResultCallback resultCallback = (ResultCallback) pair.first;
                Result result = (Result) pair.second;
                try {
                    resultCallback.a(result);
                    return;
                } catch (RuntimeException e8) {
                    BasePendingResult.m(result);
                    throw e8;
                }
            }
            if (i8 == 2) {
                ((BasePendingResult) message.obj).e(Status.f5558o);
                return;
            }
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i8);
            Log.wtf("BasePendingResult", sb.toString(), new Exception());
        }
    }

    @Deprecated
    BasePendingResult() {
    }

    private final R i() {
        R r8;
        synchronized (this.f5581a) {
            Preconditions.n(!this.f5590j, "Result has already been consumed.");
            Preconditions.n(g(), "Result is not ready.");
            r8 = this.f5588h;
            this.f5588h = null;
            this.f5586f = null;
            this.f5590j = true;
        }
        j0 andSet = this.f5587g.getAndSet(null);
        if (andSet != null) {
            andSet.f5704a.f5859a.remove(this);
        }
        return (R) Preconditions.k(r8);
    }

    private final void j(R r8) {
        this.f5588h = r8;
        this.f5589i = r8.l();
        zar zarVar = null;
        this.f5593m = null;
        this.f5584d.countDown();
        if (this.f5591k) {
            this.f5586f = null;
        } else {
            ResultCallback<? super R> resultCallback = this.f5586f;
            if (resultCallback != null) {
                this.f5582b.removeMessages(2);
                this.f5582b.a(resultCallback, i());
            } else if (this.f5588h instanceof Releasable) {
                this.mResultGuardian = new p0(this, zarVar);
            }
        }
        ArrayList<PendingResult.StatusListener> arrayList = this.f5585e;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.get(i8).a(this.f5589i);
        }
        this.f5585e.clear();
    }

    public static void m(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).a();
            } catch (RuntimeException e8) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(result)), e8);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void b(PendingResult.StatusListener statusListener) {
        Preconditions.b(statusListener != null, "Callback cannot be null.");
        synchronized (this.f5581a) {
            if (g()) {
                statusListener.a(this.f5589i);
            } else {
                this.f5585e.add(statusListener);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @KeepForSdk
    public void c() {
        synchronized (this.f5581a) {
            if (!this.f5591k && !this.f5590j) {
                ICancelToken iCancelToken = this.f5593m;
                if (iCancelToken != null) {
                    try {
                        iCancelToken.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                m(this.f5588h);
                this.f5591k = true;
                j(d(Status.f5559p));
            }
        }
    }

    @KeepForSdk
    protected abstract R d(Status status);

    @KeepForSdk
    @Deprecated
    public final void e(Status status) {
        synchronized (this.f5581a) {
            if (!g()) {
                h(d(status));
                this.f5592l = true;
            }
        }
    }

    public final boolean f() {
        boolean z8;
        synchronized (this.f5581a) {
            z8 = this.f5591k;
        }
        return z8;
    }

    @KeepForSdk
    public final boolean g() {
        return this.f5584d.getCount() == 0;
    }

    @KeepForSdk
    public final void h(R r8) {
        synchronized (this.f5581a) {
            if (this.f5592l || this.f5591k) {
                m(r8);
                return;
            }
            g();
            Preconditions.n(!g(), "Results have already been set");
            Preconditions.n(!this.f5590j, "Result has already been consumed");
            j(r8);
        }
    }

    public final void l() {
        boolean z8 = true;
        if (!this.f5594n && !f5579o.get().booleanValue()) {
            z8 = false;
        }
        this.f5594n = z8;
    }

    public final boolean n() {
        boolean zF;
        synchronized (this.f5581a) {
            if (this.f5583c.get() == null || !this.f5594n) {
                c();
            }
            zF = f();
        }
        return zF;
    }

    public final void o(j0 j0Var) {
        this.f5587g.set(j0Var);
    }
}
