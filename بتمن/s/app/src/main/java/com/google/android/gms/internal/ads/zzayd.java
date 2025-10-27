package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public enum zzayd implements zzbbr {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);

    private static final zzbbs<zzayd> zzall = new zzbbs<zzayd>() { // from class: com.google.android.gms.internal.ads.e9
        @Override // com.google.android.gms.internal.ads.zzbbs
        public final /* synthetic */ zzbbr a(int i8) {
            return zzayd.zzbg(i8);
        }
    };
    private final int value;

    zzayd(int i8) {
        this.value = i8;
    }

    public static zzayd zzbg(int i8) {
        if (i8 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i8 == 1) {
            return TINK;
        }
        if (i8 == 2) {
            return LEGACY;
        }
        if (i8 == 3) {
            return RAW;
        }
        if (i8 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    @Override // com.google.android.gms.internal.ads.zzbbr
    public final int zzhq() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
