package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzavy extends zzbbo<zzavy, zza> implements zzbcw {
    private static volatile zzbdf<zzavy> zzakh;
    private static final zzavy zzdiw;
    private int zzdih;
    private zzbah zzdip = zzbah.f8521h;
    private zzawc zzdiv;

    public static final class zza extends zzbbo.zza<zzavy, zza> implements zzbcw {
        private zza() {
            super(zzavy.zzdiw);
        }

        /* synthetic */ zza(b8 b8Var) {
            this();
        }

        public final zza u(int i8) {
            q();
            ((zzavy) this.f8562h).x(0);
            return this;
        }

        public final zza v(zzawc zzawcVar) {
            q();
            ((zzavy) this.f8562h).B(zzawcVar);
            return this;
        }

        public final zza w(zzbah zzbahVar) {
            q();
            ((zzavy) this.f8562h).C(zzbahVar);
            return this;
        }
    }

    static {
        zzavy zzavyVar = new zzavy();
        zzdiw = zzavyVar;
        zzbbo.r(zzavy.class, zzavyVar);
    }

    private zzavy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(zzawc zzawcVar) {
        zzawcVar.getClass();
        this.zzdiv = zzawcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdip = zzbahVar;
    }

    public static zzavy D(zzbah zzbahVar) throws zzbbu {
        return (zzavy) zzbbo.e(zzdiw, zzbahVar);
    }

    public static zza G() {
        return (zza) ((zzbbo.zza) zzdiw.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzbah E() {
        return this.zzdip;
    }

    public final zzawc F() {
        zzawc zzawcVar = this.zzdiv;
        return zzawcVar == null ? zzawc.x() : zzawcVar;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzavy>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzavy> zzbdfVar;
        b8 b8Var = null;
        switch (b8.f6487a[i8 - 1]) {
            case 1:
                return new zzavy();
            case 2:
                return new zza(b8Var);
            case 3:
                return zzbbo.p(zzdiw, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzdih", "zzdiv", "zzdip"});
            case 4:
                return zzdiw;
            case 5:
                zzbdf<zzavy> zzbdfVar2 = zzakh;
                zzbdf<zzavy> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzavy.class) {
                        zzbdf<zzavy> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdiw);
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
