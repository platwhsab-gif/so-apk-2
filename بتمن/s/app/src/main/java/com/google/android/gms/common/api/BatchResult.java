package com.google.android.gms.common.api;

/* loaded from: classes.dex */
public final class BatchResult implements Result {

    /* renamed from: g, reason: collision with root package name */
    private final Status f5513g;

    /* renamed from: h, reason: collision with root package name */
    private final PendingResult<?>[] f5514h;

    BatchResult(Status status, PendingResult<?>[] pendingResultArr) {
        this.f5513g = status;
        this.f5514h = pendingResultArr;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status l() {
        return this.f5513g;
    }
}
