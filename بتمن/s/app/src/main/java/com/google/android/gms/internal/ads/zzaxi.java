package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxi extends zzbbo<zzaxi, zza> implements zzbcw {
    private static volatile zzbdf<zzaxi> zzakh;
    private static final zzaxi zzdkv;
    private String zzdks = "";
    private zzbah zzdkt = zzbah.f8521h;
    private int zzdku;

    public static final class zza extends zzbbo.zza<zzaxi, zza> implements zzbcw {
        private zza() {
            super(zzaxi.zzdkv);
        }

        /* synthetic */ zza(t8 t8Var) {
            this();
        }

        public final zza u(zzbah zzbahVar) {
            q();
            ((zzaxi) this.f8562h).A(zzbahVar);
            return this;
        }

        public final zza v(zzb zzbVar) {
            q();
            ((zzaxi) this.f8562h).w(zzbVar);
            return this;
        }

        public final zza w(String str) {
            q();
            ((zzaxi) this.f8562h).B(str);
            return this;
        }
    }

    public enum zzb implements zzbbr {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);

        private static final zzbbs<zzb> zzall = new u8();
        private final int value;

        zzb(int i8) {
            this.value = i8;
        }

        public static zzb zzaw(int i8) {
            if (i8 == 0) {
                return UNKNOWN_KEYMATERIAL;
            }
            if (i8 == 1) {
                return SYMMETRIC;
            }
            if (i8 == 2) {
                return ASYMMETRIC_PRIVATE;
            }
            if (i8 == 3) {
                return ASYMMETRIC_PUBLIC;
            }
            if (i8 != 4) {
                return null;
            }
            return REMOTE;
        }

        @Override // com.google.android.gms.internal.ads.zzbbr
        public final int zzhq() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        zzaxi zzaxiVar = new zzaxi();
        zzdkv = zzaxiVar;
        zzbbo.r(zzaxi.class, zzaxiVar);
    }

    private zzaxi() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdkt = zzbahVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(String str) {
        str.getClass();
        this.zzdks = str;
    }

    public static zza F() {
        return (zza) ((zzbbo.zza) zzdkv.n(zzbbo.zze.f8569e, null, null));
    }

    public static zzaxi G() {
        return zzdkv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(zzb zzbVar) {
        zzbVar.getClass();
        this.zzdku = zzbVar.zzhq();
    }

    public final String C() {
        return this.zzdks;
    }

    public final zzbah D() {
        return this.zzdkt;
    }

    public final zzb E() {
        zzb zzbVarZzaw = zzb.zzaw(this.zzdku);
        return zzbVarZzaw == null ? zzb.UNRECOGNIZED : zzbVarZzaw;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxi>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxi> zzbdfVar;
        t8 t8Var = null;
        switch (t8.f7157a[i8 - 1]) {
            case 1:
                return new zzaxi();
            case 2:
                return new zza(t8Var);
            case 3:
                return zzbbo.p(zzdkv, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzdks", "zzdkt", "zzdku"});
            case 4:
                return zzdkv;
            case 5:
                zzbdf<zzaxi> zzbdfVar2 = zzakh;
                zzbdf<zzaxi> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxi.class) {
                        zzbdf<zzaxi> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdkv);
                            zzakh = zzbVar;
                            zzbdfVar = zzbVar;
                        }
                    }
                    zzbdfVar3 = zzbdfVar;
                }
                return zzbdfVar3;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
