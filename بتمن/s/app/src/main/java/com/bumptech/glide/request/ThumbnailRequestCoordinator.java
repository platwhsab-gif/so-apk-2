package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* loaded from: classes.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {

    /* renamed from: a, reason: collision with root package name */
    private final RequestCoordinator f4167a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f4168b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Request f4169c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Request f4170d;

    /* renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f4171e;

    /* renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f4172f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4173g;

    public ThumbnailRequestCoordinator(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f4171e = requestState;
        this.f4172f = requestState;
        this.f4168b = obj;
        this.f4167a = requestCoordinator;
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f4167a;
        return requestCoordinator == null || requestCoordinator.k(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f4167a;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f4167a;
        return requestCoordinator == null || requestCoordinator.g(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void a(Request request) {
        synchronized (this.f4168b) {
            if (!request.equals(this.f4169c)) {
                this.f4172f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f4171e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f4167a;
            if (requestCoordinator != null) {
                requestCoordinator.a(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    public boolean b() {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = this.f4170d.b() || this.f4169c.b();
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator c() {
        RequestCoordinator requestCoordinatorC;
        synchronized (this.f4168b) {
            RequestCoordinator requestCoordinator = this.f4167a;
            requestCoordinatorC = requestCoordinator != null ? requestCoordinator.c() : this;
        }
        return requestCoordinatorC;
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f4168b) {
            this.f4173g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f4171e = requestState;
            this.f4172f = requestState;
            this.f4170d.clear();
            this.f4169c.clear();
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean d(Request request) {
        if (!(request instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator thumbnailRequestCoordinator = (ThumbnailRequestCoordinator) request;
        if (this.f4169c == null) {
            if (thumbnailRequestCoordinator.f4169c != null) {
                return false;
            }
        } else if (!this.f4169c.d(thumbnailRequestCoordinator.f4169c)) {
            return false;
        }
        if (this.f4170d == null) {
            if (thumbnailRequestCoordinator.f4170d != null) {
                return false;
            }
        } else if (!this.f4170d.d(thumbnailRequestCoordinator.f4170d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean e(Request request) {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = m() && request.equals(this.f4169c) && !b();
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean f() {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = this.f4171e == RequestCoordinator.RequestState.CLEARED;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean g(Request request) {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = n() && (request.equals(this.f4169c) || this.f4171e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public void h() {
        synchronized (this.f4168b) {
            this.f4173g = true;
            try {
                if (this.f4171e != RequestCoordinator.RequestState.SUCCESS) {
                    RequestCoordinator.RequestState requestState = this.f4172f;
                    RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState != requestState2) {
                        this.f4172f = requestState2;
                        this.f4170d.h();
                    }
                }
                if (this.f4173g) {
                    RequestCoordinator.RequestState requestState3 = this.f4171e;
                    RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState3 != requestState4) {
                        this.f4171e = requestState4;
                        this.f4169c.h();
                    }
                }
            } finally {
                this.f4173g = false;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(Request request) {
        synchronized (this.f4168b) {
            if (request.equals(this.f4170d)) {
                this.f4172f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f4171e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f4167a;
            if (requestCoordinator != null) {
                requestCoordinator.i(this);
            }
            if (!this.f4172f.isComplete()) {
                this.f4170d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = this.f4171e == RequestCoordinator.RequestState.RUNNING;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean j() {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = this.f4171e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean k(Request request) {
        boolean z8;
        synchronized (this.f4168b) {
            z8 = l() && request.equals(this.f4169c) && this.f4171e != RequestCoordinator.RequestState.PAUSED;
        }
        return z8;
    }

    public void o(Request request, Request request2) {
        this.f4169c = request;
        this.f4170d = request2;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.f4168b) {
            if (!this.f4172f.isComplete()) {
                this.f4172f = RequestCoordinator.RequestState.PAUSED;
                this.f4170d.pause();
            }
            if (!this.f4171e.isComplete()) {
                this.f4171e = RequestCoordinator.RequestState.PAUSED;
                this.f4169c.pause();
            }
        }
    }
}
