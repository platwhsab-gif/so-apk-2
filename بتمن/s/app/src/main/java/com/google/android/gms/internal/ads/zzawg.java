package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawg extends zzbbo<zzawg, zza> implements zzbcw {
    private static volatile zzbdf<zzawg> zzakh;
    private static final zzawg zzdja;
    private int zzdir;

    public static final class zza extends zzbbo.zza<zzawg, zza> implements zzbcw {
        private zza() {
            super(zzawg.zzdja);
        }

        /* synthetic */ zza(f8 f8Var) {
            this();
        }
    }

    static {
        zzawg zzawgVar = new zzawg();
        zzdja = zzawgVar;
        zzbbo.r(zzawg.class, zzawgVar);
    }

    private zzawg() {
    }

    public static zzawg x(zzbah zzbahVar) throws zzbbu {
        return (zzawg) zzbbo.e(zzdja, zzbahVar);
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawg>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawg> zzbdfVar;
        f8 f8Var = null;
        switch (f8.f6616a[i8 - 1]) {
            case 1:
                return new zzawg();
            case 2:
                return new zza(f8Var);
            case 3:
                return zzbbo.p(zzdja, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0003\u0000\u0000\u0000\u0002\u000b", new Object[]{"zzdir"});
            case 4:
                return zzdja;
            case 5:
                zzbdf<zzawg> zzbdfVar2 = zzakh;
                zzbdf<zzawg> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawg.class) {
                        zzbdf<zzawg> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdja);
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
        return this.zzdir;
    }
}
