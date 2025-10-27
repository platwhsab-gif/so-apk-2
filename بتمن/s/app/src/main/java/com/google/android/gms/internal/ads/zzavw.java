package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzavw extends zzbbo<zzavw, zza> implements zzbcw {
    private static volatile zzbdf<zzavw> zzakh;
    private static final zzavw zzdiu;
    private int zzdit;

    public static final class zza extends zzbbo.zza<zzavw, zza> implements zzbcw {
        private zza() {
            super(zzavw.zzdiu);
        }

        /* synthetic */ zza(a8 a8Var) {
            this();
        }
    }

    static {
        zzavw zzavwVar = new zzavw();
        zzdiu = zzavwVar;
        zzbbo.r(zzavw.class, zzavwVar);
    }

    private zzavw() {
    }

    public static zzavw x() {
        return zzdiu;
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzavw>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzavw> zzbdfVar;
        a8 a8Var = null;
        switch (a8.f6457a[i8 - 1]) {
            case 1:
                return new zzavw();
            case 2:
                return new zza(a8Var);
            case 3:
                return zzbbo.p(zzdiu, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzdit"});
            case 4:
                return zzdiu;
            case 5:
                zzbdf<zzavw> zzbdfVar2 = zzakh;
                zzbdf<zzavw> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzavw.class) {
                        zzbdf<zzavw> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdiu);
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
        return this.zzdit;
    }
}
