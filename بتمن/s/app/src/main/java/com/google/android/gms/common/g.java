package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: classes.dex */
final class g extends f {

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f5924h;

    g(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f5924h = bArr;
    }

    @Override // com.google.android.gms.common.f
    final byte[] Z() {
        return this.f5924h;
    }
}
