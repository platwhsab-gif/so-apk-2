package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
abstract class yc {
    yc() {
    }

    abstract int a(int i8, byte[] bArr, int i9, int i10);

    abstract int b(CharSequence charSequence, byte[] bArr, int i8, int i9);

    final boolean c(byte[] bArr, int i8, int i9) {
        return a(0, bArr, i8, i9) == 0;
    }
}
