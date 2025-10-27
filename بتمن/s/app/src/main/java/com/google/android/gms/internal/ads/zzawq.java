package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawq extends zzbbo<zzawq, zza> implements zzbcw {
    private static volatile zzbdf<zzawq> zzakh;
    private static final zzawq zzdjo;
    private zzaww zzdjl;
    private zzawm zzdjm;
    private int zzdjn;

    public static final class zza extends zzbbo.zza<zzawq, zza> implements zzbcw {
        private zza() {
            super(zzawq.zzdjo);
        }

        /* synthetic */ zza(k8 k8Var) {
            this();
        }
    }

    static {
        zzawq zzawqVar = new zzawq();
        zzdjo = zzawqVar;
        zzbbo.r(zzawq.class, zzawqVar);
    }

    private zzawq() {
    }

    public static zzawq z() {
        return zzdjo;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawq>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawq> zzbdfVar;
        k8 k8Var = null;
        switch (k8.f6812a[i8 - 1]) {
            case 1:
                return new zzawq();
            case 2:
                return new zza(k8Var);
            case 3:
                return zzbbo.p(zzdjo, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zzdjl", "zzdjm", "zzdjn"});
            case 4:
                return zzdjo;
            case 5:
                zzbdf<zzawq> zzbdfVar2 = zzakh;
                zzbdf<zzawq> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawq.class) {
                        zzbdf<zzawq> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdjo);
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

    public final zzaww w() {
        zzaww zzawwVar = this.zzdjl;
        return zzawwVar == null ? zzaww.z() : zzawwVar;
    }

    public final zzawm x() {
        zzawm zzawmVar = this.zzdjm;
        return zzawmVar == null ? zzawm.x() : zzawmVar;
    }

    public final zzawk y() {
        zzawk zzawkVarZzaq = zzawk.zzaq(this.zzdjn);
        return zzawkVarZzaq == null ? zzawk.UNRECOGNIZED : zzawkVarZzaq;
    }
}
