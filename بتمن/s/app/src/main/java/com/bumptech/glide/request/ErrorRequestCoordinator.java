package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* loaded from: classes.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, Request {

    /* renamed from: a, reason: collision with root package name */
    private final Object f4124a;

    /* renamed from: b, reason: collision with root package name */
    private final RequestCoordinator f4125b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Request f4126c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Request f4127d;

    /* renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f4128e;

    /* renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f4129f;

    public ErrorRequestCoordinator(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f4128e = requestState;
        this.f4129f = requestState;
        this.f4124a = obj;
        this.f4125b = requestCoordinator;
    }

    private boolean l(Request request) {
        return request.equals(this.f4126c) || (this.f4128e == RequestCoordinator.RequestState.FAILED && request.equals(this.f4127d));
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f4125b;
        return requestCoordinator == null || requestCoordinator.k(this);
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f4125b;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    private boolean o() {
        RequestCoordinator requestCoordinator = this.f4125b;
        return requestCoordinator == null || requestCoordinator.g(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void a(Request request) {
        synchronized (this.f4124a) {
            if (request.equals(this.f4127d)) {
                this.f4129f = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f4125b;
                if (requestCoordinator != null) {
                    requestCoordinator.a(this);
                }
                return;
            }
            this.f4128e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator.RequestState requestState = this.f4129f;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f4129f = requestState2;
                this.f4127d.h();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    public boolean b() {
        boolean z8;
        synchronized (this.f4124a) {
            z8 = this.f4126c.b() || this.f4127d.b();
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator c() {
        RequestCoordinator requestCoordinatorC;
        synchronized (this.f4124a) {
            RequestCoordinator requestCoordinator = this.f4125b;
            requestCoordinatorC = requestCoordinator != null ? requestCoordinator.c() : this;
        }
        return requestCoordinatorC;
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f4124a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f4128e = requestState;
            this.f4126c.clear();
            if (this.f4129f != requestState) {
                this.f4129f = requestState;
                this.f4127d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean d(Request request) {
        if (!(request instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator errorRequestCoordinator = (ErrorRequestCoordinator) request;
        return this.f4126c.d(errorRequestCoordinator.f4126c) && this.f4127d.d(errorRequestCoordinator.f4127d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean e(Request request) {
        boolean z8;
        synchronized (this.f4124a) {
            z8 = n() && l(request);
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean f() {
        boolean z8;
        synchronized (this.f4124a) {
            RequestCoordinator.RequestState requestState = this.f4128e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z8 = requestState == requestState2 && this.f4129f == requestState2;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean g(Request request) {
        boolean z8;
        synchronized (this.f4124a) {
            z8 = o() && l(request);
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public void h() {
        synchronized (this.f4124a) {
            RequestCoordinator.RequestState requestState = this.f4128e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f4128e = requestState2;
                this.f4126c.h();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(Request request) {
        synchronized (this.f4124a) {
            if (request.equals(this.f4126c)) {
                this.f4128e = RequestCoordinator.RequestState.SUCCESS;
            } else if (request.equals(this.f4127d)) {
                this.f4129f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f4125b;
            if (requestCoordinator != null) {
                requestCoordinator.i(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z8;
        synchronized (this.f4124a) {
            RequestCoordinator.RequestState requestState = this.f4128e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            z8 = requestState == requestState2 || this.f4129f == requestState2;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean j() {
        boolean z8;
        synchronized (this.f4124a) {
            RequestCoordinator.RequestState requestState = this.f4128e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            z8 = requestState == requestState2 || this.f4129f == requestState2;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean k(Request request) {
        boolean z8;
        synchronized (this.f4124a) {
            z8 = m() && l(request);
        }
        return z8;
    }

    public void p(Request request, Request request2) {
        this.f4126c = request;
        this.f4127d = request2;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.f4124a) {
            RequestCoordinator.RequestState requestState = this.f4128e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f4128e = RequestCoordinator.RequestState.PAUSED;
                this.f4126c.pause();
            }
            if (this.f4129f == requestState2) {
                this.f4129f = RequestCoordinator.RequestState.PAUSED;
                this.f4127d.pause();
            }
        }
    }
}
