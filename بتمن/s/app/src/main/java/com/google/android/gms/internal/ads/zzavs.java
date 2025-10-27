package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzavs extends zzbbo<zzavs, zza> implements zzbcw {
    private static volatile zzbdf<zzavs> zzakh;
    private static final zzavs zzdiq;
    private int zzdih;
    private zzavw zzdio;
    private zzbah zzdip = zzbah.f8521h;

    public static final class zza extends zzbbo.zza<zzavs, zza> implements zzbcw {
        private zza() {
            super(zzavs.zzdiq);
        }

        /* synthetic */ zza(y7 y7Var) {
            this();
        }

        public final zza u(int i8) {
            q();
            ((zzavs) this.f8562h).x(0);
            return this;
        }

        public final zza v(zzavw zzavwVar) {
            q();
            ((zzavs) this.f8562h).B(zzavwVar);
            return this;
        }

        public final zza w(zzbah zzbahVar) {
            q();
            ((zzavs) this.f8562h).C(zzbahVar);
            return this;
        }
    }

    static {
        zzavs zzavsVar = new zzavs();
        zzdiq = zzavsVar;
        zzbbo.r(zzavs.class, zzavsVar);
    }

    private zzavs() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(zzavw zzavwVar) {
        zzavwVar.getClass();
        this.zzdio = zzavwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdip = zzbahVar;
    }

    public static zzavs D(zzbah zzbahVar) throws zzbbu {
        return (zzavs) zzbbo.e(zzdiq, zzbahVar);
    }

    public static zza G() {
        return (zza) ((zzbbo.zza) zzdiq.n(zzbbo.zze.f8569e, null, null));
    }

    public static zzavs H() {
        return zzdiq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzavw E() {
        zzavw zzavwVar = this.zzdio;
        return zzavwVar == null ? zzavw.x() : zzavwVar;
    }

    public final zzbah F() {
        return this.zzdip;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzavs>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzavs> zzbdfVar;
        y7 y7Var = null;
        switch (y7.f7376a[i8 - 1]) {
            case 1:
                return new zzavs();
            case 2:
                return new zza(y7Var);
            case 3:
                return zzbbo.p(zzdiq, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzdih", "zzdio", "zzdip"});
            case 4:
                return zzdiq;
            case 5:
                zzbdf<zzavs> zzbdfVar2 = zzakh;
                zzbdf<zzavs> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzavs.class) {
                        zzbdf<zzavs> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdiq);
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
