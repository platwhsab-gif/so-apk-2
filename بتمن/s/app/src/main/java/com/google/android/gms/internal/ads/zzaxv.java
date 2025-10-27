package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxv extends zzbbo<zzaxv, zza> implements zzbcw {
    private static volatile zzbdf<zzaxv> zzakh;
    private static final zzaxv zzdmc;
    private int zzdih;
    private zzaxx zzdmb;

    public static final class zza extends zzbbo.zza<zzaxv, zza> implements zzbcw {
        private zza() {
            super(zzaxv.zzdmc);
        }

        /* synthetic */ zza(a9 a9Var) {
            this();
        }

        public final zza u(zzaxx zzaxxVar) {
            q();
            ((zzaxv) this.f8562h).A(zzaxxVar);
            return this;
        }

        public final zza v(int i8) {
            q();
            ((zzaxv) this.f8562h).x(0);
            return this;
        }
    }

    static {
        zzaxv zzaxvVar = new zzaxv();
        zzdmc = zzaxvVar;
        zzbbo.r(zzaxv.class, zzaxvVar);
    }

    private zzaxv() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(zzaxx zzaxxVar) {
        zzaxxVar.getClass();
        this.zzdmb = zzaxxVar;
    }

    public static zzaxv C(zzbah zzbahVar) throws zzbbu {
        return (zzaxv) zzbbo.e(zzdmc, zzbahVar);
    }

    public static zza E() {
        return (zza) ((zzbbo.zza) zzdmc.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzaxx D() {
        zzaxx zzaxxVar = this.zzdmb;
        return zzaxxVar == null ? zzaxx.x() : zzaxxVar;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxv>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxv> zzbdfVar;
        a9 a9Var = null;
        switch (a9.f6458a[i8 - 1]) {
            case 1:
                return new zzaxv();
            case 2:
                return new zza(a9Var);
            case 3:
                return zzbbo.p(zzdmc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzdih", "zzdmb"});
            case 4:
                return zzdmc;
            case 5:
                zzbdf<zzaxv> zzbdfVar2 = zzakh;
                zzbdf<zzaxv> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxv.class) {
                        zzbdf<zzaxv> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdmc);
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
