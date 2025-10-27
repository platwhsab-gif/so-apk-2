package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@VisibleForTesting
/* loaded from: classes.dex */
final class a7 implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private zzats f6452a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6453b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6454c;

    /* renamed from: d, reason: collision with root package name */
    private final LinkedBlockingQueue<zzba> f6455d;

    /* renamed from: e, reason: collision with root package name */
    private final HandlerThread f6456e;

    public a7(Context context, String str, String str2) {
        this.f6453b = str;
        this.f6454c = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.f6456e = handlerThread;
        handlerThread.start();
        this.f6452a = new zzats(context, handlerThread.getLooper(), this, this);
        this.f6455d = new LinkedBlockingQueue<>();
        this.f6452a.v();
    }

    private final void b() {
        zzats zzatsVar = this.f6452a;
        if (zzatsVar != null) {
            if (zzatsVar.a() || this.f6452a.g()) {
                this.f6452a.e();
            }
        }
    }

    private final zzatx c() {
        try {
            return this.f6452a.o0();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }

    @VisibleForTesting
    private static zzba d() {
        zzba zzbaVar = new zzba();
        zzbaVar.f8515v = 32768L;
        return zzbaVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void C(int i8) {
        try {
            this.f6455d.put(d());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        try {
            this.f6455d.put(d());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void T(Bundle bundle) {
        zzatx zzatxVarC = c();
        if (zzatxVarC != null) {
            try {
                try {
                    this.f6455d.put(zzatxVarC.E2(new zzatt(this.f6453b, this.f6454c)).r());
                } catch (InterruptedException unused) {
                } catch (Throwable th) {
                    b();
                    this.f6456e.quit();
                    throw th;
                }
            } catch (Throwable unused2) {
                this.f6455d.put(d());
            }
            b();
            this.f6456e.quit();
        }
    }

    public final zzba a(int i8) {
        zzba zzbaVarPoll;
        try {
            zzbaVarPoll = this.f6455d.poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            zzbaVarPoll = null;
        }
        return zzbaVarPoll == null ? d() : zzbaVarPoll;
    }
}
