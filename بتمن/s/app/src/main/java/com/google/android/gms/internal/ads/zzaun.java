package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzaun<P> {

    /* renamed from: a, reason: collision with root package name */
    private final P f8389a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f8390b;

    /* renamed from: c, reason: collision with root package name */
    private final zzaxl f8391c;

    /* renamed from: d, reason: collision with root package name */
    private final zzayd f8392d;

    public zzaun(P p8, byte[] bArr, zzaxl zzaxlVar, zzayd zzaydVar) {
        this.f8389a = p8;
        this.f8390b = Arrays.copyOf(bArr, bArr.length);
        this.f8391c = zzaxlVar;
        this.f8392d = zzaydVar;
    }

    public final P a() {
        return this.f8389a;
    }

    public final byte[] b() {
        byte[] bArr = this.f8390b;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
