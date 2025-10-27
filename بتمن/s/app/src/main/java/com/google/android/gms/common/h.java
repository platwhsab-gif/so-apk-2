package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
abstract class h extends f {

    /* renamed from: i, reason: collision with root package name */
    private static final WeakReference<byte[]> f5925i = new WeakReference<>(null);

    /* renamed from: h, reason: collision with root package name */
    private WeakReference<byte[]> f5926h;

    h(byte[] bArr) {
        super(bArr);
        this.f5926h = f5925i;
    }

    @Override // com.google.android.gms.common.f
    final byte[] Z() {
        byte[] bArrC0;
        synchronized (this) {
            bArrC0 = this.f5926h.get();
            if (bArrC0 == null) {
                bArrC0 = c0();
                this.f5926h = new WeakReference<>(bArrC0);
            }
        }
        return bArrC0;
    }

    protected abstract byte[] c0();
}
