package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaws extends zzbbo<zzaws, zza> implements zzbcw {
    private static volatile zzbdf<zzaws> zzakh;
    private static final zzaws zzdjq;
    private int zzdih;
    private zzbah zzdip = zzbah.f8521h;
    private zzawu zzdjp;

    public static final class zza extends zzbbo.zza<zzaws, zza> implements zzbcw {
        private zza() {
            super(zzaws.zzdjq);
        }

        /* synthetic */ zza(l8 l8Var) {
            this();
        }

        public final zza u(int i8) {
            q();
            ((zzaws) this.f8562h).x(0);
            return this;
        }

        public final zza v(zzawu zzawuVar) {
            q();
            ((zzaws) this.f8562h).B(zzawuVar);
            return this;
        }

        public final zza w(zzbah zzbahVar) {
            q();
            ((zzaws) this.f8562h).C(zzbahVar);
            return this;
        }
    }

    static {
        zzaws zzawsVar = new zzaws();
        zzdjq = zzawsVar;
        zzbbo.r(zzaws.class, zzawsVar);
    }

    private zzaws() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(zzawu zzawuVar) {
        zzawuVar.getClass();
        this.zzdjp = zzawuVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdip = zzbahVar;
    }

    public static zzaws E(zzbah zzbahVar) throws zzbbu {
        return (zzaws) zzbbo.e(zzdjq, zzbahVar);
    }

    public static zza G() {
        return (zza) ((zzbbo.zza) zzdjq.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzbah D() {
        return this.zzdip;
    }

    public final zzawu F() {
        zzawu zzawuVar = this.zzdjp;
        return zzawuVar == null ? zzawu.J() : zzawuVar;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaws>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaws> zzbdfVar;
        l8 l8Var = null;
        switch (l8.f6860a[i8 - 1]) {
            case 1:
                return new zzaws();
            case 2:
                return new zza(l8Var);
            case 3:
                return zzbbo.p(zzdjq, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzdih", "zzdjp", "zzdip"});
            case 4:
                return zzdjq;
            case 5:
                zzbdf<zzaws> zzbdfVar2 = zzakh;
                zzbdf<zzaws> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaws.class) {
                        zzbdf<zzaws> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdjq);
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
