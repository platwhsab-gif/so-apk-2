package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final /* synthetic */ class r7 {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f7072a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f7073b;

    /* renamed from: c, reason: collision with root package name */
    static final /* synthetic */ int[] f7074c;

    static {
        int[] iArr = new int[zzawk.values().length];
        f7074c = iArr;
        try {
            iArr[zzawk.UNCOMPRESSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7074c[zzawk.COMPRESSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[zzawy.values().length];
        f7073b = iArr2;
        try {
            iArr2[zzawy.NIST_P256.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7073b[zzawy.NIST_P384.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7073b[zzawy.NIST_P521.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr3 = new int[zzaxa.values().length];
        f7072a = iArr3;
        try {
            iArr3[zzaxa.SHA1.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7072a[zzaxa.SHA256.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f7072a[zzaxa.SHA512.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
