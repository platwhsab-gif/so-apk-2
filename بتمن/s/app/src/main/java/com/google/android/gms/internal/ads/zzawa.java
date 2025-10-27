package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawa extends zzbbo<zzawa, zza> implements zzbcw {
    private static volatile zzbdf<zzawa> zzakh;
    private static final zzawa zzdix;
    private int zzdir;
    private zzawc zzdiv;

    public static final class zza extends zzbbo.zza<zzawa, zza> implements zzbcw {
        private zza() {
            super(zzawa.zzdix);
        }

        /* synthetic */ zza(c8 c8Var) {
            this();
        }
    }

    static {
        zzawa zzawaVar = new zzawa();
        zzdix = zzawaVar;
        zzbbo.r(zzawa.class, zzawaVar);
    }

    private zzawa() {
    }

    public static zzawa x(zzbah zzbahVar) throws zzbbu {
        return (zzawa) zzbbo.e(zzdix, zzbahVar);
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawa>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawa> zzbdfVar;
        c8 c8Var = null;
        switch (c8.f6517a[i8 - 1]) {
            case 1:
                return new zzawa();
            case 2:
                return new zza(c8Var);
            case 3:
                return zzbbo.p(zzdix, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzdiv", "zzdir"});
            case 4:
                return zzdix;
            case 5:
                zzbdf<zzawa> zzbdfVar2 = zzakh;
                zzbdf<zzawa> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawa.class) {
                        zzbdf<zzawa> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdix);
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

    public final zzawc y() {
        zzawc zzawcVar = this.zzdiv;
        return zzawcVar == null ? zzawc.x() : zzawcVar;
    }
}
