package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public enum zzaxa implements zzbbr {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA224(2),
    SHA256(3),
    SHA512(4),
    UNRECOGNIZED(-1);

    private static final zzbbs<zzaxa> zzall = new zzbbs<zzaxa>() { // from class: com.google.android.gms.internal.ads.p8
        @Override // com.google.android.gms.internal.ads.zzbbs
        public final /* synthetic */ zzbbr a(int i8) {
            return zzaxa.zzau(i8);
        }
    };
    private final int value;

    zzaxa(int i8) {
        this.value = i8;
    }

    public static zzaxa zzau(int i8) {
        if (i8 == 0) {
            return UNKNOWN_HASH;
        }
        if (i8 == 1) {
            return SHA1;
        }
        if (i8 == 2) {
            return SHA224;
        }
        if (i8 == 3) {
            return SHA256;
        }
        if (i8 != 4) {
            return null;
        }
        return SHA512;
    }

    @Override // com.google.android.gms.internal.ads.zzbbr
    public final int zzhq() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
