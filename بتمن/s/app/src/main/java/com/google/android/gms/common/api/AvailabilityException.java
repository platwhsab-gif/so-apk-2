package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import m.a;

/* loaded from: classes.dex */
public class AvailabilityException extends Exception {

    /* renamed from: g, reason: collision with root package name */
    private final a<ApiKey<?>, ConnectionResult> f5511g;

    public AvailabilityException(a<ApiKey<?>, ConnectionResult> aVar) {
        this.f5511g = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z8 = true;
        for (ApiKey<?> apiKey : this.f5511g.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) Preconditions.k(this.f5511g.get(apiKey));
            z8 &= !connectionResult.C();
            String strB = apiKey.b();
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 2 + strValueOf.length());
            sb.append(strB);
            sb.append(": ");
            sb.append(strValueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z8 ? "None of the queried APIs are available. " : "Some of the queried APIs are unavailable. ");
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
