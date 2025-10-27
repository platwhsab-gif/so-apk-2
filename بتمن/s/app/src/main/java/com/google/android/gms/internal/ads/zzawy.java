package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public enum zzawy implements zzbbr {
    UNKNOWN_CURVE(0),
    NIST_P224(1),
    NIST_P256(2),
    NIST_P384(3),
    NIST_P521(4),
    UNRECOGNIZED(-1);

    private static final zzbbs<zzawy> zzall = new zzbbs<zzawy>() { // from class: com.google.android.gms.internal.ads.o8
        @Override // com.google.android.gms.internal.ads.zzbbs
        public final /* synthetic */ zzbbr a(int i8) {
            return zzawy.zzat(i8);
        }
    };
    private final int value;

    zzawy(int i8) {
        this.value = i8;
    }

    public static zzawy zzat(int i8) {
        if (i8 == 0) {
            return UNKNOWN_CURVE;
        }
        if (i8 == 1) {
            return NIST_P224;
        }
        if (i8 == 2) {
            return NIST_P256;
        }
        if (i8 == 3) {
            return NIST_P384;
        }
        if (i8 != 4) {
            return null;
        }
        return NIST_P521;
    }

    @Override // com.google.android.gms.internal.ads.zzbbr
    public final int zzhq() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
