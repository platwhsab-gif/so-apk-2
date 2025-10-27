package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class h implements BaseGmsClient.ConnectionProgressReportCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<zaaw> f5697a;

    /* renamed from: b, reason: collision with root package name */
    private final Api<?> f5698b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f5699c;

    public h(zaaw zaawVar, Api<?> api, boolean z8) {
        this.f5697a = new WeakReference<>(zaawVar);
        this.f5698b = api;
        this.f5699c = z8;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void a(ConnectionResult connectionResult) {
        zaaw zaawVar = this.f5697a.get();
        if (zaawVar == null) {
            return;
        }
        Preconditions.n(Looper.myLooper() == zaawVar.f5753a.f5808t.h(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        zaawVar.f5754b.lock();
        try {
            if (zaawVar.n(0)) {
                if (!connectionResult.C()) {
                    zaawVar.l(connectionResult, this.f5698b, this.f5699c);
                }
                if (zaawVar.o()) {
                    zaawVar.m();
                }
            }
        } finally {
            zaawVar.f5754b.unlock();
        }
    }
}
