package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public enum zzawk implements zzbbr {
    UNKNOWN_FORMAT(0),
    UNCOMPRESSED(1),
    COMPRESSED(2),
    UNRECOGNIZED(-1);

    private static final zzbbs<zzawk> zzall = new zzbbs<zzawk>() { // from class: com.google.android.gms.internal.ads.h8
        @Override // com.google.android.gms.internal.ads.zzbbs
        public final /* synthetic */ zzbbr a(int i8) {
            return zzawk.zzaq(i8);
        }
    };
    private final int value;

    zzawk(int i8) {
        this.value = i8;
    }

    public static zzawk zzaq(int i8) {
        if (i8 == 0) {
            return UNKNOWN_FORMAT;
        }
        if (i8 == 1) {
            return UNCOMPRESSED;
        }
        if (i8 != 2) {
            return null;
        }
        return COMPRESSED;
    }

    @Override // com.google.android.gms.internal.ads.zzbbr
    public final int zzhq() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
