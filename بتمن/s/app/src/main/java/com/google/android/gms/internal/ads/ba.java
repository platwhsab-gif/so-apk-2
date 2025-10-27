package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class ba {

    /* renamed from: a, reason: collision with root package name */
    private final zzbav f6489a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6490b;

    private ba(int i8) {
        byte[] bArr = new byte[i8];
        this.f6490b = bArr;
        this.f6489a = zzbav.v0(bArr);
    }

    /* synthetic */ ba(int i8, x9 x9Var) {
        this(i8);
    }

    public final zzbah a() {
        this.f6489a.o();
        return new da(this.f6490b);
    }

    public final zzbav b() {
        return this.f6489a;
    }
}
