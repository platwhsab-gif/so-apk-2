package com.google.android.gms.internal.appset;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* loaded from: classes.dex */
public final class zzp extends GoogleApi<Api.ApiOptions.NoOptions> implements AppSetIdClient {

    /* renamed from: m, reason: collision with root package name */
    private static final Api.ClientKey<zzd> f10065m;

    /* renamed from: n, reason: collision with root package name */
    private static final Api.AbstractClientBuilder<zzd, Api.ApiOptions.NoOptions> f10066n;

    /* renamed from: o, reason: collision with root package name */
    private static final Api<Api.ApiOptions.NoOptions> f10067o;

    /* renamed from: k, reason: collision with root package name */
    private final Context f10068k;

    /* renamed from: l, reason: collision with root package name */
    private final GoogleApiAvailabilityLight f10069l;

    static {
        Api.ClientKey<zzd> clientKey = new Api.ClientKey<>();
        f10065m = clientKey;
        c cVar = new c();
        f10066n = cVar;
        f10067o = new Api<>("AppSet.API", cVar, clientKey);
    }

    zzp(Context context, GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        super(context, f10067o, Api.ApiOptions.f5509d, GoogleApi.Settings.f5527c);
        this.f10068k = context;
        this.f10069l = googleApiAvailabilityLight;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> a() {
        return this.f10069l.j(this.f10068k, 212800000) == 0 ? e(TaskApiCall.a().d(com.google.android.gms.appset.zze.f5413a).b(new RemoteCall() { // from class: com.google.android.gms.internal.appset.zzm
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((zzg) ((zzd) obj).I()).T(new com.google.android.gms.appset.zza(null, null), new d(this.f10064a, (TaskCompletionSource) obj2));
            }
        }).c(false).e(27601).a()) : Tasks.c(new ApiException(new Status(17)));
    }
}
