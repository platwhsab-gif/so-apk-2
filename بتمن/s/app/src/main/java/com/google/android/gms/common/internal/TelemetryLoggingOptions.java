package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;

@KeepForSdk
/* loaded from: classes.dex */
public class TelemetryLoggingOptions implements Api.ApiOptions.Optional {

    /* renamed from: h, reason: collision with root package name */
    public static final TelemetryLoggingOptions f6042h = a().a();

    /* renamed from: g, reason: collision with root package name */
    private final String f6043g;

    @KeepForSdk
    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f6044a;

        private Builder() {
        }

        /* synthetic */ Builder(zaac zaacVar) {
        }

        @KeepForSdk
        public TelemetryLoggingOptions a() {
            return new TelemetryLoggingOptions(this.f6044a, null);
        }
    }

    /* synthetic */ TelemetryLoggingOptions(String str, zaad zaadVar) {
        this.f6043g = str;
    }

    @KeepForSdk
    public static Builder a() {
        return new Builder(null);
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        String str = this.f6043g;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TelemetryLoggingOptions) {
            return Objects.a(this.f6043g, ((TelemetryLoggingOptions) obj).f6043g);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.b(this.f6043g);
    }
}
