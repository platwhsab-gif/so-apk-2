package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* loaded from: classes.dex */
public final class RootTelemetryConfigManager {

    /* renamed from: b, reason: collision with root package name */
    private static RootTelemetryConfigManager f6030b;

    /* renamed from: c, reason: collision with root package name */
    private static final RootTelemetryConfiguration f6031c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private RootTelemetryConfiguration f6032a;

    private RootTelemetryConfigManager() {
    }

    @KeepForSdk
    public static synchronized RootTelemetryConfigManager b() {
        if (f6030b == null) {
            f6030b = new RootTelemetryConfigManager();
        }
        return f6030b;
    }

    @KeepForSdk
    public RootTelemetryConfiguration a() {
        return this.f6032a;
    }

    @VisibleForTesting
    public final synchronized void c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f6032a = f6031c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f6032a;
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.C() < rootTelemetryConfiguration.C()) {
            this.f6032a = rootTelemetryConfiguration;
        }
    }
}
