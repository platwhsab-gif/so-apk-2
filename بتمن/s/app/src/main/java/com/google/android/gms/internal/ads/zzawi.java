package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawi extends zzbbo<zzawi, zza> implements zzbcw {
    private static volatile zzbdf<zzawi> zzakh;
    private static final zzawi zzdjb;
    private int zzdih;
    private zzbah zzdip = zzbah.f8521h;

    public static final class zza extends zzbbo.zza<zzawi, zza> implements zzbcw {
        private zza() {
            super(zzawi.zzdjb);
        }

        /* synthetic */ zza(g8 g8Var) {
            this();
        }

        public final zza u(int i8) {
            q();
            ((zzawi) this.f8562h).x(0);
            return this;
        }

        public final zza v(zzbah zzbahVar) {
            q();
            ((zzawi) this.f8562h).A(zzbahVar);
            return this;
        }
    }

    static {
        zzawi zzawiVar = new zzawi();
        zzdjb = zzawiVar;
        zzbbo.r(zzawi.class, zzawiVar);
    }

    private zzawi() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdip = zzbahVar;
    }

    public static zzawi B(zzbah zzbahVar) throws zzbbu {
        return (zzawi) zzbbo.e(zzdjb, zzbahVar);
    }

    public static zza D() {
        return (zza) ((zzbbo.zza) zzdjb.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzbah C() {
        return this.zzdip;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawi>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawi> zzbdfVar;
        g8 g8Var = null;
        switch (g8.f6649a[i8 - 1]) {
            case 1:
                return new zzawi();
            case 2:
                return new zza(g8Var);
            case 3:
                return zzbbo.p(zzdjb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzdih", "zzdip"});
            case 4:
                return zzdjb;
            case 5:
                zzbdf<zzawi> zzbdfVar2 = zzakh;
                zzbdf<zzawi> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawi.class) {
                        zzbdf<zzawi> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdjb);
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
