package com.google.android.gms.location;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.location.zze;

/* loaded from: classes.dex */
public class ActivityRecognition {

    /* renamed from: a, reason: collision with root package name */
    private static final Api.ClientKey<zzaz> f10183a;

    /* renamed from: b, reason: collision with root package name */
    private static final Api.AbstractClientBuilder<zzaz, Api.ApiOptions.NoOptions> f10184b;

    /* renamed from: c, reason: collision with root package name */
    public static final Api<Api.ApiOptions.NoOptions> f10185c;

    /* renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final ActivityRecognitionApi f10186d;

    public static abstract class zza<R extends Result> extends BaseImplementation.ApiMethodImpl<R, zzaz> {
    }

    static {
        Api.ClientKey<zzaz> clientKey = new Api.ClientKey<>();
        f10183a = clientKey;
        a aVar = new a();
        f10184b = aVar;
        f10185c = new Api<>("ActivityRecognition.API", aVar, clientKey);
        f10186d = new zze();
    }

    private ActivityRecognition() {
    }
}
