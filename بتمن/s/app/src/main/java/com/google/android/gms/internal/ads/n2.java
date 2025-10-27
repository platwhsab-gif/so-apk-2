package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* loaded from: classes.dex */
final class n2 extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    private Context f6927d;

    n2(Context context) {
        this.f6927d = context;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        boolean zD;
        try {
            zD = AdvertisingIdClient.d(this.f6927d);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e8) {
            zzane.d("Fail to get isAdIdFakeForDebugLogging", e8);
            zD = false;
        }
        zzamy.l(zD);
        StringBuilder sb = new StringBuilder(43);
        sb.append("Update ad debug logging enablement as ");
        sb.append(zD);
        zzane.i(sb.toString());
    }
}
