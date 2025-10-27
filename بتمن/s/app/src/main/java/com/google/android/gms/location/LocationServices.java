package com.google.android.gms.location;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.location.zzbk;

/* loaded from: classes.dex */
public class LocationServices {

    /* renamed from: a, reason: collision with root package name */
    private static final Api.ClientKey<zzaz> f10237a;

    /* renamed from: b, reason: collision with root package name */
    private static final Api.AbstractClientBuilder<zzaz, Api.ApiOptions.NoOptions> f10238b;

    /* renamed from: c, reason: collision with root package name */
    public static final Api<Api.ApiOptions.NoOptions> f10239c;

    /* renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final FusedLocationProviderApi f10240d;

    /* renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final GeofencingApi f10241e;

    /* renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final SettingsApi f10242f;

    public static abstract class zza<R extends Result> extends BaseImplementation.ApiMethodImpl<R, zzaz> {
    }

    static {
        Api.ClientKey<zzaz> clientKey = new Api.ClientKey<>();
        f10237a = clientKey;
        b bVar = new b();
        f10238b = bVar;
        f10239c = new Api<>("LocationServices.API", bVar, clientKey);
        f10240d = new com.google.android.gms.internal.location.zzq();
        f10241e = new com.google.android.gms.internal.location.zzaf();
        f10242f = new zzbk();
    }

    private LocationServices() {
    }
}
