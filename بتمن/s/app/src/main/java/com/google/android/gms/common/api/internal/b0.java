package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
final class b0<T> implements OnCompleteListener<T> {

    /* renamed from: a, reason: collision with root package name */
    private final GoogleApiManager f5675a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5676b;

    /* renamed from: c, reason: collision with root package name */
    private final ApiKey<?> f5677c;

    /* renamed from: d, reason: collision with root package name */
    private final long f5678d;

    /* renamed from: e, reason: collision with root package name */
    private final long f5679e;

    @VisibleForTesting
    b0(GoogleApiManager googleApiManager, int i8, ApiKey<?> apiKey, long j8, long j9, String str, String str2) {
        this.f5675a = googleApiManager;
        this.f5676b = i8;
        this.f5677c = apiKey;
        this.f5678d = j8;
        this.f5679e = j9;
    }

    static <T> b0<T> b(GoogleApiManager googleApiManager, int i8, ApiKey<?> apiKey) {
        boolean zY;
        if (!googleApiManager.f()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = RootTelemetryConfigManager.b().a();
        if (rootTelemetryConfigurationA == null) {
            zY = true;
        } else {
            if (!rootTelemetryConfigurationA.u()) {
                return null;
            }
            zY = rootTelemetryConfigurationA.y();
            zabq zabqVarW = googleApiManager.w(apiKey);
            if (zabqVarW != null) {
                if (!(zabqVarW.s() instanceof BaseGmsClient)) {
                    return null;
                }
                BaseGmsClient baseGmsClient = (BaseGmsClient) zabqVarW.s();
                if (baseGmsClient.O() && !baseGmsClient.g()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationC = c(zabqVarW, baseGmsClient, i8);
                    if (connectionTelemetryConfigurationC == null) {
                        return null;
                    }
                    zabqVarW.E();
                    zY = connectionTelemetryConfigurationC.C();
                }
            }
        }
        return new b0<>(googleApiManager, i8, apiKey, zY ? System.currentTimeMillis() : 0L, zY ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static ConnectionTelemetryConfiguration c(zabq<?> zabqVar, BaseGmsClient<?> baseGmsClient, int i8) {
        int[] iArrT;
        int[] iArrU;
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM = baseGmsClient.M();
        if (connectionTelemetryConfigurationM == null || !connectionTelemetryConfigurationM.y() || ((iArrT = connectionTelemetryConfigurationM.t()) != null ? !ArrayUtils.a(iArrT, i8) : !((iArrU = connectionTelemetryConfigurationM.u()) == null || !ArrayUtils.a(iArrU, i8))) || zabqVar.p() >= connectionTelemetryConfigurationM.r()) {
            return null;
        }
        return connectionTelemetryConfigurationM;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void a(Task<T> task) {
        zabq zabqVarW;
        int iC;
        int i8;
        int i9;
        int i10;
        int iR;
        long j8;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        if (this.f5675a.f()) {
            RootTelemetryConfiguration rootTelemetryConfigurationA = RootTelemetryConfigManager.b().a();
            if ((rootTelemetryConfigurationA == null || rootTelemetryConfigurationA.u()) && (zabqVarW = this.f5675a.w(this.f5677c)) != null && (zabqVarW.s() instanceof BaseGmsClient)) {
                BaseGmsClient baseGmsClient = (BaseGmsClient) zabqVarW.s();
                boolean zY = this.f5678d > 0;
                int iE = baseGmsClient.E();
                if (rootTelemetryConfigurationA != null) {
                    zY &= rootTelemetryConfigurationA.y();
                    int iR2 = rootTelemetryConfigurationA.r();
                    int iT = rootTelemetryConfigurationA.t();
                    iC = rootTelemetryConfigurationA.C();
                    if (baseGmsClient.O() && !baseGmsClient.g()) {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationC = c(zabqVarW, baseGmsClient, this.f5676b);
                        if (connectionTelemetryConfigurationC == null) {
                            return;
                        }
                        boolean z8 = connectionTelemetryConfigurationC.C() && this.f5678d > 0;
                        iT = connectionTelemetryConfigurationC.r();
                        zY = z8;
                    }
                    i8 = iR2;
                    i9 = iT;
                } else {
                    iC = 0;
                    i8 = 5000;
                    i9 = 100;
                }
                GoogleApiManager googleApiManager = this.f5675a;
                if (task.n()) {
                    i10 = 0;
                    iR = 0;
                } else {
                    if (task.l()) {
                        i10 = 100;
                    } else {
                        Exception excI = task.i();
                        if (excI instanceof ApiException) {
                            Status statusA = ((ApiException) excI).a();
                            int iT2 = statusA.t();
                            ConnectionResult connectionResultR = statusA.r();
                            iR = connectionResultR == null ? -1 : connectionResultR.r();
                            i10 = iT2;
                        } else {
                            i10 = 101;
                        }
                    }
                    iR = -1;
                }
                if (zY) {
                    long j9 = this.f5678d;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j8 = j9;
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f5679e);
                } else {
                    j8 = 0;
                    jCurrentTimeMillis = 0;
                    iElapsedRealtime = -1;
                }
                googleApiManager.F(new MethodInvocation(this.f5676b, i10, iR, j8, jCurrentTimeMillis, null, null, iE, iElapsedRealtime), iC, i8, i9);
            }
        }
    }
}
