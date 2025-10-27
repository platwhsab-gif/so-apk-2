package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxc extends zzbbo<zzaxc, zza> implements zzbcw {
    private static volatile zzbdf<zzaxc> zzakh;
    private static final zzaxc zzdkn;
    private int zzdih;
    private zzbah zzdip = zzbah.f8521h;
    private zzaxg zzdkm;

    public static final class zza extends zzbbo.zza<zzaxc, zza> implements zzbcw {
        private zza() {
            super(zzaxc.zzdkn);
        }

        /* synthetic */ zza(q8 q8Var) {
            this();
        }

        public final zza u(zzbah zzbahVar) {
            q();
            ((zzaxc) this.f8562h).D(zzbahVar);
            return this;
        }

        public final zza v(int i8) {
            q();
            ((zzaxc) this.f8562h).x(0);
            return this;
        }

        public final zza w(zzaxg zzaxgVar) {
            q();
            ((zzaxc) this.f8562h).C(zzaxgVar);
            return this;
        }
    }

    static {
        zzaxc zzaxcVar = new zzaxc();
        zzdkn = zzaxcVar;
        zzbbo.r(zzaxc.class, zzaxcVar);
    }

    private zzaxc() {
    }

    public static zzaxc B(zzbah zzbahVar) throws zzbbu {
        return (zzaxc) zzbbo.e(zzdkn, zzbahVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(zzaxg zzaxgVar) {
        zzaxgVar.getClass();
        this.zzdkm = zzaxgVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdip = zzbahVar;
    }

    public static zza G() {
        return (zza) ((zzbbo.zza) zzdkn.n(zzbbo.zze.f8569e, null, null));
    }

    public static zzaxc H() {
        return zzdkn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzbah E() {
        return this.zzdip;
    }

    public final zzaxg F() {
        zzaxg zzaxgVar = this.zzdkm;
        return zzaxgVar == null ? zzaxg.y() : zzaxgVar;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxc>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxc> zzbdfVar;
        q8 q8Var = null;
        switch (q8.f7037a[i8 - 1]) {
            case 1:
                return new zzaxc();
            case 2:
                return new zza(q8Var);
            case 3:
                return zzbbo.p(zzdkn, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzdih", "zzdkm", "zzdip"});
            case 4:
                return zzdkn;
            case 5:
                zzbdf<zzaxc> zzbdfVar2 = zzakh;
                zzbdf<zzaxc> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxc.class) {
                        zzbdf<zzaxc> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdkn);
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
