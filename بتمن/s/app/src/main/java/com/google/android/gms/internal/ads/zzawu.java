package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzawu extends zzbbo<zzawu, zza> implements zzbcw {
    private static volatile zzbdf<zzawu> zzakh;
    private static final zzawu zzdjt;
    private int zzdih;
    private zzawq zzdjj;
    private zzbah zzdjr;
    private zzbah zzdjs;

    public static final class zza extends zzbbo.zza<zzawu, zza> implements zzbcw {
        private zza() {
            super(zzawu.zzdjt);
        }

        /* synthetic */ zza(m8 m8Var) {
            this();
        }

        public final zza u(zzbah zzbahVar) {
            q();
            ((zzawu) this.f8562h).M(zzbahVar);
            return this;
        }

        public final zza v(zzbah zzbahVar) {
            q();
            ((zzawu) this.f8562h).B(zzbahVar);
            return this;
        }

        public final zza w(int i8) {
            q();
            ((zzawu) this.f8562h).x(0);
            return this;
        }

        public final zza x(zzawq zzawqVar) {
            q();
            ((zzawu) this.f8562h).D(zzawqVar);
            return this;
        }
    }

    static {
        zzawu zzawuVar = new zzawu();
        zzdjt = zzawuVar;
        zzbbo.r(zzawu.class, zzawuVar);
    }

    private zzawu() {
        zzbah zzbahVar = zzbah.f8521h;
        this.zzdjr = zzbahVar;
        this.zzdjs = zzbahVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdjs = zzbahVar;
    }

    public static zzawu C(zzbah zzbahVar) throws zzbbu {
        return (zzawu) zzbbo.e(zzdjt, zzbahVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(zzawq zzawqVar) {
        zzawqVar.getClass();
        this.zzdjj = zzawqVar;
    }

    public static zza I() {
        return (zza) ((zzbbo.zza) zzdjt.n(zzbbo.zze.f8569e, null, null));
    }

    public static zzawu J() {
        return zzdjt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(zzbah zzbahVar) {
        zzbahVar.getClass();
        this.zzdjr = zzbahVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i8) {
        this.zzdih = i8;
    }

    public final zzawq F() {
        zzawq zzawqVar = this.zzdjj;
        return zzawqVar == null ? zzawq.z() : zzawqVar;
    }

    public final zzbah G() {
        return this.zzdjr;
    }

    public final zzbah H() {
        return this.zzdjs;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzawu>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzawu> zzbdfVar;
        m8 m8Var = null;
        switch (m8.f6904a[i8 - 1]) {
            case 1:
                return new zzawu();
            case 2:
                return new zza(m8Var);
            case 3:
                return zzbbo.p(zzdjt, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"zzdih", "zzdjj", "zzdjr", "zzdjs"});
            case 4:
                return zzdjt;
            case 5:
                zzbdf<zzawu> zzbdfVar2 = zzakh;
                zzbdf<zzawu> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzawu.class) {
                        zzbdf<zzawu> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdjt);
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
