package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.util.List;

/* loaded from: classes.dex */
public final class zzaxr extends zzbbo<zzaxr, zza> implements zzbcw {
    private static volatile zzbdf<zzaxr> zzakh;
    private static final zzaxr zzdlt;
    private int zzdlq;
    private int zzdlr;
    private zzbbt<zzb> zzdls = zzbbo.s();

    public static final class zza extends zzbbo.zza<zzaxr, zza> implements zzbcw {
        private zza() {
            super(zzaxr.zzdlt);
        }

        /* synthetic */ zza(y8 y8Var) {
            this();
        }
    }

    public static final class zzb extends zzbbo<zzb, zza> implements zzbcw {
        private static volatile zzbdf<zzb> zzakh;
        private static final zzb zzdlx;
        private int zzdlj;
        private zzaxi zzdlu;
        private int zzdlv;
        private int zzdlw;

        public static final class zza extends zzbbo.zza<zzb, zza> implements zzbcw {
            private zza() {
                super(zzb.zzdlx);
            }

            /* synthetic */ zza(y8 y8Var) {
                this();
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzdlx = zzbVar;
            zzbbo.r(zzb.class, zzbVar);
        }

        private zzb() {
        }

        public final zzayd A() {
            zzayd zzaydVarZzbg = zzayd.zzbg(this.zzdlj);
            return zzaydVarZzbg == null ? zzayd.UNRECOGNIZED : zzaydVarZzbg;
        }

        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxr$zzb>] */
        @Override // com.google.android.gms.internal.ads.zzbbo
        protected final Object n(int i8, Object obj, Object obj2) {
            zzbdf<zzb> zzbdfVar;
            y8 y8Var = null;
            switch (y8.f7377a[i8 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(y8Var);
                case 3:
                    return zzbbo.p(zzdlx, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzdlu", "zzdlv", "zzdlw", "zzdlj"});
                case 4:
                    return zzdlx;
                case 5:
                    zzbdf<zzb> zzbdfVar2 = zzakh;
                    zzbdf<zzb> zzbdfVar3 = zzbdfVar2;
                    if (zzbdfVar2 == null) {
                        synchronized (zzb.class) {
                            zzbdf<zzb> zzbdfVar4 = zzakh;
                            zzbdfVar = zzbdfVar4;
                            if (zzbdfVar4 == null) {
                                ?? zzbVar = new zzbbo.zzb(zzdlx);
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

        public final boolean w() {
            return this.zzdlu != null;
        }

        public final zzaxi x() {
            zzaxi zzaxiVar = this.zzdlu;
            return zzaxiVar == null ? zzaxi.G() : zzaxiVar;
        }

        public final zzaxl y() {
            zzaxl zzaxlVarZzax = zzaxl.zzax(this.zzdlv);
            return zzaxlVarZzax == null ? zzaxl.UNRECOGNIZED : zzaxlVarZzax;
        }

        public final int z() {
            return this.zzdlw;
        }
    }

    static {
        zzaxr zzaxrVar = new zzaxr();
        zzdlt = zzaxrVar;
        zzbbo.r(zzaxr.class, zzaxrVar);
    }

    private zzaxr() {
    }

    public static zzaxr w(byte[] bArr) throws zzbbu {
        return (zzaxr) zzbbo.u(zzdlt, bArr);
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxr>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxr> zzbdfVar;
        y8 y8Var = null;
        switch (y8.f7377a[i8 - 1]) {
            case 1:
                return new zzaxr();
            case 2:
                return new zza(y8Var);
            case 3:
                return zzbbo.p(zzdlt, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzdlq", "zzdlr", "zzdls", zzb.class});
            case 4:
                return zzdlt;
            case 5:
                zzbdf<zzaxr> zzbdfVar2 = zzakh;
                zzbdf<zzaxr> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxr.class) {
                        zzbdf<zzaxr> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdlt);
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

    public final int x() {
        return this.zzdlr;
    }

    public final List<zzb> y() {
        return this.zzdls;
    }

    public final int z() {
        return this.zzdls.size();
    }
}
