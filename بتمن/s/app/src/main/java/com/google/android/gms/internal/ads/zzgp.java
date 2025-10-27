package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzgp {

    /* renamed from: a, reason: collision with root package name */
    private final float f9088a;

    /* renamed from: b, reason: collision with root package name */
    private final float f9089b;

    /* renamed from: c, reason: collision with root package name */
    private final float f9090c;

    /* renamed from: d, reason: collision with root package name */
    private final float f9091d;

    /* renamed from: e, reason: collision with root package name */
    private final int f9092e;

    @VisibleForTesting
    public zzgp(float f8, float f9, float f10, float f11, int i8) {
        this.f9088a = f8;
        this.f9089b = f9;
        this.f9090c = f8 + f10;
        this.f9091d = f9 + f11;
        this.f9092e = i8;
    }

    final float a() {
        return this.f9088a;
    }

    final float b() {
        return this.f9089b;
    }

    final float c() {
        return this.f9090c;
    }

    final float d() {
        return this.f9091d;
    }

    final int e() {
        return this.f9092e;
    }
}
