package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzaxp extends zzbbo<zzaxp, zza> implements zzbcw {
    private static volatile zzbdf<zzaxp> zzakh;
    private static final zzaxp zzdlp;
    private int zzdlm;
    private boolean zzdln;
    private String zzdll = "";
    private String zzdks = "";
    private String zzdlo = "";

    public static final class zza extends zzbbo.zza<zzaxp, zza> implements zzbcw {
        private zza() {
            super(zzaxp.zzdlp);
        }

        /* synthetic */ zza(x8 x8Var) {
            this();
        }

        public final zza u(boolean z8) {
            q();
            ((zzaxp) this.f8562h).z(true);
            return this;
        }

        public final zza v(int i8) {
            q();
            ((zzaxp) this.f8562h).A(0);
            return this;
        }

        public final zza w(String str) {
            q();
            ((zzaxp) this.f8562h).E(str);
            return this;
        }

        public final zza x(String str) {
            q();
            ((zzaxp) this.f8562h).D(str);
            return this;
        }

        public final zza z(String str) {
            q();
            ((zzaxp) this.f8562h).F(str);
            return this;
        }
    }

    static {
        zzaxp zzaxpVar = new zzaxp();
        zzdlp = zzaxpVar;
        zzbbo.r(zzaxp.class, zzaxpVar);
    }

    private zzaxp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(int i8) {
        this.zzdlm = i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(String str) {
        str.getClass();
        this.zzdks = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(String str) {
        str.getClass();
        this.zzdll = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(String str) {
        str.getClass();
        this.zzdlo = str;
    }

    public static zza M() {
        return (zza) ((zzbbo.zza) zzdlp.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(boolean z8) {
        this.zzdln = z8;
    }

    public final String G() {
        return this.zzdks;
    }

    public final String H() {
        return this.zzdll;
    }

    public final int I() {
        return this.zzdlm;
    }

    public final boolean J() {
        return this.zzdln;
    }

    public final String K() {
        return this.zzdlo;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzaxp>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzaxp> zzbdfVar;
        x8 x8Var = null;
        switch (x8.f7320a[i8 - 1]) {
            case 1:
                return new zzaxp();
            case 2:
                return new zza(x8Var);
            case 3:
                return zzbbo.p(zzdlp, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzdll", "zzdks", "zzdlm", "zzdln", "zzdlo"});
            case 4:
                return zzdlp;
            case 5:
                zzbdf<zzaxp> zzbdfVar2 = zzakh;
                zzbdf<zzaxp> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzaxp.class) {
                        zzbdf<zzaxp> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdlp);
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
}
