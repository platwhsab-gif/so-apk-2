package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class zal {

    /* renamed from: a, reason: collision with root package name */
    private final m.a<ApiKey<?>, ConnectionResult> f5869a;

    /* renamed from: b, reason: collision with root package name */
    private final m.a<ApiKey<?>, String> f5870b;

    /* renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource<Map<ApiKey<?>, String>> f5871c;

    /* renamed from: d, reason: collision with root package name */
    private int f5872d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5873e;

    public final Set<ApiKey<?>> a() {
        return this.f5869a.keySet();
    }

    public final void b(ApiKey<?> apiKey, ConnectionResult connectionResult, String str) {
        this.f5869a.put(apiKey, connectionResult);
        this.f5870b.put(apiKey, str);
        this.f5872d--;
        if (!connectionResult.C()) {
            this.f5873e = true;
        }
        if (this.f5872d == 0) {
            if (!this.f5873e) {
                this.f5871c.c(this.f5870b);
            } else {
                this.f5871c.b(new AvailabilityException(this.f5869a));
            }
        }
    }
}
