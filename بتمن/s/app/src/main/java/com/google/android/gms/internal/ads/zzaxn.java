package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxn extends zzbbo<zzaxn, zza> implements zzbcw {
    private static volatile zzbdf<zzaxn> zzakh;
    private static final zzaxn zzdlk;
    private String zzdks = "";
    private zzbah zzdkt = zzbah.f8521h;
    private int zzdlj;

    public static final class zza extends zzbbo.zza<zzaxn, zza> implements zzbcw {
        private zza() {
            super(zzaxn.zzdlk);
        }

        /* synthetic */ zza(w8 w8Var) {
            this();
        }
    }

    static {
        zzaxn zzaxnVar = new zzaxn();
        zzdlk = zzaxnVar;
        zzbbo.r(zzaxn.class, zzaxnVar);
    }

    private zzaxn() {
    }

    public static zzaxn y() {
        return zzdlk;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxn>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxn> zzbdfVar;
        w8 w8Var = null;
        switch (w8.f7286a[i8 - 1]) {
            case 1:
                return new zzaxn();
            case 2:
                return new zza(w8Var);
            case 3:
                return zzbbo.p(zzdlk, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzdks", "zzdkt", "zzdlj"});
            case 4:
                return zzdlk;
            case 5:
                zzbdf<zzaxn> zzbdfVar2 = zzakh;
                zzbdf<zzaxn> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxn.class) {
                        zzbdf<zzaxn> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdlk);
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
        return this.zzdks;
    }

    public final zzbah x() {
        return this.zzdkt;
    }
}
