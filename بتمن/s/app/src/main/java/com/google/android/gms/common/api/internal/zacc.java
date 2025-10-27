package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class zacc extends zap {

    /* renamed from: l, reason: collision with root package name */
    private TaskCompletionSource<Void> f5830l;

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        this.f5830l.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void m(ConnectionResult connectionResult, int i8) {
        String strT = connectionResult.t();
        if (strT == null) {
            strT = "Error connecting to Google Play services";
        }
        this.f5830l.b(new ApiException(new Status(connectionResult, strT, connectionResult.r())));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void n() {
        Activity activityC = this.f5620g.c();
        if (activityC == null) {
            this.f5830l.d(new ApiException(new Status(8)));
            return;
        }
        int i8 = this.f5877k.i(activityC);
        if (i8 == 0) {
            this.f5830l.e(null);
        } else {
            if (this.f5830l.a().m()) {
                return;
            }
            s(new ConnectionResult(i8, null), 0);
        }
    }
}
