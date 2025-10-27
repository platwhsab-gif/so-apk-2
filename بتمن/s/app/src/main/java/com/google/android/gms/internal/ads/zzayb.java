package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzayb extends zzbbo<zzayb, zza> implements zzbcw {
    private static volatile zzbdf<zzayb> zzakh;
    private static final zzayb zzdmj;
    private String zzdmh = "";
    private zzaxn zzdmi;

    public static final class zza extends zzbbo.zza<zzayb, zza> implements zzbcw {
        private zza() {
            super(zzayb.zzdmj);
        }

        /* synthetic */ zza(d9 d9Var) {
            this();
        }
    }

    static {
        zzayb zzaybVar = new zzayb();
        zzdmj = zzaybVar;
        zzbbo.r(zzayb.class, zzaybVar);
    }

    private zzayb() {
    }

    public static zzayb A(zzbah zzbahVar) throws zzbbu {
        return (zzayb) zzbbo.e(zzdmj, zzbahVar);
    }

    public static zzayb y() {
        return zzdmj;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzayb>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzayb> zzbdfVar;
        d9 d9Var = null;
        switch (d9.f6555a[i8 - 1]) {
            case 1:
                return new zzayb();
            case 2:
                return new zza(d9Var);
            case 3:
                return zzbbo.p(zzdmj, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zzdmh", "zzdmi"});
            case 4:
                return zzdmj;
            case 5:
                zzbdf<zzayb> zzbdfVar2 = zzakh;
                zzbdf<zzayb> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzayb.class) {
                        zzbdf<zzayb> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdmj);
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

    public final String w() {
        return this.zzdmh;
    }

    public final zzaxn x() {
        zzaxn zzaxnVar = this.zzdmi;
        return zzaxnVar == null ? zzaxn.y() : zzaxnVar;
    }
}
