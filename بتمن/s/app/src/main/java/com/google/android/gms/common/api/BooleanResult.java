package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class BooleanResult implements Result {

    /* renamed from: g, reason: collision with root package name */
    private final Status f5515g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f5516h;

    @KeepForSdk
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BooleanResult)) {
            return false;
        }
        BooleanResult booleanResult = (BooleanResult) obj;
        return this.f5515g.equals(booleanResult.f5515g) && this.f5516h == booleanResult.f5516h;
    }

    @KeepForSdk
    public final int hashCode() {
        return ((this.f5515g.hashCode() + 527) * 31) + (this.f5516h ? 1 : 0);
    }

    @Override // com.google.android.gms.common.api.Result
    @KeepForSdk
    public Status l() {
        return this.f5515g;
    }
}
