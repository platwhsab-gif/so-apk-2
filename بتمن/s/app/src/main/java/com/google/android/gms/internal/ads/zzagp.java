package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Objects;

@zzadh
/* loaded from: classes.dex */
public final class zzagp extends zzagv {

    /* renamed from: g, reason: collision with root package name */
    private final String f7835g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7836h;

    public zzagp(String str, int i8) {
        this.f7835g = str;
        this.f7836h = i8;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzagp)) {
            zzagp zzagpVar = (zzagp) obj;
            if (Objects.a(this.f7835g, zzagpVar.f7835g) && Objects.a(Integer.valueOf(this.f7836h), Integer.valueOf(zzagpVar.f7836h))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzagu
    public final int o0() {
        return this.f7836h;
    }

    @Override // com.google.android.gms.internal.ads.zzagu
    public final String x() {
        return this.f7835g;
    }
}
