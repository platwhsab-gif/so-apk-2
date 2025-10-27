package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzavo extends zzbbo<zzavo, zza> implements zzbcw {
    private static volatile zzbdf<zzavo> zzakh;
    private static final zzavo zzdik;
    private int zzdih;
    private zzavs zzdii;
    private zzaxc zzdij;

    public static final class zza extends zzbbo.zza<zzavo, zza> implements zzbcw {
        private zza() {
            super(zzavo.zzdik);
        }

        /* synthetic */ zza(w7 w7Var) {
            this();
        }

        public final zza u(int i8) {
            q();
            ((zzavo) this.f8562h).x(i8);
            return this;
        }

        public final zza v(zzavs zzavsVar) {
            q();
            ((zzavo) this.f8562h).B(zzavsVar);
            return this;
        }

        public final zza w(zzaxc zzaxcVar) {
            q();
            ((zzavo) this.f8562h).C(zzaxcVar);
            return this;
        }
    }

    static {
        zzavo zzavoVar = new zzavo();
        zzdik = zzavoVar;
        zzbbo.r(zzavo.class, zzavoVar);
    }

    private zzavo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(zzavs zzavsVar) {
        zzavsVar.getClass();
        this.zzdii = zzavsVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(zzaxc zzaxcVar) {
        zzaxcVar.getClass();
        this.zzdij = zzaxcVar;
    }

    public static zzavo D(zzbah zzbahVar) throws zzbbu {
        return (zzavo) zzbbo.e(zzdik, zzbahVar);
    }

    public static zza G() {
        return (zza) ((zzbbo.zza) zzdik.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzavs E() {
        zzavs zzavsVar = this.zzdii;
        return zzavsVar == null ? zzavs.H() : zzavsVar;
    }

    public final zzaxc F() {
        zzaxc zzaxcVar = this.zzdij;
        return zzaxcVar == null ? zzaxc.H() : zzaxcVar;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzavo>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzavo> zzbdfVar;
        w7 w7Var = null;
        switch (w7.f7285a[i8 - 1]) {
            case 1:
                return new zzavo();
            case 2:
                return new zza(w7Var);
            case 3:
                return zzbbo.p(zzdik, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zzdih", "zzdii", "zzdij"});
            case 4:
                return zzdik;
            case 5:
                zzbdf<zzavo> zzbdfVar2 = zzakh;
                zzbdf<zzavo> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzavo.class) {
                        zzbdf<zzavo> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdik);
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

    public final int w() {
        return this.zzdih;
    }
}
