package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
final class b implements PendingResult.StatusListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f5673a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zaad f5674b;

    b(zaad zaadVar, BasePendingResult basePendingResult) {
        this.f5674b = zaadVar;
        this.f5673a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void a(Status status) {
        this.f5674b.f5746a.remove(this.f5673a);
    }
}
