package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.zaq;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class zap extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: h, reason: collision with root package name */
    protected volatile boolean f5874h;

    /* renamed from: i, reason: collision with root package name */
    protected final AtomicReference<l0> f5875i;

    /* renamed from: j, reason: collision with root package name */
    private final Handler f5876j;

    /* renamed from: k, reason: collision with root package name */
    protected final GoogleApiAvailability f5877k;

    @VisibleForTesting
    zap(LifecycleFragment lifecycleFragment, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment);
        this.f5875i = new AtomicReference<>(null);
        this.f5876j = new zaq(Looper.getMainLooper());
        this.f5877k = googleApiAvailability;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, int i8) {
        this.f5875i.set(null);
        m(connectionResult, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f5875i.set(null);
        n();
    }

    private static final int p(l0 l0Var) {
        if (l0Var == null) {
            return -1;
        }
        return l0Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i8, int i9, Intent intent) {
        l0 l0Var = this.f5875i.get();
        if (i8 != 1) {
            if (i8 == 2) {
                int i10 = this.f5877k.i(b());
                if (i10 == 0) {
                    o();
                    return;
                } else {
                    if (l0Var == null) {
                        return;
                    }
                    if (l0Var.b().r() == 18 && i10 == 18) {
                        return;
                    }
                }
            }
        } else if (i9 == -1) {
            o();
            return;
        } else if (i9 == 0) {
            if (l0Var == null) {
                return;
            }
            l(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, l0Var.b().toString()), p(l0Var));
            return;
        }
        if (l0Var != null) {
            l(l0Var.b(), l0Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f5875i.set(bundle.getBoolean("resolving_error", false) ? new l0(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        l0 l0Var = this.f5875i.get();
        if (l0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", l0Var.a());
        bundle.putInt("failed_status", l0Var.b().r());
        bundle.putParcelable("failed_resolution", l0Var.b().u());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f5874h = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f5874h = false;
    }

    protected abstract void m(ConnectionResult connectionResult, int i8);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new ConnectionResult(13, null), p(this.f5875i.get()));
    }

    public final void s(ConnectionResult connectionResult, int i8) {
        l0 l0Var = new l0(connectionResult, i8);
        if (this.f5875i.compareAndSet(null, l0Var)) {
            this.f5876j.post(new n0(this, l0Var));
        }
    }
}
