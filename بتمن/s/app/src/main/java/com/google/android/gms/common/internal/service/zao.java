package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.internal.base.zad;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class zao extends GoogleApi<TelemetryLoggingOptions> implements TelemetryLoggingClient {

    /* renamed from: k, reason: collision with root package name */
    private static final Api.ClientKey<zap> f6077k;

    /* renamed from: l, reason: collision with root package name */
    private static final Api.AbstractClientBuilder<zap, TelemetryLoggingOptions> f6078l;

    /* renamed from: m, reason: collision with root package name */
    private static final Api<TelemetryLoggingOptions> f6079m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f6080n = 0;

    static {
        Api.ClientKey<zap> clientKey = new Api.ClientKey<>();
        f6077k = clientKey;
        b bVar = new b();
        f6078l = bVar;
        f6079m = new Api<>("ClientTelemetry.API", bVar, clientKey);
    }

    public zao(Context context, TelemetryLoggingOptions telemetryLoggingOptions) {
        super(context, f6079m, telemetryLoggingOptions, GoogleApi.Settings.f5527c);
    }

    @Override // com.google.android.gms.common.internal.TelemetryLoggingClient
    public final Task<Void> b(final TelemetryData telemetryData) {
        TaskApiCall.Builder builderA = TaskApiCall.a();
        builderA.d(zad.f10076a);
        builderA.c(false);
        builderA.b(new RemoteCall() { // from class: com.google.android.gms.common.internal.service.zam
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void a(Object obj, Object obj2) throws RemoteException {
                TelemetryData telemetryData2 = telemetryData;
                int i8 = zao.f6080n;
                ((zai) ((zap) obj).I()).c0(telemetryData2);
                ((TaskCompletionSource) obj2).c(null);
            }
        });
        return d(builderA.a());
    }
}
