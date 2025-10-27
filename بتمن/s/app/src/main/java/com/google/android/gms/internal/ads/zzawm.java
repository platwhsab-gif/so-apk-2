package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawm extends zzbbo<zzawm, zza> implements zzbcw {
    private static volatile zzbdf<zzawm> zzakh;
    private static final zzawm zzdji;
    private zzaxn zzdjh;

    public static final class zza extends zzbbo.zza<zzawm, zza> implements zzbcw {
        private zza() {
            super(zzawm.zzdji);
        }

        /* synthetic */ zza(i8 i8Var) {
            this();
        }
    }

    static {
        zzawm zzawmVar = new zzawm();
        zzdji = zzawmVar;
        zzbbo.r(zzawm.class, zzawmVar);
    }

    private zzawm() {
    }

    public static zzawm x() {
        return zzdji;
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawm>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawm> zzbdfVar;
        i8 i8Var = null;
        switch (i8.f6727a[i8 - 1]) {
            case 1:
                return new zzawm();
            case 2:
                return new zza(i8Var);
            case 3:
                return zzbbo.p(zzdji, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0003\u0000\u0000\u0000\u0002\t", new Object[]{"zzdjh"});
            case 4:
                return zzdji;
            case 5:
                zzbdf<zzawm> zzbdfVar2 = zzakh;
                zzbdf<zzawm> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawm.class) {
                        zzbdf<zzawm> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdji);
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

    public final zzaxn w() {
        zzaxn zzaxnVar = this.zzdjh;
        return zzaxnVar == null ? zzaxn.y() : zzaxnVar;
    }
}
