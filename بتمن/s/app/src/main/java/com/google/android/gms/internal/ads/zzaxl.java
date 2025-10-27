package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public enum zzaxl implements zzbbr {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    private static final zzbbs<zzaxl> zzall = new zzbbs<zzaxl>() { // from class: com.google.android.gms.internal.ads.v8
        @Override // com.google.android.gms.internal.ads.zzbbs
        public final /* synthetic */ zzbbr a(int i8) {
            return zzaxl.zzax(i8);
        }
    };
    private final int value;

    zzaxl(int i8) {
        this.value = i8;
    }

    public static zzaxl zzax(int i8) {
        if (i8 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i8 == 1) {
            return ENABLED;
        }
        if (i8 == 2) {
            return DISABLED;
        }
        if (i8 != 3) {
            return null;
        }
        return DESTROYED;
    }

    @Override // com.google.android.gms.internal.ads.zzbbr
    public final int zzhq() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
