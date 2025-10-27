package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class Common {

    /* renamed from: a, reason: collision with root package name */
    @KeepForSdk
    public static final Api.ClientKey<zah> f6072a;

    /* renamed from: b, reason: collision with root package name */
    @KeepForSdk
    public static final Api<Api.ApiOptions.NoOptions> f6073b;

    /* renamed from: c, reason: collision with root package name */
    private static final Api.AbstractClientBuilder<zah, Api.ApiOptions.NoOptions> f6074c;

    /* renamed from: d, reason: collision with root package name */
    public static final zae f6075d;

    static {
        Api.ClientKey<zah> clientKey = new Api.ClientKey<>();
        f6072a = clientKey;
        a aVar = new a();
        f6074c = aVar;
        f6073b = new Api<>("Common.API", aVar, clientKey);
        f6075d = new zae();
    }
}
