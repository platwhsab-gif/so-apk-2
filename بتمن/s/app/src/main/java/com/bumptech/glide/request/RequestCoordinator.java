package com.bumptech.glide.request;

/* loaded from: classes.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z8) {
            this.isComplete = z8;
        }

        boolean isComplete() {
            return this.isComplete;
        }
    }

    void a(Request request);

    boolean b();

    RequestCoordinator c();

    boolean e(Request request);

    boolean g(Request request);

    void i(Request request);

    boolean k(Request request);
}
