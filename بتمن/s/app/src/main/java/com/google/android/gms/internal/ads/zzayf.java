package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.util.List;

/* loaded from: classes.dex */
public final class zzayf extends zzbbo<zzayf, zza> implements zzbcw {
    private static volatile zzbdf<zzayf> zzakh;
    private static final zzayf zzdmt;
    private int zzdlq;
    private String zzdmr = "";
    private zzbbt<zzaxp> zzdms = zzbbo.s();

    public static final class zza extends zzbbo.zza<zzayf, zza> implements zzbcw {
        private zza() {
            super(zzayf.zzdmt);
        }

        /* synthetic */ zza(f9 f9Var) {
            this();
        }

        public final zza u(zzaxp zzaxpVar) {
            q();
            ((zzayf) this.f8562h).w(zzaxpVar);
            return this;
        }

        public final zza v(String str) {
            q();
            ((zzayf) this.f8562h).C(str);
            return this;
        }
    }

    static {
        zzayf zzayfVar = new zzayf();
        zzdmt = zzayfVar;
        zzbbo.r(zzayf.class, zzayfVar);
    }

    private zzayf() {
    }

    public static zza A() {
        return (zza) ((zzbbo.zza) zzdmt.n(zzbbo.zze.f8569e, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(String str) {
        str.getClass();
        this.zzdmr = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(zzaxp zzaxpVar) {
        zzaxpVar.getClass();
        if (!this.zzdms.N()) {
            zzbbt<zzaxp> zzbbtVar = this.zzdms;
            int size = zzbbtVar.size();
            this.zzdms = zzbbtVar.u(size == 0 ? 10 : size << 1);
        }
        this.zzdms.add(zzaxpVar);
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzayf>] */
    @Override // com.google.android.gms.internal.ads.zzbbo
    protected final Object n(int i8, Object obj, Object obj2) {
        zzbdf<zzayf> zzbdfVar;
        f9 f9Var = null;
        switch (f9.f6617a[i8 - 1]) {
            case 1:
                return new zzayf();
            case 2:
                return new zza(f9Var);
            case 3:
                return zzbbo.p(zzdmt, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzdlq", "zzdmr", "zzdms", zzaxp.class});
            case 4:
                return zzdmt;
            case 5:
                zzbdf<zzayf> zzbdfVar2 = zzakh;
                zzbdf<zzayf> zzbdfVar3 = zzbdfVar2;
                if (zzbdfVar2 == null) {
                    synchronized (zzayf.class) {
                        zzbdf<zzayf> zzbdfVar4 = zzakh;
                        zzbdfVar = zzbdfVar4;
                        if (zzbdfVar4 == null) {
                            ?? zzbVar = new zzbbo.zzb(zzdmt);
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

    public final List<zzaxp> z() {
        return this.zzdms;
    }
}
