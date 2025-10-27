package com.google.android.gms.internal.ads;

import java.math.BigInteger;

@zzadh
/* loaded from: classes.dex */
public final class zzajt {

    /* renamed from: a, reason: collision with root package name */
    private BigInteger f8010a = BigInteger.ONE;

    public final synchronized String a() {
        String string;
        string = this.f8010a.toString();
        this.f8010a = this.f8010a.add(BigInteger.ONE);
        return string;
    }
}
