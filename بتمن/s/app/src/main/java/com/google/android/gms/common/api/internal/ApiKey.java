package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class ApiKey<O extends Api.ApiOptions> {

    /* renamed from: a, reason: collision with root package name */
    private final int f5568a;

    /* renamed from: b, reason: collision with root package name */
    private final Api<O> f5569b;

    /* renamed from: c, reason: collision with root package name */
    private final O f5570c;

    /* renamed from: d, reason: collision with root package name */
    private final String f5571d;

    private ApiKey(Api<O> api, O o8, String str) {
        this.f5569b = api;
        this.f5570c = o8;
        this.f5571d = str;
        this.f5568a = Objects.b(api, o8, str);
    }

    public static <O extends Api.ApiOptions> ApiKey<O> a(Api<O> api, O o8, String str) {
        return new ApiKey<>(api, o8, str);
    }

    public final String b() {
        return this.f5569b.d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApiKey)) {
            return false;
        }
        ApiKey apiKey = (ApiKey) obj;
        return Objects.a(this.f5569b, apiKey.f5569b) && Objects.a(this.f5570c, apiKey.f5570c) && Objects.a(this.f5571d, apiKey.f5571d);
    }

    public final int hashCode() {
        return this.f5568a;
    }
}
