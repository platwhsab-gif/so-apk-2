package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawe extends zzbbo<zzawe, zza> implements zzbcw {
    private static volatile zzbdf<zzawe> zzakh;
    private static final zzawe zzdiz;
    private int zzdih;
    private zzbah zzdip = zzbah.f8521h;

    public static final class zza extends zzbbo.zza<zzawe, zza> implements zzbcw {
        private zza() {
            super(zzawe.zzdiz);
        }

        /* synthetic */ zza(e8 e8Var) {
            this();
        }

        public final zza u(int i8) {
            q();
            ((zzawe) this.f8562h).x(0);
            return this;
        }

        public final zza v(zzbah zzbahVar) {
            q();
            ((zzawe) this.f8562h).A(zzbahVar);
            return this;
        }
    }

    static {
        zzawe zzaweVar = new zzawe();
        zzdiz = zzaweVar;
        zzbbo.r(zzawe.class, zzaweVar);
    }

    private zzawe() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdip = zzbahVar;
    }

    public static zzawe B(zzbah zzbahVar) throws zzbbu {
        return (zzawe) zzbbo.e(zzdiz, zzbahVar);
    }

    public static zza D() {
        return (zza) ((zzbbo.zza) zzdiz.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzbah C() {
        return this.zzdip;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawe>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawe> zzbdfVar;
        e8 e8Var = null;
        switch (e8.f6594a[i8 - 1]) {
            case 1:
                return new zzawe();
            case 2:
                return new zza(e8Var);
            case 3:
                return zzbbo.p(zzdiz, "\u0000\u0002\u0000\u0000\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzdih", "zzdip"});
            case 4:
                return zzdiz;
            case 5:
                zzbdf<zzawe> zzbdfVar2 = zzakh;
                zzbdf<zzawe> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawe.class) {
                        zzbdf<zzawe> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdiz);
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
