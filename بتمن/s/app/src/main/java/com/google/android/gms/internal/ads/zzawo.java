package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawo extends zzbbo<zzawo, zza> implements zzbcw {
    private static volatile zzbdf<zzawo> zzakh;
    private static final zzawo zzdjk;
    private zzawq zzdjj;

    public static final class zza extends zzbbo.zza<zzawo, zza> implements zzbcw {
        private zza() {
            super(zzawo.zzdjk);
        }

        /* synthetic */ zza(j8 j8Var) {
            this();
        }
    }

    static {
        zzawo zzawoVar = new zzawo();
        zzdjk = zzawoVar;
        zzbbo.r(zzawo.class, zzawoVar);
    }

    private zzawo() {
    }

    public static zzawo w(zzbah zzbahVar) throws zzbbu {
        return (zzawo) zzbbo.e(zzdjk, zzbahVar);
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawo>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawo> zzbdfVar;
        j8 j8Var = null;
        switch (j8.f6779a[i8 - 1]) {
            case 1:
                return new zzawo();
            case 2:
                return new zza(j8Var);
            case 3:
                return zzbbo.p(zzdjk, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0000\u0000\u0001\t", new Object[]{"zzdjj"});
            case 4:
                return zzdjk;
            case 5:
                zzbdf<zzawo> zzbdfVar2 = zzakh;
                zzbdf<zzawo> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawo.class) {
                        zzbdf<zzawo> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdjk);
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

    public final zzawq x() {
        zzawq zzawqVar = this.zzdjj;
        return zzawqVar == null ? zzawq.z() : zzawqVar;
    }
}
