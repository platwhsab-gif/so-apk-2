package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzavu extends zzbbo<zzavu, zza> implements zzbcw {
    private static volatile zzbdf<zzavu> zzakh;
    private static final zzavu zzdis;
    private zzavw zzdio;
    private int zzdir;

    public static final class zza extends zzbbo.zza<zzavu, zza> implements zzbcw {
        private zza() {
            super(zzavu.zzdis);
        }

        /* synthetic */ zza(z7 z7Var) {
            this();
        }
    }

    static {
        zzavu zzavuVar = new zzavu();
        zzdis = zzavuVar;
        zzbbo.r(zzavu.class, zzavuVar);
    }

    private zzavu() {
    }

    public static zzavu x(zzbah zzbahVar) throws zzbbu {
        return (zzavu) zzbbo.e(zzdis, zzbahVar);
    }

    public static zzavu z() {
        return zzdis;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzavu>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzavu> zzbdfVar;
        z7 z7Var = null;
        switch (z7.f7398a[i8 - 1]) {
            case 1:
                return new zzavu();
            case 2:
                return new zza(z7Var);
            case 3:
                return zzbbo.p(zzdis, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzdio", "zzdir"});
            case 4:
                return zzdis;
            case 5:
                zzbdf<zzavu> zzbdfVar2 = zzakh;
                zzbdf<zzavu> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzavu.class) {
                        zzbdf<zzavu> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdis);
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

    public final zzavw y() {
        zzavw zzavwVar = this.zzdio;
        return zzavwVar == null ? zzavw.x() : zzavwVar;
    }
}
