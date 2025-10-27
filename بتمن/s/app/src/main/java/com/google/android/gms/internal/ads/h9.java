package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final /* synthetic */ class h9 {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f6693a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f6694b;

    static {
        int[] iArr = new int[zzayv.values().length];
        f6694b = iArr;
        try {
            iArr[zzayv.NIST_P256.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6694b[zzayv.NIST_P384.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6694b[zzayv.NIST_P521.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[zzayw.values().length];
        f6693a = iArr2;
        try {
            iArr2[zzayw.UNCOMPRESSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f6693a[zzayw.COMPRESSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
