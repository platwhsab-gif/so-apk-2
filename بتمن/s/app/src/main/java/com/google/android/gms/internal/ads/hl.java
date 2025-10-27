package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final /* synthetic */ class hl {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ int[] f6714a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f6715b;

    static {
        int[] iArr = new int[t0.a.values().length];
        f6715b = iArr;
        try {
            iArr[t0.a.INTERNAL_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6715b[t0.a.INVALID_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6715b[t0.a.NETWORK_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6715b[t0.a.NO_FILL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[t0.b.values().length];
        f6714a = iArr2;
        try {
            iArr2[t0.b.FEMALE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f6714a[t0.b.MALE.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f6714a[t0.b.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
