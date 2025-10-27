package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class g0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Result f5695g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zada f5696h;

    g0(zada zadaVar, Result result) {
        this.f5696h = zadaVar;
        this.f5695g = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                BasePendingResult.f5579o.set(Boolean.TRUE);
                ((ResultTransform) Preconditions.k(this.f5696h.f5851a)).b(this.f5695g);
                zada zadaVar = this.f5696h;
                h0 unused = zadaVar.f5857g;
                h0 unused2 = zadaVar.f5857g;
                throw null;
            } catch (RuntimeException unused3) {
                zada zadaVar2 = this.f5696h;
                h0 unused4 = zadaVar2.f5857g;
                h0 unused5 = zadaVar2.f5857g;
                throw null;
            }
        } catch (Throwable th) {
            BasePendingResult.f5579o.set(Boolean.FALSE);
            zada zadaVar3 = this.f5696h;
            zada.j(this.f5695g);
            GoogleApiClient googleApiClient = (GoogleApiClient) this.f5696h.f5856f.get();
            if (googleApiClient != null) {
                googleApiClient.j(this.f5696h);
            }
            throw th;
        }
    }
}
