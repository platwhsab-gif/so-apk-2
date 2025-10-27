package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import com.google.android.gms.internal.ads.zzarr;
import com.google.android.gms.internal.ads.zzarz;
import com.google.android.gms.internal.ads.zzasb;

@TargetApi(17)
@zzadh
/* loaded from: classes.dex */
public final class zzaro<WebViewT extends zzarr & zzarz & zzasb> {

    /* renamed from: a, reason: collision with root package name */
    private final zzarq f8318a;

    /* renamed from: b, reason: collision with root package name */
    private final WebViewT f8319b;

    private zzaro(WebViewT webviewt, zzarq zzarqVar) {
        this.f8318a = zzarqVar;
        this.f8319b = webviewt;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.o6, com.google.android.gms.internal.ads.zzarq] */
    public static zzaro<zzaqw> a(final zzaqw zzaqwVar) {
        return new zzaro<>(zzaqwVar, new Object(zzaqwVar) { // from class: com.google.android.gms.internal.ads.o6

            /* renamed from: a, reason: collision with root package name */
            private final zzaqw f6962a;

            {
                this.f6962a = zzaqwVar;
            }
        });
    }
}
