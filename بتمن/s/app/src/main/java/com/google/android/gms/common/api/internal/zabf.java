package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* loaded from: classes.dex */
public interface zabf {
    void a(Bundle bundle);

    void b();

    void c(ConnectionResult connectionResult, Api<?> api, boolean z8);

    void d(int i8);

    void e();

    boolean f();

    <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T g(T t8);
}
