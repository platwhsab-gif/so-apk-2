package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxt extends zzbbo<zzaxt, zza> implements zzbcw {
    private static volatile zzbdf<zzaxt> zzakh;
    private static final zzaxt zzdlz;
    private int zzdlq;
    private int zzdlr;
    private zzbbt<zzb> zzdly = zzbbo.s();

    public static final class zza extends zzbbo.zza<zzaxt, zza> implements zzbcw {
        private zza() {
            super(zzaxt.zzdlz);
        }

        /* synthetic */ zza(z8 z8Var) {
            this();
        }

        public final zza u(zzb zzbVar) {
            q();
            ((zzaxt) this.f8562h).w(zzbVar);
            return this;
        }

        public final zza v(int i8) {
            q();
            ((zzaxt) this.f8562h).z(i8);
            return this;
        }
    }

    public static final class zzb extends zzbbo<zzb, zza> implements zzbcw {
        private static volatile zzbdf<zzb> zzakh;
        private static final zzb zzdma;
        private String zzdks = "";
        private int zzdlj;
        private int zzdlv;
        private int zzdlw;

        public static final class zza extends zzbbo.zza<zzb, zza> implements zzbcw {
            private zza() {
                super(zzb.zzdma);
            }

            /* synthetic */ zza(z8 z8Var) {
                this();
            }

            public final zza u(zzaxl zzaxlVar) {
                q();
                ((zzb) this.f8562h).w(zzaxlVar);
                return this;
            }

            public final zza v(zzayd zzaydVar) {
                q();
                ((zzb) this.f8562h).B(zzaydVar);
                return this;
            }

            public final zza w(int i8) {
                q();
                ((zzb) this.f8562h).C(i8);
                return this;
            }

            public final zza x(String str) {
                q();
                ((zzb) this.f8562h).D(str);
                return this;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzdma = zzbVar;
            zzbbo.r(zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void B(zzayd zzaydVar) {
            zzaydVar.getClass();
            this.zzdlj = zzaydVar.zzhq();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void C(int i8) {
            this.zzdlw = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void D(String str) {
            str.getClass();
            this.zzdks = str;
        }

        public static zza E() {
            return (zza) ((zzbbo.zza) zzdma.n(zzbbo.zze.f8569e, null, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void w(zzaxl zzaxlVar) {
            zzaxlVar.getClass();
            this.zzdlv = zzaxlVar.zzhq();
        }

        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxt$zzb>] */
        @Override // com.google.android.gms.internal.ads.zzbbo
        protected final Object n(int i8, Object obj, Object obj2) {
            zzbdf<zzb> zzbdfVar;
            z8 z8Var = null;
            switch (z8.f7399a[i8 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(z8Var);
                case 3:
                    return zzbbo.p(zzdma, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzdks", "zzdlv", "zzdlw", "zzdlj"});
                case 4:
                    return zzdma;
                case 5:
                    zzbdf<zzb> zzbdfVar2 = zzakh;
                    zzbdf<zzb> zzbdfVar3 = zzbdfVar2;
                    if (zzbdfVar2 == null) {
                        synchronized (zzb.class) {
                            zzbdf<zzb> zzbdfVar4 = zzakh;
                            zzbdfVar = zzbdfVar4;
                            if (zzbdfVar4 == null) {
                                ?? zzbVar = new zzbbo.zzb(zzdma);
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

    static {
        zzaxt zzaxtVar = new zzaxt();
        zzdlz = zzaxtVar;
        zzbbo.r(zzaxt.class, zzaxtVar);
    }

    private zzaxt() {
    }

    public static zza A() {
        return (zza) ((zzbbo.zza) zzdlz.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(zzb zzbVar) {
        zzbVar.getClass();
        if (!this.zzdly.N()) {
            zzbbt<zzb> zzbbtVar = this.zzdly;
            int size = zzbbtVar.size();
            this.zzdly = zzbbtVar.u(size == 0 ? 10 : size << 1);
        }
        this.zzdly.add(zzbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(int i8) {
        this.zzdlr = i8;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxt>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxt> zzbdfVar;
        z8 z8Var = null;
        switch (z8.f7399a[i8 - 1]) {
            case 1:
                return new zzaxt();
            case 2:
                return new zza(z8Var);
            case 3:
                return zzbbo.p(zzdlz, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0003\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzdlq", "zzdlr", "zzdly", zzb.class});
            case 4:
                return zzdlz;
            case 5:
                zzbdf<zzaxt> zzbdfVar2 = zzakh;
                zzbdf<zzaxt> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxt.class) {
                        zzbdf<zzaxt> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdlz);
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
