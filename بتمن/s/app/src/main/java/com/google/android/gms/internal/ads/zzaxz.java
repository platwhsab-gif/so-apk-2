package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxz extends zzbbo<zzaxz, zza> implements zzbcw {
    private static volatile zzbdf<zzaxz> zzakh;
    private static final zzaxz zzdmg;
    private int zzdih;
    private zzayb zzdmf;

    public static final class zza extends zzbbo.zza<zzaxz, zza> implements zzbcw {
        private zza() {
            super(zzaxz.zzdmg);
        }

        /* synthetic */ zza(c9 c9Var) {
            this();
        }

        public final zza u(zzayb zzaybVar) {
            q();
            ((zzaxz) this.f8562h).A(zzaybVar);
            return this;
        }

        public final zza v(int i8) {
            q();
            ((zzaxz) this.f8562h).x(0);
            return this;
        }
    }

    static {
        zzaxz zzaxzVar = new zzaxz();
        zzdmg = zzaxzVar;
        zzbbo.r(zzaxz.class, zzaxzVar);
    }

    private zzaxz() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(zzayb zzaybVar) {
        zzaybVar.getClass();
        this.zzdmf = zzaybVar;
    }

    public static zza C() {
        return (zza) ((zzbbo.zza) zzdmg.n(zzbbo.zze.f8569e, null, null));
    }

    public static zzaxz E(zzbah zzbahVar) throws zzbbu {
        return (zzaxz) zzbbo.e(zzdmg, zzbahVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzayb B() {
        zzayb zzaybVar = this.zzdmf;
        return zzaybVar == null ? zzayb.y() : zzaybVar;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxz>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxz> zzbdfVar;
        c9 c9Var = null;
        switch (c9.f6518a[i8 - 1]) {
            case 1:
                return new zzaxz();
            case 2:
                return new zza(c9Var);
            case 3:
                return zzbbo.p(zzdmg, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzdih", "zzdmf"});
            case 4:
                return zzdmg;
            case 5:
                zzbdf<zzaxz> zzbdfVar2 = zzakh;
                zzbdf<zzaxz> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxz.class) {
                        zzbdf<zzaxz> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdmg);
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
